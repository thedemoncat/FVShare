package com.freevisiontech.fvmobile.utils;

import android.content.Context;
import android.support.annotation.NonNull;
import com.freevisiontech.fvmobile.application.MyApplication;
import com.freevisiontech.fvmobile.common.BleConstant;
import com.vise.log.ViseLog;
import java.util.HashMap;
import java.util.Map;

/**
 * Разбор кадров, приходящих от стабилизатора по BLE.
 *
 * Кадр всегда 20 байт. Тег в байте 0: 0x3A — запрос одного параметра,
 * 0xA3 — ответ на него, 0x5A — запись параметра, 0xA5 — подтверждение записи,
 * 0x55 — асинхронная синхронизация статуса. Многобайтовые значения — little-endian.
 */
public class BleNotifyDataUtil {
    private static final int FRAME_TAG_PARAMETER_REPLY = 0xA3;
    private static final int FRAME_TAG_SET = 0x5A;
    private static final int FRAME_TAG_SET_ACK = 0xA5;
    private static final int FRAME_TAG_STATUS_SYNC = 0x55;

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

    public void init(Context context2) {
        if (this.context == null) {
            this.context = context2;
            this.mPtzType = MyApplication.CURRENT_PTZ_TYPE;
        }
    }

    public void destroy() {
        if (bleNotifyDataUtil != null) {
            bleNotifyDataUtil = null;
        }
    }

