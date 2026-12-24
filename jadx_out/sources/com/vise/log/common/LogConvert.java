package com.vise.log.common;

import com.vise.log.parser.Parser;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class LogConvert {
    private static int getArrayDimension(Object object) {
        int dim = 0;
        for (int i = 0; i < object.toString().length() && object.toString().charAt(i) == '['; i++) {
            dim++;
        }
        return dim;
    }

    private static boolean isArray(Object object) {
        return object.getClass().isArray();
    }

    private static char getType(Object object) {
        if (!isArray(object)) {
            return (char) 0;
        }
        String str = object.toString();
        return str.substring(str.lastIndexOf("[") + 1, str.lastIndexOf("[") + 2).charAt(0);
    }

    private static void traverseArray(StringBuilder result, Object array) {
        if (isArray(array)) {
            if (getArrayDimension(array) == 1) {
                switch (getType(array)) {
                    case 'B':
                        result.append(Arrays.toString((byte[]) array));
                        break;
                    case 'D':
                        result.append(Arrays.toString((double[]) array));
                        break;
                    case 'F':
                        result.append(Arrays.toString((float[]) array));
                        break;
                    case 'I':
                        result.append(Arrays.toString((int[]) array));
                        break;
                    case 'J':
                        result.append(Arrays.toString((long[]) array));
                        break;
                    case 'L':
                        Object[] objects = (Object[]) array;
                        result.append("[");
                        for (int i = 0; i < objects.length; i++) {
                            result.append(objectToString(objects[i]));
                            if (i != objects.length - 1) {
                                result.append(",");
                            }
                        }
                        result.append("]");
                        break;
                    case 'S':
                        result.append(Arrays.toString((short[]) array));
                        break;
                    case 'Z':
                        result.append(Arrays.toString((boolean[]) array));
                        break;
                    default:
                        result.append(Arrays.toString((Object[]) array));
                        break;
                }
                return;
            }
            result.append("[");
            for (int i2 = 0; i2 < ((Object[]) array).length; i2++) {
                traverseArray(result, ((Object[]) array)[i2]);
                if (i2 != ((Object[]) array).length - 1) {
                    result.append(",");
                }
            }
            result.append("]");
            return;
        }
        result.append("not a array!!");
    }

    private static String parseArray(Object array) {
        StringBuilder result = new StringBuilder();
        traverseArray(result, array);
        return result.toString();
    }

    public static String objectToString(Object object) {
        return objectToString(object, 0);
    }

    private static boolean isStaticInnerClass(Class cla) {
        if (cla != null && cla.isMemberClass()) {
            int modifiers = cla.getModifiers();
            if ((modifiers & 8) == 8) {
                return true;
            }
        }
        return false;
    }

    private static String objectToString(Object object, int childLevel) {
        if (object == null) {
            return "Object[object is null]";
        }
        if (childLevel > 2) {
            return object.toString();
        }
        if (LogConstant.getParsers() != null && LogConstant.getParsers().size() > 0) {
            for (Parser parser : LogConstant.getParsers()) {
                if (parser.parseClassType().isAssignableFrom(object.getClass())) {
                    return parser.parseString(object);
                }
            }
        }
        if (isArray(object)) {
            return parseArray(object);
        }
        if (object.toString().startsWith(object.getClass().getName() + "@")) {
            StringBuilder builder = new StringBuilder();
            getClassFields(object.getClass(), builder, object, false, childLevel);
            for (Class<? super Object> superclass = object.getClass().getSuperclass(); !superclass.equals(Object.class); superclass = superclass.getSuperclass()) {
                getClassFields(superclass, builder, object, true, childLevel);
            }
            return builder.toString();
        }
        return object.toString();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:56:0x015c  */
    /* JADX WARN: Code duplicated, block: B:61:0x018a  */
    /* JADX WARN: Code duplicated, block: B:78:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:84:0x0228  */
    private static void getClassFields(Class cla, StringBuilder builder, Object o, boolean isSubClass, int childOffset) {
        Field field;
        Object subObject;
        String string;
        String string2;
        String string3;
        if (cla.equals(Object.class)) {
            return;
        }
        if (isSubClass) {
            builder.append(LogConstant.f1180BR).append(LogConstant.f1180BR).append("=> ");
        }
        builder.append(cla.getSimpleName()).append(" {");
        Field[] fields = cla.getDeclaredFields();
        int i = 0;
        while (true) {
            if (i >= fields.length) {
                if (builder.toString().endsWith("{")) {
                    builder.append("}");
                    return;
                } else {
                    builder.replace(builder.length() - 2, builder.length() - 1, "}");
                    return;
                }
            }
            field = fields[i];
            field.setAccessible(true);
            if (!cla.isMemberClass() || isStaticInnerClass(cla) || i != 0) {
                subObject = null;
                try {
                    Object subObject2 = field.get(o);
                    if (subObject2 == null) {
                        String formatString = "%s = %s, ";
                        Object[] objArr = new Object[2];
                        objArr[0] = field.getName();
                        if (subObject2 == null) {
                            string3 = "null";
                        } else {
                            string3 = subObject2.toString();
                        }
                        objArr[1] = string3;
                        builder.append(String.format(formatString, objArr));
                    } else if (isStaticInnerClass(cla) || (!field.getName().equals("$change") && !field.getName().equalsIgnoreCase("this$0"))) {
                        if (subObject2 instanceof String) {
                            subObject2 = "\"" + subObject2 + "\"";
                        } else if (subObject2 instanceof Character) {
                            subObject2 = "'" + subObject2 + "'";
                        }
                        if (childOffset < 2) {
                            subObject2 = objectToString(subObject2, childOffset + 1);
                        }
                        String formatString2 = "%s = %s, ";
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = field.getName();
                        if (subObject2 == null) {
                            string3 = "null";
                        } else {
                            string3 = subObject2.toString();
                        }
                        objArr2[1] = string3;
                        builder.append(String.format(formatString2, objArr2));
                    }
                } catch (IllegalAccessException e) {
                    Object subObject3 = e;
                    if (subObject3 == null) {
                        String formatString3 = "%s = %s, ";
                        Object[] objArr3 = new Object[2];
                        objArr3[0] = field.getName();
                        if (subObject3 == null) {
                            string2 = "null";
                        } else {
                            string2 = subObject3.toString();
                        }
                        objArr3[1] = string2;
                        builder.append(String.format(formatString3, objArr3));
                    } else if (isStaticInnerClass(cla) || (!field.getName().equals("$change") && !field.getName().equalsIgnoreCase("this$0"))) {
                        if (subObject3 instanceof String) {
                            subObject3 = "\"" + subObject3 + "\"";
                        } else if (subObject3 instanceof Character) {
                            subObject3 = "'" + subObject3 + "'";
                        }
                        if (childOffset < 2) {
                            subObject3 = objectToString(subObject3, childOffset + 1);
                        }
                        String formatString4 = "%s = %s, ";
                        Object[] objArr4 = new Object[2];
                        objArr4[0] = field.getName();
                        if (subObject3 == null) {
                            string2 = "null";
                        } else {
                            string2 = subObject3.toString();
                        }
                        objArr4[1] = string2;
                        builder.append(String.format(formatString4, objArr4));
                    }
                } catch (Throwable th) {
                    if (0 != 0) {
                        if (!isStaticInnerClass(cla)) {
                            if (field.getName().equals("$change")) {
                                continue;
                            } else if (field.getName().equalsIgnoreCase("this$0")) {
                            }
                        }
                        if (subObject instanceof String) {
                            subObject = "\"" + ((Object) null) + "\"";
                        } else if (subObject instanceof Character) {
                            subObject = "'" + ((Object) null) + "'";
                        }
                        if (childOffset >= 2) {
                            break;
                        }
                        subObject = objectToString(subObject, childOffset + 1);
                        break;
                    }
                    break;
                    String formatString5 = "%s = %s, ";
                    Object[] objArr5 = new Object[2];
                    objArr5[0] = field.getName();
                    if (subObject == null) {
                        string = "null";
                    } else {
                        string = subObject.toString();
                    }
                    objArr5[1] = string;
                    builder.append(String.format(formatString5, objArr5));
                    throw th;
                }
            }
            i++;
        }
        String formatString6 = "%s = %s, ";
        Object[] objArr6 = new Object[2];
        objArr6[0] = field.getName();
        if (subObject == null) {
            string = "null";
        } else {
            string = subObject.toString();
        }
        objArr6[1] = string;
        builder.append(String.format(formatString6, objArr6));
        throw th;
    }

    public static String printDividingLine(int dir) {
        switch (dir) {
            case 1:
                return "╔═══════════════════════════════════════════════════════════════════════════════════════════════════════════════════";
            case 2:
                return "╚═══════════════════════════════════════════════════════════════════════════════════════════════════════════════════";
            case 3:
                return "║ ";
            case 4:
                return "╟───────────────────────────────────────────────────────────────────────────────────────────────────────────────────";
            default:
                return "";
        }
    }

    public static List<String> largeStringToList(String msg) {
        List<String> stringList = new ArrayList<>();
        int index = 0;
        int countOfSub = msg.length() / 3072;
        if (countOfSub > 0) {
            for (int i = 0; i < countOfSub; i++) {
                String sub = msg.substring(index, index + 3072);
                stringList.add(sub);
                index += 3072;
            }
            stringList.add(msg.substring(index, msg.length()));
        } else {
            stringList.add(msg);
        }
        return stringList;
    }

    public static String shorten(String string, int count, int length) {
        if (string == null) {
            return null;
        }
        String resultString = string;
        if (Math.abs(length) < resultString.length()) {
            if (length > 0) {
                resultString = string.substring(0, length);
            }
            if (length < 0) {
                resultString = string.substring(string.length() + length, string.length());
            }
        }
        return Math.abs(count) > resultString.length() ? String.format("%" + count + "s", resultString) : resultString;
    }

    public static String shortenClassName(String className, int count, int maxLength) throws Exception {
        String className2 = shortenPackagesName(className, count);
        if (className2 == null) {
            return null;
        }
        if (maxLength != 0 && maxLength <= className2.length()) {
            if (maxLength < 0) {
                int maxLength2 = -maxLength;
                StringBuilder builder = new StringBuilder();
                int index = className2.length() - 1;
                while (index > 0) {
                    int i = className2.lastIndexOf(46, index);
                    if (i == -1) {
                        if (builder.length() > 0 && builder.length() + index + 1 > maxLength2) {
                            builder.insert(0, '*');
                            break;
                        }
                        builder.insert(0, className2.substring(0, index + 1));
                        index = i - 1;
                    } else {
                        if (builder.length() > 0 && builder.length() + ((index + 1) - i) + 1 > maxLength2) {
                            builder.insert(0, '*');
                            break;
                        }
                        builder.insert(0, className2.substring(i, index + 1));
                        index = i - 1;
                    }
                }
                String className3 = builder.toString();
                return className3;
            }
            StringBuilder builder2 = new StringBuilder();
            int index2 = 0;
            while (index2 < className2.length()) {
                int i2 = className2.indexOf(46, index2);
                if (i2 == -1) {
                    if (builder2.length() > 0) {
                        builder2.insert(builder2.length(), '*');
                        break;
                    }
                    builder2.insert(builder2.length(), className2.substring(index2, className2.length()));
                    break;
                }
                if (builder2.length() > 0 && i2 + 1 > maxLength) {
                    builder2.insert(builder2.length(), '*');
                    break;
                }
                builder2.insert(builder2.length(), className2.substring(index2, i2 + 1));
                index2 = i2 + 1;
            }
            String className4 = builder2.toString();
            return className4;
        }
        return className2;
    }

    private static String shortenPackagesName(String className, int count) {
        if (className == null) {
            return null;
        }
        if (count != 0) {
            StringBuilder builder = new StringBuilder();
            if (count > 0) {
                int points = 1;
                int index = 0;
                while (index < className.length()) {
                    int i = className.indexOf(46, index);
                    if (i == -1) {
                        builder.insert(builder.length(), className.substring(index, className.length()));
                        break;
                    }
                    if (points == count) {
                        builder.insert(builder.length(), className.substring(index, i));
                        break;
                    }
                    builder.insert(builder.length(), className.substring(index, i + 1));
                    index = i + 1;
                    points++;
                }
            } else if (count < 0) {
                String exceptString = shortenPackagesName(className, -count);
                if (className.equals(exceptString)) {
                    int from = className.lastIndexOf(46) + 1;
                    int to = className.length();
                    builder.insert(builder.length(), className.substring(from, to));
                } else {
                    return className.replaceFirst(exceptString + '.', "");
                }
            }
            return builder.toString();
        }
        return className;
    }
}
