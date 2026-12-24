package com.freevisiontech.fvmobile.utils;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.bean.MoveTimeLapseBean;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.vise.log.ViseLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.TreeMap;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class MoveTimelapseUtil {
    private static final int CAMERA_START_SHOOT_TIMEOUT = 1007;
    private static final int FREESTYLE_TOTAL_POINT_TIMEOUT = 1010;
    private static final int PTZ_CANCEL_SHOOT_TIMEOUT = 1006;
    private static final int PTZ_SEND_POINT_DATA_TOTAL_TIMEOUT = 1004;
    private static final int PTZ_START_SHOOT_TIMEOUT = 1005;
    private static final int PTZ_TAKE_MODEL_TIMEOUT = 1002;
    private static final int PTZ_TAKE_PICTRUE_TIMEOUT = 1001;
    private static MoveTimelapseUtil moveTimelapseUtil;
    private Context context;
    private float kXPer;
    private float kYPer;
    private MoveTimelapseListener mMoveTimelapseListener;
    private MoveTimeLapseBean moveTimeLapseBean;
    private View parentView;
    private static int moveVideoAndMoveTimeVideo = 0;
    private static int cameraFvShareSleep = 0;
    private static int cameraSelectOneOrTwo = 0;
    private static int cameraTrackingStart = 0;
    private static boolean deletePictrueCommun = true;
    private static boolean takenPictrueCommun = true;
    private static boolean motionLapseTimeYesOrNo = true;
    private static boolean TimeLapseStaticOrDynamic = true;
    private static boolean rockerFocalLengthTureOrFalse = false;
    private static int cameraVideoSymbolStart = 0;
    private boolean isConnected = true;
    private int selectPictrueCount = 0;
    private int selectPictrueFailCount = 0;
    private int addOrRemovePoint = 0;
    private int selectModelFailCount = 0;
    private int selectPictrueTotalCount = 0;
    private int selectStyle = 0;
    private int selectSmoothness = 0;
    private int selectDuration = 0;
    private double selectShutter = 0.25d;
    private int cameraStartFailCount = 0;
    private int cameraProgressLinear = 0;
    private int isHitchCockRecord = 0;
    private int cameraProgressLinearAllTime = 0;
    private ArrayList<String> pathList = new ArrayList<>();
    private ArrayList<MoveTimeLapseBean> moveTimeLapseList = new ArrayList<>();
    private List<Integer> pointLine = new ArrayList();
    private List<String> pointLineStatic = new ArrayList();
    private List<Integer> pointLinePingMu = new ArrayList();
    private ArrayList<Integer> pointTimeList = new ArrayList<>();
    private int freeStyleTotalPoint = 0;
    private int fSTotalPointFailCount = 0;
    private TreeMap<Integer, String> map = new TreeMap<>();
    private boolean isXYfinish = false;
    private int pointRemainder = 0;
    private boolean outOfRange = false;
    private Handler mHandler = new HandlerC09181();

    public interface MoveTimelapseListener {
        void isAddOrRemorePictrueOk(int i, int i2, boolean z);

        void isEveryStepTimeout(int i, int i2);

        void isPtzAckShootingComeon();

        void isPtzCancelShootSuccess(boolean z);

        void isPtzDisconnected();

        void isPtzSendDataComeon(int i, int i2);

        void isPtzShootEnd(int i);

        void isPtzStartShootComeon();
    }

    static /* synthetic */ int access$008(MoveTimelapseUtil x0) {
        int i = x0.selectPictrueFailCount;
        x0.selectPictrueFailCount = i + 1;
        return i;
    }

    static /* synthetic */ int access$708(MoveTimelapseUtil x0) {
        int i = x0.cameraStartFailCount;
        x0.cameraStartFailCount = i + 1;
        return i;
    }

    static /* synthetic */ int access$808(MoveTimelapseUtil x0) {
        int i = x0.fSTotalPointFailCount;
        x0.fSTotalPointFailCount = i + 1;
        return i;
    }

    public static MoveTimelapseUtil getInstance() {
        if (moveTimelapseUtil == null) {
            synchronized (MoveTimelapseUtil.class) {
                if (moveTimelapseUtil == null) {
                    moveTimelapseUtil = new MoveTimelapseUtil();
                }
            }
        }
        return moveTimelapseUtil;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.MoveTimelapseUtil$1 */
    class HandlerC09181 extends Handler {
        HandlerC09181() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1001:
                    ViseLog.m1222e("MoveTimelapseUtil 移动延时摄影选择样本失败,云台通讯超时");
                    MoveTimelapseUtil.access$008(MoveTimelapseUtil.this);
                    if (MoveTimelapseUtil.this.selectPictrueFailCount <= 3) {
                        if (MoveTimelapseUtil.this.isConnected) {
                            BleByteUtil.setPTZParameters((byte) 37, (byte) MoveTimelapseUtil.this.selectPictrueCount, (byte) MoveTimelapseUtil.this.addOrRemovePoint);
                            if (MoveTimelapseUtil.this.mHandler != null) {
                                MoveTimelapseUtil.this.mHandler.sendEmptyMessageDelayed(1001, 3000L);
                            }
                        }
                    } else {
                        MoveTimelapseUtil.this.selectPictrueFailCount = 0;
                        if (MoveTimelapseUtil.this.mMoveTimelapseListener != null) {
                            MoveTimelapseUtil.this.mMoveTimelapseListener.isEveryStepTimeout(0, MoveTimelapseUtil.this.addOrRemovePoint);
                        }
                    }
                    break;
                case 1002:
                    ViseLog.m1222e("MoveTimelapseUtil 移动延时摄影拍摄失败,云台回应选择模式超时");
                    break;
                case 1004:
                    ViseLog.m1222e("MoveTimelapseUtil 移动延时摄影失败,云台发送位置数据与实际不匹配超时");
                    MoveTimelapseUtil.this.map.clear();
                    if (MoveTimelapseUtil.this.mMoveTimelapseListener != null) {
                        MoveTimelapseUtil.this.mMoveTimelapseListener.isEveryStepTimeout(2, -1);
                    }
                    break;
                case 1005:
                    ViseLog.m1222e("MoveTimelapseUtil 移动延时摄影失败,云台发送开始录像超时");
                    if (MoveTimelapseUtil.this.mMoveTimelapseListener != null) {
                        MoveTimelapseUtil.this.mMoveTimelapseListener.isEveryStepTimeout(3, -1);
                    }
                    break;
                case 1006:
                    ViseLog.m1222e("MoveTimelapseUtil 移动延时摄影手机发起退出超时");
                    MoveTimelapseUtil.this.detroy();
                    if (MoveTimelapseUtil.this.mMoveTimelapseListener != null) {
                        MoveTimelapseUtil.this.mMoveTimelapseListener.isPtzCancelShootSuccess(false);
                    }
                    break;
                case 1007:
                    ViseLog.m1222e("MoveTimelapseUtil 相机反馈,正在录像超时");
                    MoveTimelapseUtil.access$708(MoveTimelapseUtil.this);
                    if (MoveTimelapseUtil.this.cameraStartFailCount <= 3) {
                        if (MoveTimelapseUtil.this.isConnected) {
                            BleByteUtil.setPTZParameters((byte) 40, (byte) 3);
                            if (MoveTimelapseUtil.this.mHandler != null) {
                                MoveTimelapseUtil.this.mHandler.sendEmptyMessageDelayed(1007, 2000L);
                            }
                        }
                    } else {
                        MoveTimelapseUtil.this.cameraStartFailCount = 0;
                        if (MoveTimelapseUtil.this.mMoveTimelapseListener != null) {
                            MoveTimelapseUtil.this.mMoveTimelapseListener.isEveryStepTimeout(4, -1);
                        }
                    }
                    break;
                case 1010:
                    ViseLog.m1222e("MoveTimelapseUtil 自由模式发送总点数超时");
                    MoveTimelapseUtil.access$808(MoveTimelapseUtil.this);
                    if (MoveTimelapseUtil.this.fSTotalPointFailCount <= 3) {
                        if (MoveTimelapseUtil.this.isConnected) {
                            BleByteUtil.sendMLFreeStyleTotalPoint((byte) 42, MoveTimelapseUtil.this.freeStyleTotalPoint);
                            if (MoveTimelapseUtil.this.mHandler != null) {
                                MoveTimelapseUtil.this.mHandler.sendEmptyMessageDelayed(1010, 2000L);
                            }
                        }
                    } else {
                        MoveTimelapseUtil.this.fSTotalPointFailCount = 0;
                        if (MoveTimelapseUtil.this.mMoveTimelapseListener != null) {
                            MoveTimelapseUtil.this.mMoveTimelapseListener.isEveryStepTimeout(5, -1);
                        }
                    }
                    break;
            }
        }
    }

    public void init(MoveTimelapseListener moveTimelapseListener) {
        this.mMoveTimelapseListener = moveTimelapseListener;
        this.isConnected = ViseBluetooth.getInstance().isConnected();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusCome(Event event) {
        if (event != null) {
            receiveEvent(event);
        }
    }

    public void receiveEvent(Event event) {
        switch (event.getCode()) {
            case 34:
                ViseLog.m1222e("MoveTimelapseUtil 移动延时摄影 disconnect");
                this.isConnected = false;
                if (this.mHandler != null) {
                    this.mHandler.removeCallbacksAndMessages(null);
                }
                detroy();
                if (this.mMoveTimelapseListener != null) {
                    this.mMoveTimelapseListener.isPtzDisconnected();
                }
                break;
            case 119:
                byte[] value = (byte[]) event.getData();
                if ((value[1] & 255) != 31) {
                    ViseLog.m1222e("MoveTimelapseUtil:" + Arrays.toString(value) + " ,hex: " + HexUtil.encodeHexStr(value));
                }
                if ((value[0] & 255) == 165) {
                    if ((value[1] & 255) == 37) {
                        int selectPictrueCount = value[2] & 255;
                        int addError = value[3] & 255;
                        ViseLog.m1222e("MoveTimelapseUtil 回复删除  99999  33 " + addError);
                        if (addError == 1) {
                            ViseLog.m1222e("MoveTimelapseUtil 回复删除  99999");
                            this.selectPictrueFailCount = 0;
                            if (selectPictrueCount - 1 == 0) {
                                this.moveTimeLapseList.remove(selectPictrueCount - 1);
                                if (this.moveTimeLapseList.size() > 0) {
                                    List<Integer> list = new ArrayList<>();
                                    list.clear();
                                    for (int i = 0; i < this.moveTimeLapseList.size(); i++) {
                                        list.add(this.moveTimeLapseList.get(i).getXPoint());
                                        list.add(this.moveTimeLapseList.get(i).getYPoint());
                                    }
                                    this.moveTimeLapseList.clear();
                                    for (int a = 0; a < list.size(); a++) {
                                        int ccc = a;
                                        if (ccc % 2 == 0) {
                                            int aaa = list.get(a).intValue() - list.get(0).intValue();
                                            int bbb = list.get(a + 1).intValue() - list.get(1).intValue();
                                            MoveTimeLapseBean moveTimeLapseBean = new MoveTimeLapseBean();
                                            moveTimeLapseBean.setXPoint(aaa);
                                            moveTimeLapseBean.setYPoint(bbb);
                                            this.moveTimeLapseList.add(moveTimeLapseBean);
                                        }
                                    }
                                }
                            } else {
                                this.moveTimeLapseList.remove(selectPictrueCount - 1);
                            }
                            break;
                        } else if (addError == 0) {
                        }
                    } else {
                        if ((value[1] & 255) == 38) {
                            if (this.mHandler != null) {
                                this.mHandler.removeMessages(1002);
                            }
                            ViseLog.m1222e("MoveTimelapseUtil 选择模式超时移除");
                            if (this.mHandler != null) {
                                if (this.selectStyle == 1) {
                                    this.map.clear();
                                    this.mHandler.sendEmptyMessageDelayed(1004, 5000L);
                                } else if (this.selectStyle == 2) {
                                    sendEveryPointData();
                                }
                            }
                        } else if ((value[1] & 255) == 40) {
                            if ((value[2] & 255) == 2) {
                                ViseLog.m1222e("MoveTimelapseUtil 相机反馈，正在录像");
                                if (this.mHandler != null) {
                                    this.mHandler.removeMessages(1007);
                                }
                                this.cameraStartFailCount = 0;
                                if (this.mMoveTimelapseListener != null) {
                                    this.mMoveTimelapseListener.isPtzAckShootingComeon();
                                }
                            } else if ((value[2] & 255) == 3) {
                                ViseLog.m1222e("MoveTimelapseUtil 移动延时摄影手机发起退出");
                                if (this.mHandler != null) {
                                    this.mHandler.removeCallbacksAndMessages(null);
                                }
                                detroy();
                                if (this.mMoveTimelapseListener != null) {
                                    this.mMoveTimelapseListener.isPtzCancelShootSuccess(true);
                                }
                            }
                        } else if ((value[1] & 255) == 42) {
                            ViseLog.m1222e("MoveTimelapseUtil 自由模式总点数回复");
                            this.fSTotalPointFailCount = 0;
                            if (this.mHandler != null) {
                                this.mHandler.removeMessages(1010);
                            }
                        }
                        break;
                    }
                } else if (value[0] == 90) {
                    if ((value[1] & 255) == 37) {
                        int i2 = value[2] & 255;
                        int addError2 = value[3] & 255;
                        ViseLog.m1222e("MoveTimelapseUtil 回复拍照");
                        if (addError2 == 2) {
                            if (this.mHandler != null) {
                                this.mHandler.removeMessages(1001);
                            }
                            this.selectPictrueFailCount = 0;
                            if (this.mMoveTimelapseListener != null) {
                                this.mMoveTimelapseListener.isEveryStepTimeout(0, 2);
                            }
                        }
                        break;
                    } else if ((value[1] & 255) == 39) {
                        if (this.mHandler != null) {
                            this.mHandler.removeMessages(1002);
                        }
                        int point = value[2] & 255;
                        int pointTime = ((value[3] << 0) & 255) + ((value[4] << 8) & 65280);
                        ViseLog.m1222e("MoveTimelapseUtil 点数据" + point + "===" + pointTime);
                        BleByteUtil.ackPTZMoveTimeLapsePoint((byte) 39, value[2], value[3], value[4]);
                        if (point > 0 && point <= this.selectPictrueCount) {
                            this.map.put(Integer.valueOf(point - 1), pointTime + "");
                            if (this.map.size() == this.pathList.size() - 1 && this.mHandler != null) {
                                ViseLog.m1222e("MoveTimelapseUtil 移除点超时,开启云台发起录像超时");
                                this.mHandler.removeMessages(1004);
                                this.mHandler.removeMessages(1005);
                                this.mHandler.sendEmptyMessageDelayed(1005, 6000L);
                            }
                            if (this.map.size() < this.pathList.size() && this.mMoveTimelapseListener != null) {
                                this.mMoveTimelapseListener.isPtzSendDataComeon(point, pointTime);
                            }
                            if (this.map.size() > this.pathList.size() - 1) {
                                ViseLog.m1222e("MoveTimelapseUtil 云台反馈点数超出实际样本点数");
                            }
                            break;
                        }
                    } else if ((value[1] & 255) == 40) {
                        if ((value[2] & 255) == 1) {
                            ViseLog.m1222e("MoveTimelapseUtil 云台发起开始录像");
                            if (this.mHandler != null) {
                                this.mHandler.removeMessages(1005);
                            }
                            BleByteUtil.ackPTZPanorama((byte) 40, (byte) 1);
                            if (this.mMoveTimelapseListener != null) {
                                this.mMoveTimelapseListener.isPtzStartShootComeon();
                            }
                        } else if ((value[2] & 255) == 3) {
                            ViseLog.m1222e("MoveTimelapseUtil 移动延时摄影云台发起退出");
                            if (this.mHandler != null) {
                                this.mHandler.removeCallbacksAndMessages(null);
                            }
                            BleByteUtil.ackPTZPanorama((byte) 40, (byte) 3);
                            clearAllData();
                            if (this.mMoveTimelapseListener != null) {
                                this.mMoveTimelapseListener.isPtzShootEnd(1);
                            }
                        } else if ((value[2] & 255) == 4) {
                            ViseLog.m1222e("MoveTimelapseUtil 位置设置超出范围");
                            if (this.addOrRemovePoint == 1 && this.mHandler != null) {
                                this.mHandler.removeMessages(1001);
                            }
                            BleByteUtil.ackPTZPanorama((byte) 40, (byte) 4);
                            this.outOfRange = true;
                            if (this.addOrRemovePoint == 1 && this.mMoveTimelapseListener != null) {
                                ViseLog.m1222e("MoveTimelapseUtil 回调拍照正  88888");
                                this.mMoveTimelapseListener.isAddOrRemorePictrueOk(this.selectPictrueCount, this.addOrRemovePoint, true);
                            }
                            Util.sendIntEventMessge(106307);
                        } else if ((value[2] & 255) == 5) {
                            ViseLog.m1222e("MoveTimelapseUtil 接收数据完成");
                        } else if ((value[2] & 255) == 6) {
                            ViseLog.m1222e("MoveTimelapseUtil 退出延时摄影,接收数据丢失");
                            if (this.mHandler != null) {
                                this.mHandler.removeCallbacksAndMessages(null);
                            }
                            BleByteUtil.ackPTZPanorama((byte) 40, (byte) 6);
                            clearAllData();
                            if (this.mMoveTimelapseListener != null) {
                                this.mMoveTimelapseListener.isPtzShootEnd(3);
                            }
                        } else if ((value[2] & 255) == 7) {
                            ViseLog.m1222e("MoveTimelapseUtil 位置设置未超出范围（解除禁用自由模式）");
                            if (this.addOrRemovePoint == 1 && this.mHandler != null) {
                                this.mHandler.removeMessages(1001);
                            }
                            BleByteUtil.ackPTZPanorama((byte) 40, (byte) 7);
                            this.outOfRange = false;
                            if (this.addOrRemovePoint == 1 && this.mMoveTimelapseListener != null) {
                                getInstance();
                                if (getDeletePictrueCommun()) {
                                    getInstance();
                                    setDeletePictrueCommun(false);
                                    ViseLog.m1222e("MoveTimelapseUtil 回调拍照正  66666");
                                    this.mMoveTimelapseListener.isAddOrRemorePictrueOk(this.selectPictrueCount, this.addOrRemovePoint, false);
                                }
                            }
                            Util.sendIntEventMessge(106306);
                        }
                        break;
                    } else if ((value[1] & 255) == 41) {
                        this.selectPictrueFailCount = 0;
                        BleByteUtil.ackPTZMoveTimeLapsePoint((byte) 41, value[2], value[3], value[4], value[5]);
                        int selectPictrueCount2 = value[2] & 255;
                        int xOrYPointData = value[3] & 255;
                        if (!this.isXYfinish) {
                            this.moveTimeLapseBean = new MoveTimeLapseBean();
                        }
                        if (xOrYPointData == 0) {
                            int xPoint = ((value[4] << 0) & 255) + ((value[5] << 8) & 65280);
                            if (xPoint > 32767) {
                                xPoint -= 65536;
                            }
                            if (!this.isXYfinish && this.moveTimeLapseBean != null) {
                                this.moveTimeLapseBean.setXPoint(xPoint);
                                this.isXYfinish = true;
                                ViseLog.m1222e("moveTimeLapseBean x轴坐标正:" + this.moveTimeLapseBean.getXPoint());
                                break;
                            }
                        } else if (xOrYPointData == 1) {
                            if (this.mHandler != null) {
                                this.mHandler.removeMessages(1001);
                            }
                            int yPoint = ((value[4] << 0) & 255) + ((value[5] << 8) & 65280);
                            if (yPoint > 32767) {
                                yPoint -= 65536;
                            }
                            if (yPoint > 26224) {
                                yPoint = 26224;
                            } else if (yPoint < -26224) {
                                yPoint = -26224;
                            }
                            if (this.isXYfinish && this.moveTimeLapseBean != null) {
                                this.moveTimeLapseBean.setYPoint(yPoint);
                                this.moveTimeLapseList.add(this.moveTimeLapseBean);
                                if (!CameraUtils.getBlueConnectBoolean300()) {
                                    this.isXYfinish = false;
                                    ViseLog.m1222e("moveTimeLapseBean y轴坐标正:" + this.moveTimeLapseBean.getYPoint());
                                    if (this.mMoveTimelapseListener != null) {
                                        getInstance();
                                        if (getTakenPictrueCommun()) {
                                            getInstance();
                                            setTakenPictrueCommun(false);
                                            ViseLog.m1222e("MoveTimelapseUtil 回调拍照正  77777");
                                            this.mMoveTimelapseListener.isAddOrRemorePictrueOk(selectPictrueCount2, this.addOrRemovePoint, this.outOfRange);
                                        }
                                    }
                                }
                                break;
                            }
                        } else if (xOrYPointData == 2 && CameraUtils.getBlueConnectBoolean300()) {
                            if (this.mHandler != null) {
                                this.mHandler.removeMessages(1001);
                            }
                            int zPoint = ((value[4] << 0) & 255) + ((value[5] << 8) & 65280);
                            if (zPoint > 32767) {
                                zPoint -= 65536;
                            }
                            if (this.isXYfinish && this.moveTimeLapseBean != null) {
                                this.moveTimeLapseBean.setZPoint(Integer.valueOf(zPoint));
                                this.isXYfinish = false;
                                ViseLog.m1222e("moveTimeLapseBean z轴坐标正:" + this.moveTimeLapseBean.getZPoint());
                                if (this.mMoveTimelapseListener != null) {
                                    getInstance();
                                    if (getTakenPictrueCommun()) {
                                        getInstance();
                                        setTakenPictrueCommun(false);
                                        ViseLog.m1222e("MoveTimelapseUtil 回调拍照正  77777");
                                        this.mMoveTimelapseListener.isAddOrRemorePictrueOk(selectPictrueCount2, this.addOrRemovePoint, this.outOfRange);
                                    }
                                }
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.MoveTimelapseUtil$2 */
    class HandlerC09192 extends Handler {
        HandlerC09192() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            boolean result = msg.getData().getBoolean("pointdata", false);
            if (result) {
                ViseLog.m1222e("发送点数据成功");
                MoveTimelapseUtil.getInstance().sendFreeStyleTotalPoint((MoveTimelapseUtil.this.pointLine.size() - MoveTimelapseUtil.this.pointRemainder) / 2);
            } else {
                ViseLog.m1222e("发送点数据失败");
            }
        }
    }

    private void sendEveryPointData() {
        Handler handler = new HandlerC09192();
        new Thread(new RunnableC09203(handler)).start();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.MoveTimelapseUtil$3 */
    class RunnableC09203 implements Runnable {
        final /* synthetic */ Handler val$handler;

        RunnableC09203(Handler handler) {
            this.val$handler = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViseLog.m1222e("循环发送点数据线程id" + Thread.currentThread().getId());
            int totalPoint = 0;
            ArrayList<Integer> list = new ArrayList<>();
            list.addAll(MoveTimelapseUtil.this.pointLine);
            int x1 = 0;
            int x2 = 0;
            int x3 = 0;
            int x4 = 0;
            int y1 = 0;
            int y2 = 0;
            int y3 = 0;
            int y4 = 0;
            if (list != null && list.size() > 0) {
                while (totalPoint < list.size() && totalPoint < 10000) {
                    if (list.size() - totalPoint < 8) {
                        MoveTimelapseUtil.this.pointRemainder = list.size() % 8;
                        totalPoint += 8;
                        ViseLog.m1222e("循环发送2===" + totalPoint);
                    } else {
                        for (int i = 1; i <= 8; i++) {
                            if (i == 1) {
                                x1 = list.get(totalPoint).intValue();
                            } else if (i == 2) {
                                y1 = list.get(totalPoint + 1).intValue();
                            } else if (i == 3) {
                                x2 = list.get(totalPoint + 2).intValue();
                            } else if (i == 4) {
                                y2 = list.get(totalPoint + 3).intValue();
                            } else if (i == 5) {
                                x3 = list.get(totalPoint + 4).intValue();
                            } else if (i == 6) {
                                y3 = list.get(totalPoint + 5).intValue();
                            } else if (i == 7) {
                                x4 = list.get(totalPoint + 6).intValue();
                            } else if (i == 8) {
                                y4 = list.get(totalPoint + 7).intValue();
                            }
                        }
                        ViseLog.m1222e("point1:" + x1 + "," + y1 + "point2:" + x2 + "," + y2 + "point3:" + x3 + "," + y3 + "point4:" + x4 + "," + y4);
                        MoveTimelapseUtil.getInstance().sendFreeStyleEveryPoint(x1, y1, x2, y2, x3, y3, x4, y4);
                        totalPoint += 8;
                        SystemClock.sleep(15L);
                        MoveTimelapseUtil.this.clearPointData(x1, y1, x2, y2, x3, y3, x4, y4);
                    }
                }
                ViseLog.m1222e("发送点数结束消息");
                MoveTimelapseUtil.this.sendPointDataResult(this.val$handler, true);
                return;
            }
            ViseLog.m1222e("发送点数异常消息");
            MoveTimelapseUtil.this.sendPointDataResult(this.val$handler, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPointDataResult(Handler handler, boolean result) {
        Message msg = new Message();
        Bundle bundle = new Bundle();
        bundle.putBoolean("pointdata", result);
        msg.setData(bundle);
        handler.sendMessage(msg);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPointData(int x1, int y1, int x2, int y2, int x3, int y3, int x4, int y4) {
    }

    public void selectPictrueCommunication(int count, int addOrRemove) {
        if (count == 1 && addOrRemove == 0) {
            clearAllData();
        }
        this.selectPictrueCount = count;
        this.addOrRemovePoint = addOrRemove;
        if (this.isConnected) {
            BleByteUtil.setPTZParameters((byte) 37, (byte) count, (byte) addOrRemove);
        }
        if (this.mHandler != null) {
            this.mHandler.sendEmptyMessageDelayed(1001, 3000L);
        }
    }

    public void selectModelCommunication(int style, int smoothness, int duration) {
        this.selectStyle = style;
        this.selectSmoothness = smoothness;
        this.selectDuration = duration;
        if (this.isConnected) {
            BleByteUtil.setMoveTimeLapse((byte) 38, (byte) style, (byte) smoothness, duration);
        }
        if (this.mHandler != null) {
            this.mHandler.sendEmptyMessageDelayed(1002, 2000L);
        }
    }

    public void sendFreeStyleTotalPoint(int totalPoint) {
        this.freeStyleTotalPoint = totalPoint;
        if (this.isConnected) {
            BleByteUtil.sendMLFreeStyleTotalPoint((byte) 42, totalPoint);
        }
        if (this.mHandler != null) {
        }
    }

    public void sendFreeStyleEveryPoint(int x1, int y1, int x2, int y2, int x3, int y3, int x4, int y4) {
        if (this.isConnected) {
            BleByteUtil.sendMTLFreeStyleData(x1, y1, x2, y2, x3, y3, x4, y4);
        }
    }

    public void detroy() {
        EventBus.getDefault().unregister(this);
        clearAllData();
        Util.deleteCatchPictrue();
        if (moveTimelapseUtil != null) {
            moveTimelapseUtil = null;
        }
    }

    public void cancelShoot() {
        clearAllData();
        if (this.isConnected) {
            BleByteUtil.setPTZParameters((byte) 40, (byte) 3);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.MoveTimelapseUtil$4 */
    class RunnableC09214 implements Runnable {
        RunnableC09214() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BleByteUtil.setPTZParameters((byte) 40, (byte) 2);
        }
    }

    public void startShoot() {
        if (this.isConnected) {
            new Handler().postDelayed(new RunnableC09214(), 50L);
        }
        if (this.mHandler != null) {
            this.mHandler.sendEmptyMessageDelayed(1007, 2000L);
        }
    }

    public void clearAllData() {
        this.context = null;
        this.parentView = null;
        this.selectPictrueCount = 0;
        this.selectPictrueFailCount = 0;
        this.selectModelFailCount = 0;
        this.addOrRemovePoint = 0;
        this.map.clear();
        this.selectPictrueTotalCount = 0;
        this.selectStyle = 0;
        this.selectSmoothness = 0;
        this.selectDuration = 0;
        this.cameraStartFailCount = 0;
        this.cameraProgressLinear = 0;
        this.isHitchCockRecord = 0;
        moveVideoAndMoveTimeVideo = 0;
        this.cameraProgressLinearAllTime = 0;
        this.moveTimeLapseList.clear();
        this.pathList.clear();
        this.fSTotalPointFailCount = 0;
        this.freeStyleTotalPoint = 0;
        this.pointLine.clear();
        this.pointLineStatic.clear();
        this.pointRemainder = 0;
        this.pointLinePingMu.clear();
        this.outOfRange = false;
        TimeLapseStaticOrDynamic = true;
    }

    public void setSelectPictruePathList(ArrayList<String> list) {
        this.pathList.clear();
        this.pathList.addAll(list);
        ViseLog.m1222e("MoveTimelapseUtil 样本数" + this.pathList.size());
    }

    public ArrayList<String> getSelectPictruePathList() {
        return this.pathList;
    }

    public ArrayList<MoveTimeLapseBean> getMoveTimeLapseList() {
        return this.moveTimeLapseList;
    }

    public int getSelectStyle() {
        return this.selectStyle;
    }

    public int getSelectSmoothness() {
        return this.selectSmoothness;
    }

    public void setSelectSmoothness(int selectSmoothness) {
        this.selectSmoothness = selectSmoothness;
    }

    public int getSelectDuration() {
        return this.selectDuration;
    }

    public double getSelectShutter() {
        return this.selectShutter;
    }

    public void setSelectShutter(double selectShutter) {
        this.selectShutter = selectShutter;
    }

    public int getCameraProgressLinear() {
        return this.cameraProgressLinear;
    }

    public void setCameraProgressLinear(int cameraProgressLinear) {
        this.cameraProgressLinear = cameraProgressLinear;
    }

    public int getIsHitchCockRecord() {
        return this.isHitchCockRecord;
    }

    public void setIsHitchCockRecord(int hitchCockRecord) {
        this.isHitchCockRecord = hitchCockRecord;
    }

    public static int getMoveVideoAndMoveTimeVideo() {
        return moveVideoAndMoveTimeVideo;
    }

    public static void setMoveVideoAndMoveTimeVideo(int moveVideoAndMoveTimeVideo2) {
        moveVideoAndMoveTimeVideo = moveVideoAndMoveTimeVideo2;
    }

    public static int getCameraFvShareSleep() {
        return cameraFvShareSleep;
    }

    public static void setCameraFvShareSleep(int cameraFvShareSleep2) {
        cameraFvShareSleep = cameraFvShareSleep2;
    }

    public static int getCameraSelectOneOrTwo() {
        return cameraSelectOneOrTwo;
    }

    public static void setCameraSelectOneOrTwo(int cameraSelectOneOrTwo2) {
        cameraSelectOneOrTwo = cameraSelectOneOrTwo2;
    }

    public static int getCameraVideoSymbolStart() {
        return cameraVideoSymbolStart;
    }

    public static void setCameraVideoSymbolStart(int cameraVideoSymbolStart2) {
        cameraVideoSymbolStart = cameraVideoSymbolStart2;
    }

    public static int getCameraTrackingStart() {
        return cameraTrackingStart;
    }

    public static void setCameraTrackingStart(int cameraTrackingStart2) {
        cameraTrackingStart = cameraTrackingStart2;
    }

    public static boolean getDeletePictrueCommun() {
        return deletePictrueCommun;
    }

    public static void setDeletePictrueCommun(boolean deletePictrueCommun2) {
        deletePictrueCommun = deletePictrueCommun2;
    }

    public static boolean getTakenPictrueCommun() {
        return takenPictrueCommun;
    }

    public static void setTakenPictrueCommun(boolean takenPictrueCommun2) {
        takenPictrueCommun = takenPictrueCommun2;
    }

    public static boolean getMotionLapseTimeYesOrNo() {
        return motionLapseTimeYesOrNo;
    }

    public static void setMotionLapseTimeYesOrNo(boolean motionLapseTimeYesOrNo2) {
        motionLapseTimeYesOrNo = motionLapseTimeYesOrNo2;
    }

    public static boolean getTimeLapseStaticOrDynamic() {
        return TimeLapseStaticOrDynamic;
    }

    public static void setTimeLapseStaticOrDynamic(boolean timeLapseStaticOrDynamic) {
        TimeLapseStaticOrDynamic = timeLapseStaticOrDynamic;
    }

    public static boolean getRockerFocalLengthTureOrFalse() {
        return rockerFocalLengthTureOrFalse;
    }

    public static void setRockerFocalLengthTureOrFalse(boolean rockerFocalLengthTureOrFalse2) {
        rockerFocalLengthTureOrFalse = rockerFocalLengthTureOrFalse2;
    }

    public int getCameraProgressLinearAllTime() {
        return this.cameraProgressLinearAllTime;
    }

    public void setCameraProgressLinearTime(int cameraProgressLinearAllTime) {
        this.cameraProgressLinearAllTime = cameraProgressLinearAllTime;
    }

    public List<Integer> getPointLine() {
        return this.pointLine;
    }

    public void setPointLine(List<Integer> pointLine) {
        this.pointLine = pointLine;
    }

    public List<String> getPointLineStatic() {
        return this.pointLineStatic;
    }

    public void setPointLineStatic(List<String> pointLineStatic) {
        this.pointLineStatic = pointLineStatic;
    }

    public List<Integer> getPointLinePingMu() {
        return this.pointLinePingMu;
    }

    public void setPointLinePingMu(List<Integer> pointLinePingMu) {
        this.pointLinePingMu = pointLinePingMu;
    }

    public View getParentView() {
        return this.parentView;
    }

    public void setParentView(View parentView) {
        this.parentView = parentView;
    }

    public Context getContext() {
        return this.context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public ArrayList<Integer> getPointTimeList() {
        return this.pointTimeList;
    }

    public void setPointTimeList(ArrayList<Integer> pointTimeList) {
        this.pointTimeList = pointTimeList;
    }

    public TreeMap<Integer, String> getMap() {
        return this.map;
    }

    public void setMap(TreeMap<Integer, String> map) {
        this.map = map;
    }

    public float getkXPer() {
        return this.kXPer;
    }

    public void setkXPer(float kXPer) {
        this.kXPer = kXPer;
    }

    public float getkYPer() {
        return this.kYPer;
    }

    public void setkYPer(float kYPer) {
        this.kYPer = kYPer;
    }
}
