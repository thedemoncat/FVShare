package com.freevisiontech.fvmobile.utils;

import android.content.Context;
import android.support.annotation.NonNull;
import com.freevisiontech.fvmobile.application.MyApplication;
import com.vise.log.ViseLog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public class BleNotifyDataUtil {
    private static BleNotifyDataUtil bleNotifyDataUtil;
    private static Map<Byte, Boolean> changeMap;
    private static Map<String, Integer> map;
    private Context context;
    private String mPtzType = "";
    private byte[] notifyData;

    public static BleNotifyDataUtil getInstance() {
        if (bleNotifyDataUtil == null) {
            synchronized (BleNotifyDataUtil.class) {
                if (bleNotifyDataUtil == null) {
                    bleNotifyDataUtil = new BleNotifyDataUtil();
                    createMap();
                }
            }
        }
        return bleNotifyDataUtil;
    }

    public void init(Context context) {
        if (this.context == null) {
            this.context = context;
            this.mPtzType = MyApplication.CURRENT_PTZ_TYPE;
        }
    }

    public void destroy() {
        if (bleNotifyDataUtil != null) {
            bleNotifyDataUtil = null;
        }
    }

    public static void createMap() {
        ViseLog.m1222e("createMap");
        map = new HashMap();
        changeMap = new HashMap();
        map.put("1", 0);
        map.put("2", 0);
        map.put("3", 0);
        map.put("4", 0);
        map.put("5", 0);
        map.put("6", 0);
        map.put("7", 0);
        map.put("8", 0);
        map.put("9", 0);
        map.put("10", 0);
        map.put("11", 0);
        map.put("12", 0);
        map.put("13", 0);
        map.put("14", 0);
        map.put("15", 0);
        map.put("16", 0);
    }

    public static void resetMap() {
        ViseLog.m1222e("resetMap");
        map.clear();
        map.put("1", 0);
        map.put("2", 0);
        map.put("3", 0);
        map.put("4", 0);
        map.put("5", 0);
        map.put("6", 0);
        map.put("7", 0);
        map.put("8", 0);
        map.put("9", 0);
        map.put("10", 0);
        map.put("11", 0);
        map.put("12", 0);
        map.put("13", 0);
        map.put("14", 0);
        map.put("15", 0);
        map.put("16", 0);
    }

    public boolean setStatuChange(int key, int result) {
        if (map == null || !map.containsKey(String.valueOf(key))) {
            return false;
        }
        if (map.get(String.valueOf(key)).intValue() != 0 || result != 1) {
            return false;
        }
        map.put(String.valueOf(key), Integer.valueOf(result));
        return true;
    }

    public Map<Byte, Boolean> setPtzStatusSyncNotifyData(byte[] value) {
        if (value == null) {
            return null;
        }
        if ((value[0] & 255) == 85) {
            if ((value[1] & 255) == 1) {
                BlePtzParasConstant.SYNC_PTZ_DORMANCY_SWITCH = value[2] & 255;
            } else if ((value[1] & 255) == 2) {
                BlePtzParasConstant.SYNC_PTZ_STABILIZE_STATU = value[2] & 255;
            } else if ((value[1] & 255) == 3) {
                BlePtzParasConstant.SYNC_PTZ_WORK_STATU = value[2] & 255;
            } else if ((value[1] & 255) == 4) {
                BlePtzParasConstant.SYNC_PTZ_HAND_BREAK_MODE_NOT_OPEN = value[2] & 255;
            } else if ((value[1] & 255) == 5) {
                BlePtzParasConstant.SYNC_PTZ_REACH_LIMIT_AREA = value[2] & 255;
            } else if ((value[1] & 255) == 6) {
                BlePtzParasConstant.SYNC_PTZ_LONGTIME_NO_OPERATION = value[2] & 255;
            } else if ((value[1] & 255) == 7) {
                BlePtzParasConstant.SYNC_PTZ_FOLDING_PATTERNS = value[2] & 255;
            } else if ((value[1] & 255) == 8) {
                BlePtzParasConstant.SYNC_PTZ_PITCH_MOTOR_INIT_FAIL = value[2] & 255;
            } else if ((value[1] & 255) == 9) {
                BlePtzParasConstant.SYNC_PTZ_ROLL_MOTOR_INIT_FAIL = value[2] & 255;
            } else if ((value[1] & 255) == 10) {
                BlePtzParasConstant.SYNC_PTZ_YAW_MOTOR_INIT_FAIL = value[2] & 255;
            } else if ((value[1] & 255) == 11) {
                BlePtzParasConstant.SYNC_PTZ_BUSY_STATU = value[2] & 255;
            } else if ((value[1] & 255) == 12) {
                BlePtzParasConstant.SYNC_PTZ_CHECK_NO_PHONE = value[2] & 255;
            } else if ((value[1] & 255) == 13) {
                BlePtzParasConstant.SYNC_PTZ_STATU_LIGHT_EXCEPTION_GLITTER = value[2] & 255;
            } else if ((value[1] & 255) == 14) {
                BlePtzParasConstant.SYNC_PTZ_IMU_UNCALIBRAED = value[2] & 255;
            }
            boolean statuChange = setStatuChange(value[1] & 255, value[2] & 255);
            if (changeMap != null) {
                changeMap.clear();
                changeMap.put(Byte.valueOf(value[1]), Boolean.valueOf(statuChange));
            }
        }
        return changeMap;
    }

    public byte setPtzSettingParametersNotifyData(byte[] value) {
        if (value == null) {
            return (byte) 0;
        }
        if ((value[0] & 255) != 165 && (value[0] & 255) != 90) {
            return (byte) 0;
        }
        if ((value[1] & 255) == 4) {
            BlePtzParasConstant.SET_PTZ_RESET_TO_DEFAULT = value[2] & 255;
            return (byte) 4;
        }
        if ((value[1] & 255) == 5) {
            BlePtzParasConstant.SET_PTZ_FOLLOW_MODE = value[2] & 255;
            return (byte) 5;
        }
        if ((value[1] & 255) == 9) {
            BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR = value[2] & 255;
            BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR = value[3] & 255;
            BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR = value[4] & 255;
            return (byte) 9;
        }
        if ((value[1] & 255) == 10) {
            BlePtzParasConstant.SET_PITCH_OF_PTZ_FOLLOW_DEADBAND = value[2] & 255;
            BlePtzParasConstant.SET_ROLL_OF_PTZ_FOLLOW_DEADBAND = value[3] & 255;
            BlePtzParasConstant.SET_YAW_OF_PTZ_FOLLOW_DEADBAND = value[4] & 255;
            return (byte) 10;
        }
        if ((value[1] & 255) == 11) {
            BlePtzParasConstant.SET_PITCH_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[2];
            BlePtzParasConstant.SET_ROLL_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[3];
            BlePtzParasConstant.SET_YAW_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[4];
            return (byte) 11;
        }
        if ((value[1] & 255) == 12) {
            BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_DEAD_ZONE = value[2] & 255;
            BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_DEAD_ZONE = value[3] & 255;
            BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_DEAD_ZONE = value[4] & 255;
            return (byte) 12;
        }
        if ((value[1] & 255) == 13) {
            BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_SPEED = value[2] & 255;
            BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_SPEED = value[3] & 255;
            BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_SPEED = value[4] & 255;
            return (byte) 13;
        }
        if ((value[1] & 255) == 14) {
            BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[2] & 255;
            BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[3] & 255;
            BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[4] & 255;
            return (byte) 14;
        }
        if ((value[1] & 255) == 15) {
            BlePtzParasConstant.SET_UP_OR_DOWN_OF_ROCKER_FOR_ORIENTATION = value[2] & 255;
            BlePtzParasConstant.SET_LEFT_OR_RIGHT_OF_ROCKER_FOR_ORIENTATION = value[3] & 255;
            return (byte) 15;
        }
        if ((value[1] & 255) == 16) {
            BlePtzParasConstant.SET_MOTOR_DORMANCY_SWITCH = value[2] & 255;
            return (byte) 16;
        }
        if ((value[1] & 255) == 17) {
            BlePtzParasConstant.SET_SILENT_MODE_SWITCH = value[2] & 255;
            return (byte) 17;
        }
        if ((value[1] & 255) == 18) {
            BlePtzParasConstant.SET_MANUAL_MODE_SWITCH = value[2] & 255;
            return (byte) 18;
        }
        if ((value[1] & 255) == 19) {
            BlePtzParasConstant.SET_PTZ_SELF_TIMER_SWITCH = value[2] & 255;
            return (byte) 19;
        }
        if ((value[1] & 255) == 20) {
            BlePtzParasConstant.SET_PTZ_ATTITUDE_RESET_SWITCH = value[2] & 255;
            return (byte) 20;
        }
        if ((value[1] & 255) == 21) {
            BlePtzParasConstant.SET_SELF_FOLLOW_MODE_SWITCH = value[2] & 255;
            return (byte) 21;
        }
        if ((value[1] & 255) == 22) {
            BlePtzParasConstant.SET_PHONE_CHECK_SWICTH = value[2] & 255;
            return (byte) 22;
        }
        if ((value[1] & 255) == 23) {
            BlePtzParasConstant.SET_PTZ_CALIBRATION_SWITCH = value[2] & 255;
            return (byte) 23;
        }
        if ((value[1] & 255) == 24) {
            BlePtzParasConstant.SET_PHONE_BATTERY_CHARGING_SWITCH = value[2] & 255;
            return (byte) 24;
        }
        if ((value[1] & 255) == 25) {
            BlePtzParasConstant.SET_CONTEXTUAL_MODEL = value[2] & 255;
            return (byte) 25;
        }
        if ((value[1] & 255) == 34) {
            return (byte) 34;
        }
        if ((value[1] & 255) == 35) {
            return (byte) 35;
        }
        if ((value[1] & 255) == 36) {
            return (byte) 36;
        }
        if ((value[1] & 255) == 37) {
            return (byte) 37;
        }
        if ((value[1] & 255) == 38) {
            return (byte) 38;
        }
        if ((value[1] & 255) == 39) {
            return (byte) 39;
        }
        if ((value[1] & 255) == 40) {
            return (byte) 40;
        }
        if ((value[1] & 255) == 49) {
            if (this.mPtzType.equals("VILTA_MOBILE_FM300")) {
                BlePtzParasConstant.SET_FM300_KALEIDOSCOPE_MODE_SWITCH = value[2] & 255;
            } else {
                BlePtzParasConstant.SET_ROLL_OR_EXPOSURE_MODEL = value[2] & 255;
            }
            return (byte) 49;
        }
        if ((value[1] & 255) != 86) {
            return (byte) 0;
        }
        BlePtzParasConstant.SET_FOCUS_KNOB_FUNCTION = value[2] & 255;
        BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION = value[2] & 255;
        if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 1) {
            BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION = 21;
        }
        return (byte) 86;
    }

    public byte setPtzGetParametersNotifyData(byte[] value) {
        if (value != null && (value[0] & 255) == 163) {
            if ((value[1] & 255) == 5) {
                BlePtzParasConstant.SET_PTZ_FOLLOW_MODE = value[2] & 255;
                return (byte) 5;
            }
            if ((value[1] & 255) == 9) {
                BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR = value[4] & 255;
                return (byte) 9;
            }
            if ((value[1] & 255) == 10) {
                BlePtzParasConstant.SET_PITCH_OF_PTZ_FOLLOW_DEADBAND = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_PTZ_FOLLOW_DEADBAND = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_PTZ_FOLLOW_DEADBAND = value[4] & 255;
                return (byte) 10;
            }
            if ((value[1] & 255) == 11) {
                BlePtzParasConstant.SET_PITCH_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[2];
                BlePtzParasConstant.SET_ROLL_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[3];
                BlePtzParasConstant.SET_YAW_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[4];
                return (byte) 11;
            }
            if ((value[1] & 255) == 12) {
                BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_DEAD_ZONE = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_DEAD_ZONE = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_DEAD_ZONE = value[4] & 255;
                return (byte) 12;
            }
            if ((value[1] & 255) == 13) {
                BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_SPEED = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_SPEED = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_SPEED = value[4] & 255;
                return (byte) 13;
            }
            if ((value[1] & 255) == 14) {
                BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[4] & 255;
                return (byte) 14;
            }
            if ((value[1] & 255) == 15) {
                BlePtzParasConstant.SET_UP_OR_DOWN_OF_ROCKER_FOR_ORIENTATION = value[2] & 255;
                BlePtzParasConstant.SET_LEFT_OR_RIGHT_OF_ROCKER_FOR_ORIENTATION = value[3] & 255;
                return (byte) 15;
            }
            if ((value[1] & 255) == 16) {
                BlePtzParasConstant.SET_MOTOR_DORMANCY_SWITCH = value[2] & 255;
                return (byte) 16;
            }
            if ((value[1] & 255) == 17) {
                BlePtzParasConstant.SET_SILENT_MODE_SWITCH = value[2] & 255;
                return (byte) 17;
            }
            if ((value[1] & 255) == 18) {
                BlePtzParasConstant.SET_MANUAL_MODE_SWITCH = value[2] & 255;
                return (byte) 18;
            }
            if ((value[1] & 255) == 19) {
                BlePtzParasConstant.SET_PTZ_SELF_TIMER_SWITCH = value[2] & 255;
                return (byte) 19;
            }
            if ((value[1] & 255) == 20) {
                BlePtzParasConstant.SET_PTZ_ATTITUDE_RESET_SWITCH = value[2] & 255;
                return (byte) 20;
            }
            if ((value[1] & 255) == 21) {
                BlePtzParasConstant.SET_SELF_FOLLOW_MODE_SWITCH = value[2] & 255;
                return (byte) 21;
            }
            if ((value[1] & 255) == 22) {
                BlePtzParasConstant.SET_PHONE_CHECK_SWICTH = value[2] & 255;
                return (byte) 22;
            }
            if ((value[1] & 255) == 23) {
                BlePtzParasConstant.SET_PTZ_CALIBRATION_SWITCH = value[2] & 255;
                return (byte) 23;
            }
            if ((value[1] & 255) == 24) {
                BlePtzParasConstant.SET_PHONE_BATTERY_CHARGING_SWITCH = value[2] & 255;
                return (byte) 24;
            }
            if ((value[1] & 255) == 25) {
                BlePtzParasConstant.SET_CONTEXTUAL_MODEL = value[2] & 255;
                return (byte) 25;
            }
            if ((value[1] & 255) == 26) {
                BlePtzParasConstant.GET_IMU_FIRMWARE_BOOT_VERSION = getVersion2String(value[5], value[4], value[3], value[2]);
                BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING = getVersion2String(value[9], value[8], value[7], value[6]);
                BlePtzParasConstant.GET_GMU_FIRMWARE_BOOT_VERSION = getVersion2String(value[13], value[12], value[11], value[10]);
                BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING = getVersion2String(value[17], value[16], value[15], value[14]);
                BlePtzParasConstant.GET_GMU_FIRMWARE_ID = value[18] & 255;
                BlePtzParasConstant.GET_IMU_FIRMWARE_ID = value[19] & 255;
                return (byte) 26;
            }
            if ((value[1] & 255) == 27) {
                BlePtzParasConstant.GET_COMMUNICATION_PROTOCOL_VERSION = getVersion2String(value[3], value[2]);
                BlePtzParasConstant.GET_PRODUCT_ID_NUMBER = getVersion2String(value[9], value[8], value[7], value[6], value[5], value[4]);
                BlePtzParasConstant.GET_PTZ_MAC_ADDRESS = getVersion2String(value[15], value[14], value[13], value[12], value[11], value[10]);
                return (byte) 27;
            }
            if ((value[1] & 255) == 28) {
                BlePtzParasConstant.SET_PTZ_FOLLOW_MODE = value[2] & 255;
                BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR = value[3] & 255;
                BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR = value[4] & 255;
                BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR = value[5] & 255;
                BlePtzParasConstant.SET_PITCH_OF_PTZ_FOLLOW_DEADBAND = value[6] & 255;
                BlePtzParasConstant.SET_YAW_OF_PTZ_FOLLOW_DEADBAND = value[7] & 255;
                BlePtzParasConstant.SET_PITCH_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[8];
                BlePtzParasConstant.SET_ROLL_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[9];
                BlePtzParasConstant.SET_YAW_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[10];
                BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_DEAD_ZONE = value[11] & 255;
                BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_DEAD_ZONE = value[12] & 255;
                BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_SPEED = value[13] & 255;
                BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_SPEED = value[14] & 255;
                BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[15] & 255;
                BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[16] & 255;
                return (byte) 28;
            }
            if ((value[1] & 255) == 29) {
                BlePtzParasConstant.SET_UP_OR_DOWN_OF_ROCKER_FOR_ORIENTATION = value[2] & 255;
                BlePtzParasConstant.SET_LEFT_OR_RIGHT_OF_ROCKER_FOR_ORIENTATION = value[3] & 255;
                BlePtzParasConstant.SET_MOTOR_DORMANCY_SWITCH = value[4] & 255;
                BlePtzParasConstant.SET_SILENT_MODE_SWITCH = value[5] & 255;
                BlePtzParasConstant.SET_MANUAL_MODE_SWITCH = value[6] & 255;
                BlePtzParasConstant.SET_PTZ_SELF_TIMER_SWITCH = value[7] & 255;
                BlePtzParasConstant.SET_PTZ_ATTITUDE_RESET_SWITCH = value[8] & 255;
                BlePtzParasConstant.SET_SELF_FOLLOW_MODE_SWITCH = value[9] & 255;
                BlePtzParasConstant.SET_PHONE_CHECK_SWICTH = value[10] & 255;
                BlePtzParasConstant.SET_PTZ_CALIBRATION_SWITCH = value[11] & 255;
                BlePtzParasConstant.SET_PHONE_BATTERY_CHARGING_SWITCH = value[12] & 255;
                BlePtzParasConstant.SET_CONTEXTUAL_MODEL = value[13] & 255;
                if (this.mPtzType.equals("VILTA_MOBILE_FM300")) {
                    BlePtzParasConstant.SET_FM300_KALEIDOSCOPE_MODE_SWITCH = value[14] & 255;
                } else {
                    BlePtzParasConstant.SET_ROLL_OR_EXPOSURE_MODEL = value[14] & 255;
                }
                MoveTimelapseUtil.getInstance();
                MoveTimelapseUtil.setCameraFvShareSleep(BlePtzParasConstant.SET_MOTOR_DORMANCY_SWITCH);
                return (byte) 29;
            }
            if ((value[1] & 255) == 30) {
                BlePtzParasConstant.GET_PTZ_BATTERY_CHARGING_NOTIFY = value[2] & 255;
                BlePtzParasConstant.GET_PTZ_BATTERY_TEMPERATURE = value[3];
                BlePtzParasConstant.GET_PTZ_BATTERY_SURPLUS_CAPACITY_PERCENTAGE = value[4] & 255;
                BlePtzParasConstant.GET_PTZ_BATTERY_SURPLUS_LIFE_PERCENTAGE = value[5] & 255;
                BlePtzParasConstant.GET_PTZ_BATTERY_VOLTAGE = ((value[6] << 0) & 255) + ((value[7] << 8) & 65280);
                int tempdianliang = ((value[8] << 0) & 255) + ((value[9] << 8) & 65280);
                if (tempdianliang > 32767) {
                    BlePtzParasConstant.GET_PTZ_BATTERY_CAPACITY = tempdianliang - 65536;
                } else {
                    BlePtzParasConstant.GET_PTZ_BATTERY_CAPACITY = tempdianliang;
                }
                BlePtzParasConstant.GET_PTZ_BATTERY_SURPLUS_CAPACITY = ((value[10] << 0) & 255) + ((value[11] << 8) & 65280);
                BlePtzParasConstant.GET_PTZ_BATTERY_FULL_CAPACITY = ((value[12] << 0) & 255) + ((value[13] << 8) & 65280);
                BlePtzParasConstant.GET_PTZ_BATTERY_DESIGN_CAPACITY = ((value[14] << 0) & 255) + ((value[15] << 8) & 65280);
                BlePtzParasConstant.GET_PTZ_BATTERY_CIRCULATION_COUNT = ((value[16] << 0) & 255) + ((value[17] << 8) & 65280);
                return (byte) 30;
            }
            if ((value[1] & 255) == 37) {
                BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_PTZ_FOLLOW_DEADBAND = value[3] & 255;
                BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_DEAD_ZONE = value[4] & 255;
                BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_SPEED = value[5] & 255;
                BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[6] & 255;
                BlePtzParasConstant.GET_PTZ_FN_OPTION = value[7] & 255;
                BlePtzParasConstant.SET_FOCUS_KNOB_FUNCTION = value[10] & 255;
                BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION = value[10] & 255;
                if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 1) {
                    BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION = 21;
                }
            } else {
                if ((value[1] & 255) == 31) {
                    BlePtzParasConstant.GET_PTZ_BATTERY_CHARGING_NOTIFY = value[2] & 255;
                    BlePtzParasConstant.GET_PTZ_BATTERY_TEMPERATURE = value[3];
                    BlePtzParasConstant.GET_PTZ_BATTERY_SURPLUS_CAPACITY_PERCENTAGE = value[4] & 255;
                    BlePtzParasConstant.GET_PTZ_BATTERY_SURPLUS_LIFE_PERCENTAGE = value[5] & 255;
                    BlePtzParasConstant.GET_PTZ_BATTERY_VOLTAGE = ((value[6] << 0) & 255) + ((value[7] << 8) & 65280);
                    int tempdianliang2 = ((value[8] << 0) & 255) + ((value[9] << 8) & 65280);
                    if (tempdianliang2 > 32767) {
                        BlePtzParasConstant.GET_PTZ_BATTERY_CAPACITY = tempdianliang2 - 65536;
                    } else {
                        BlePtzParasConstant.GET_PTZ_BATTERY_CAPACITY = tempdianliang2;
                    }
                    BlePtzParasConstant.GET_PTZ_BATTERY_SURPLUS_CAPACITY = ((value[10] << 0) & 255) + ((value[11] << 8) & 65280);
                    BlePtzParasConstant.GET_PTZ_BATTERY_FULL_CAPACITY = ((value[12] << 0) & 255) + ((value[13] << 8) & 65280);
                    BlePtzParasConstant.GET_PTZ_BATTERY_DESIGN_CAPACITY = ((value[14] << 0) & 255) + ((value[15] << 8) & 65280);
                    BlePtzParasConstant.GET_PTZ_BATTERY_CIRCULATION_COUNT = ((value[16] << 0) & 255) + ((value[17] << 8) & 65280);
                    return (byte) 31;
                }
                if ((value[1] & 255) == 32) {
                    BlePtzParasConstant.GET_PITCH_OF_PTZ_MOTOR_OUTPUT = value[2] & 255;
                    BlePtzParasConstant.GET_ROLL_OF_PTZ_MOTOR_OUTPUT = value[2] & 255;
                    BlePtzParasConstant.GET_YAW_OF_PTZ_MOTOR_OUTPUT = value[2] & 255;
                    return (byte) 32;
                }
                if ((value[1] & 255) == 33) {
                    BlePtzParasConstant.GET_PITCH_OF_PTZ_REAL_TIME_ATTITUDE = value[2];
                    BlePtzParasConstant.GET_ROLL_OF_PTZ_REAL_TIME_ATTITUDE = value[3];
                    BlePtzParasConstant.GET_YAW_OF_PTZ_REAL_TIME_ATTITUDE = value[4];
                    return (byte) 33;
                }
                if ((value[1] & 255) == 49) {
                    BlePtzParasConstant.SET_ROLL_OR_EXPOSURE_MODEL = value[2] & 255;
                    return (byte) 49;
                }
                if ((value[1] & 255) == 58) {
                    BlePtzParasConstant.GET_PTZ_ACTIVATE_STATUS = value[2];
                    return (byte) 58;
                }
                if ((value[1] & 255) == 59) {
                    BlePtzParasConstant.GET_PTZ_SN_CODE = readSn(value);
                    return (byte) 59;
                }
            }
        }
        return (byte) 0;
    }

    private String readSn(byte[] value) {
        if (value.length <= 0) {
            return null;
        }
        char[] snChars = new char[14];
        for (int i = 0; i < 14; i++) {
            snChars[i] = (char) value[i + 2];
        }
        String sn = new String(snChars);
        return sn;
    }

    @NonNull
    private String getVersion2String(byte value4, byte value3, byte value2, byte value1) {
        String fourth;
        String third;
        String second;
        String first;
        if (value4 < 10) {
            fourth = "0" + ((int) value4);
        } else {
            fourth = Integer.toHexString(value4);
        }
        if (value3 < 10) {
            third = "0" + ((int) value3);
        } else {
            third = Integer.toHexString(value3);
        }
        if (value2 < 10) {
            second = "0" + ((int) value2);
        } else {
            second = Integer.toHexString(value2);
        }
        if (value1 < 10) {
            first = "0" + ((int) value1);
        } else {
            first = Integer.toHexString(value1);
        }
        return fourth + "." + third + "." + second + "." + first;
    }

    private String getVersion2String(byte value2, byte value1) {
        String second;
        String first;
        if (value2 < 10) {
            second = "0" + ((int) value2);
        } else {
            second = Integer.toHexString(value2);
        }
        if (value1 < 10) {
            first = "0" + ((int) value1);
        } else {
            first = Integer.toHexString(value1);
        }
        return second + "." + first;
    }

    private String getVersion2String(byte value6, byte value5, byte value4, byte value3, byte value2, byte value1) {
        String six;
        String five;
        String fourth;
        String third;
        String second;
        String first;
        if (value6 < 10) {
            six = "0" + ((int) value6);
        } else {
            six = Integer.toHexString(value6);
        }
        if (value5 < 10) {
            five = "0" + ((int) value5);
        } else {
            five = Integer.toHexString(value5);
        }
        if (value4 < 10) {
            fourth = "0" + ((int) value4);
        } else {
            fourth = Integer.toHexString(value4);
        }
        if (value3 < 10) {
            third = "0" + ((int) value3);
        } else {
            third = Integer.toHexString(value3);
        }
        if (value2 < 10) {
            second = "0" + ((int) value2);
        } else {
            second = Integer.toHexString(value2);
        }
        if (value1 < 10) {
            first = "0" + ((int) value1);
        } else {
            first = Integer.toHexString(value1);
        }
        return six + ":" + five + ":" + fourth + ":" + third + ":" + second + ":" + first;
    }
}