    public static void createMap() {
        ViseLog.m1466e("createMap");
        map = new HashMap();
        changeMap = new HashMap();
        map.put(BleConstant.SHUTTER, 0);
        map.put(BleConstant.ISO, 0);
        map.put(BleConstant.f1095WB, 0);
        map.put(BleConstant.FOCUS, 0);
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
        ViseLog.m1466e("resetMap");
        map.clear();
        map.put(BleConstant.SHUTTER, 0);
        map.put(BleConstant.ISO, 0);
        map.put(BleConstant.f1095WB, 0);
        map.put(BleConstant.FOCUS, 0);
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

    /**
     * Асинхронный статус: кадр 0x55, байт 1 — номер статуса (1..14), байт 2 — значение.
     */
    public Map<Byte, Boolean> setPtzStatusSyncNotifyData(byte[] value) {
        if (value == null) {
            return null;
        }
        if ((value[0] & 255) == FRAME_TAG_STATUS_SYNC) {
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

    /**
     * Ответ стабилизатора на запись параметра (тег 0x5A или 0xA5).
     * Возвращает номер параметра, 0 — кадр не распознан.
     */
    public byte setPtzSettingParametersNotifyData(byte[] value) {
        if (value == null) {
            return 0;
        }
        if ((value[0] & 255) != FRAME_TAG_SET_ACK && (value[0] & 255) != FRAME_TAG_SET) {
            return 0;
        }
        switch (value[1] & 255) {
            case 4:
                BlePtzParasConstant.SET_PTZ_RESET_TO_DEFAULT = value[2] & 255;
                return 4;
            case 5:
                BlePtzParasConstant.SET_PTZ_FOLLOW_MODE = value[2] & 255;
                return 5;
            case 9:
                BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR = value[4] & 255;
                return 9;
            case 10:
                BlePtzParasConstant.SET_PITCH_OF_PTZ_FOLLOW_DEADBAND = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_PTZ_FOLLOW_DEADBAND = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_PTZ_FOLLOW_DEADBAND = value[4] & 255;
                return 10;
            case 11:
                BlePtzParasConstant.SET_PITCH_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[2];
                BlePtzParasConstant.SET_ROLL_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[3];
                BlePtzParasConstant.SET_YAW_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[4];
                return 11;
            case 12:
                BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_DEAD_ZONE = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_DEAD_ZONE = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_DEAD_ZONE = value[4] & 255;
                return 12;
            case 13:
                BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_SPEED = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_SPEED = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_SPEED = value[4] & 255;
                return 13;
            case 14:
                BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[4] & 255;
                return 14;
            case 15:
                BlePtzParasConstant.SET_UP_OR_DOWN_OF_ROCKER_FOR_ORIENTATION = value[2] & 255;
                BlePtzParasConstant.SET_LEFT_OR_RIGHT_OF_ROCKER_FOR_ORIENTATION = value[3] & 255;
                return 15;
            case 16:
                BlePtzParasConstant.SET_MOTOR_DORMANCY_SWITCH = value[2] & 255;
                return 16;
            case 17:
                BlePtzParasConstant.SET_SILENT_MODE_SWITCH = value[2] & 255;
                return 17;
            case 18:
                BlePtzParasConstant.SET_MANUAL_MODE_SWITCH = value[2] & 255;
                return 18;
            case 19:
                BlePtzParasConstant.SET_PTZ_SELF_TIMER_SWITCH = value[2] & 255;
                return 19;
            case 20:
                BlePtzParasConstant.SET_PTZ_ATTITUDE_RESET_SWITCH = value[2] & 255;
                return 20;
            case 21:
                BlePtzParasConstant.SET_SELF_FOLLOW_MODE_SWITCH = value[2] & 255;
                return 21;
            case 22:
                BlePtzParasConstant.SET_PHONE_CHECK_SWICTH = value[2] & 255;
                return 22;
            case 23:
                BlePtzParasConstant.SET_PTZ_CALIBRATION_SWITCH = value[2] & 255;
                return 23;
            case 24:
                BlePtzParasConstant.SET_PHONE_BATTERY_CHARGING_SWITCH = value[2] & 255;
                return 24;
            case 25:
                BlePtzParasConstant.SET_CONTEXTUAL_MODEL = value[2] & 255;
                return 25;
            case 34:
                return 34;
            case 35:
                return 35;
            case 36:
                return 36;
            case 37:
                return 37;
            case 38:
                return 38;
            case 39:
                return 39;
            case 40:
                return 40;
            case 49:
                if (this.mPtzType.equals(BleConstant.FM_300)) {
                    BlePtzParasConstant.SET_FM300_KALEIDOSCOPE_MODE_SWITCH = value[2] & 255;
                } else {
                    BlePtzParasConstant.SET_ROLL_OR_EXPOSURE_MODEL = value[2] & 255;
                }
                return 49;
            case 86:
                BlePtzParasConstant.SET_FOCUS_KNOB_FUNCTION = value[2] & 255;
                BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION = value[2] & 255;
                if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 1) {
                    BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION = 21;
                }
                return 86;
            default:
                return 0;
        }
    }

    /**
     * Ответ стабилизатора на запрос параметра (тег 0xA3).
     * Байт 1 — номер параметра, дальше его значение. Возвращает номер параметра,
     * 0 — кадр не распознан.
     */
    public byte setPtzGetParametersNotifyData(byte[] value) {
        if (value == null) {
            return 0;
        }
        if ((value[0] & 255) != FRAME_TAG_PARAMETER_REPLY) {
            return 0;
        }
        switch (value[1] & 255) {
            case 5:
                BlePtzParasConstant.SET_PTZ_FOLLOW_MODE = value[2] & 255;
                return 5;
            case 9:
                BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR = value[4] & 255;
                return 9;
            case 10:
                BlePtzParasConstant.SET_PITCH_OF_PTZ_FOLLOW_DEADBAND = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_PTZ_FOLLOW_DEADBAND = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_PTZ_FOLLOW_DEADBAND = value[4] & 255;
                return 10;
            case 11:
                BlePtzParasConstant.SET_PITCH_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[2];
                BlePtzParasConstant.SET_ROLL_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[3];
                BlePtzParasConstant.SET_YAW_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING = value[4];
                return 11;
            case 12:
                BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_DEAD_ZONE = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_DEAD_ZONE = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_DEAD_ZONE = value[4] & 255;
                return 12;
            case 13:
                BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_SPEED = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_SPEED = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_SPEED = value[4] & 255;
                return 13;
            case 14:
                BlePtzParasConstant.SET_PITCH_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[2] & 255;
                BlePtzParasConstant.SET_ROLL_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[3] & 255;
                BlePtzParasConstant.SET_YAW_OF_ROCKER_FOR_SENSITIVITY_CURVE = value[4] & 255;
                return 14;
            case 15:
                BlePtzParasConstant.SET_UP_OR_DOWN_OF_ROCKER_FOR_ORIENTATION = value[2] & 255;
                BlePtzParasConstant.SET_LEFT_OR_RIGHT_OF_ROCKER_FOR_ORIENTATION = value[3] & 255;
                return 15;
            case 16:
                BlePtzParasConstant.SET_MOTOR_DORMANCY_SWITCH = value[2] & 255;
                return 16;
            case 17:
                BlePtzParasConstant.SET_SILENT_MODE_SWITCH = value[2] & 255;
                return 17;
            case 18:
                BlePtzParasConstant.SET_MANUAL_MODE_SWITCH = value[2] & 255;
                return 18;
            case 19:
                BlePtzParasConstant.SET_PTZ_SELF_TIMER_SWITCH = value[2] & 255;
                return 19;
            case 20:
                BlePtzParasConstant.SET_PTZ_ATTITUDE_RESET_SWITCH = value[2] & 255;
                return 20;
            case 21:
                BlePtzParasConstant.SET_SELF_FOLLOW_MODE_SWITCH = value[2] & 255;
                return 21;
            case 22:
                BlePtzParasConstant.SET_PHONE_CHECK_SWICTH = value[2] & 255;
                return 22;
            case 23:
                BlePtzParasConstant.SET_PTZ_CALIBRATION_SWITCH = value[2] & 255;
                return 23;
            case 24:
                BlePtzParasConstant.SET_PHONE_BATTERY_CHARGING_SWITCH = value[2] & 255;
                return 24;
            case 25:
                BlePtzParasConstant.SET_CONTEXTUAL_MODEL = value[2] & 255;
                return 25;
            case 26:
                BlePtzParasConstant.GET_IMU_FIRMWARE_BOOT_VERSION =
                        getVersion2String(value[5], value[4], value[3], value[2]);
                BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING =
                        getVersion2String(value[9], value[8], value[7], value[6]);
                BlePtzParasConstant.GET_GMU_FIRMWARE_BOOT_VERSION =
                        getVersion2String(value[13], value[12], value[11], value[10]);
                BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING =
                        getVersion2String(value[17], value[16], value[15], value[14]);
                BlePtzParasConstant.GET_GMU_FIRMWARE_ID = value[18] & 255;
                BlePtzParasConstant.GET_IMU_FIRMWARE_ID = value[19] & 255;
                return 26;
            case 27:
                BlePtzParasConstant.GET_COMMUNICATION_PROTOCOL_VERSION =
                        getVersion2String(value[3], value[2]);
                BlePtzParasConstant.GET_PRODUCT_ID_NUMBER =
                        getVersion2String(value[9], value[8], value[7], value[6], value[5], value[4]);
                BlePtzParasConstant.GET_PTZ_MAC_ADDRESS =
                        getVersion2String(value[15], value[14], value[13], value[12], value[11], value[10]);
                return 27;
            case 28:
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
                return 28;
            case 29:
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
                if (this.mPtzType.equals(BleConstant.FM_300)) {
                    BlePtzParasConstant.SET_FM300_KALEIDOSCOPE_MODE_SWITCH = value[14] & 255;
                } else {
                    BlePtzParasConstant.SET_ROLL_OR_EXPOSURE_MODEL = value[14] & 255;
                }
                MoveTimelapseUtil.getInstance();
                MoveTimelapseUtil.setCameraFvShareSleep(BlePtzParasConstant.SET_MOTOR_DORMANCY_SWITCH);
                return 29;
            case 30:
                readBatteryParameters(value);
                return 30;
            case 31:
                readBatteryParameters(value);
                return 31;
            case 32:
                /* в оригинале все три оси читаются из value[2] */
                BlePtzParasConstant.GET_PITCH_OF_PTZ_MOTOR_OUTPUT = value[2] & 255;
                BlePtzParasConstant.GET_ROLL_OF_PTZ_MOTOR_OUTPUT = value[2] & 255;
                BlePtzParasConstant.GET_YAW_OF_PTZ_MOTOR_OUTPUT = value[2] & 255;
                return 32;
            case 33:
                BlePtzParasConstant.GET_PITCH_OF_PTZ_REAL_TIME_ATTITUDE = value[2];
                BlePtzParasConstant.GET_ROLL_OF_PTZ_REAL_TIME_ATTITUDE = value[3];
                BlePtzParasConstant.GET_YAW_OF_PTZ_REAL_TIME_ATTITUDE = value[4];
                return 33;
            case 37:
                /* в оригинале метод возвращает 0, а не 37 */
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
                return 0;
            case 49:
                BlePtzParasConstant.SET_ROLL_OR_EXPOSURE_MODEL = value[2] & 255;
                return 49;
            case 58:
                BlePtzParasConstant.GET_PTZ_ACTIVATE_STATUS = value[2];
                return 58;
            case 59:
                BlePtzParasConstant.GET_PTZ_SN_CODE = readSn(value);
                return 59;
            default:
                return 0;
        }
    }

    /**
     * Параметры 30 и 31 несут один и тот же блок телеметрии батареи.
     */
    private void readBatteryParameters(byte[] value) {
        BlePtzParasConstant.GET_PTZ_BATTERY_CHARGING_NOTIFY = value[2] & 255;
        BlePtzParasConstant.GET_PTZ_BATTERY_TEMPERATURE = value[3];
        BlePtzParasConstant.GET_PTZ_BATTERY_SURPLUS_CAPACITY_PERCENTAGE = value[4] & 255;
        BlePtzParasConstant.GET_PTZ_BATTERY_SURPLUS_LIFE_PERCENTAGE = value[5] & 255;
        BlePtzParasConstant.GET_PTZ_BATTERY_VOLTAGE = readInt16(value, 6);
        int capacity = readInt16(value, 8);
        if (capacity > 32767) {
            capacity -= 65536;
        }
        BlePtzParasConstant.GET_PTZ_BATTERY_CAPACITY = capacity;
        BlePtzParasConstant.GET_PTZ_BATTERY_SURPLUS_CAPACITY = readInt16(value, 10);
        BlePtzParasConstant.GET_PTZ_BATTERY_FULL_CAPACITY = readInt16(value, 12);
        BlePtzParasConstant.GET_PTZ_BATTERY_DESIGN_CAPACITY = readInt16(value, 14);
        BlePtzParasConstant.GET_PTZ_BATTERY_CIRCULATION_COUNT = readInt16(value, 16);
    }

    private static int readInt16(byte[] value, int offset) {
        return (value[offset] & 255) | ((value[offset + 1] & 255) << 8);
    }

    private String readSn(byte[] value) {
        if (value.length <= 0) {
            return null;
        }
        char[] snChars = new char[14];
        for (int i = 0; i < 14; i++) {
            snChars[i] = (char) value[i + 2];
        }
        return new String(snChars);
    }

    @NonNull
    private String getVersion2String(byte value4, byte value3, byte value2, byte value1) {
        String fourth;
        String third;
        String second;
        String first;
        if (value4 < 10) {
            fourth = "0" + value4;
        } else {
            fourth = Integer.toHexString(value4);
        }
        if (value3 < 10) {
            third = "0" + value3;
        } else {
            third = Integer.toHexString(value3);
        }
        if (value2 < 10) {
            second = "0" + value2;
        } else {
            second = Integer.toHexString(value2);
        }
        if (value1 < 10) {
            first = "0" + value1;
        } else {
            first = Integer.toHexString(value1);
        }
        return fourth + "." + third + "." + second + "." + first;
    }

    private String getVersion2String(byte value2, byte value1) {
        String second;
        String first;
        if (value2 < 10) {
            second = "0" + value2;
        } else {
            second = Integer.toHexString(value2);
        }
        if (value1 < 10) {
            first = "0" + value1;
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
            six = "0" + value6;
        } else {
            six = Integer.toHexString(value6);
        }
        if (value5 < 10) {
            five = "0" + value5;
        } else {
            five = Integer.toHexString(value5);
        }
        if (value4 < 10) {
            fourth = "0" + value4;
        } else {
            fourth = Integer.toHexString(value4);
        }
        if (value3 < 10) {
            third = "0" + value3;
        } else {
            third = Integer.toHexString(value3);
        }
        if (value2 < 10) {
            second = "0" + value2;
        } else {
            second = Integer.toHexString(value2);
        }
        if (value1 < 10) {
            first = "0" + value1;
        } else {
            first = Integer.toHexString(value1);
        }
        return six + ":" + five + ":" + fourth + ":" + third + ":" + second + ":" + first;
    }
}
