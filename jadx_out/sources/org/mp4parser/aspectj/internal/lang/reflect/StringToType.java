package org.mp4parser.aspectj.internal.lang.reflect;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.StringTokenizer;
import org.mp4parser.aspectj.lang.reflect.AjTypeSystem;

/* JADX INFO: loaded from: classes16.dex */
public class StringToType {
    public static Type[] commaSeparatedListToTypeArray(String typeNames, Class classScope) throws ClassNotFoundException {
        StringTokenizer strTok = new StringTokenizer(typeNames, ",");
        Type[] ret = new Type[strTok.countTokens()];
        int index = 0;
        while (strTok.hasMoreTokens()) {
            String typeName = strTok.nextToken().trim();
            ret[index] = stringToType(typeName, classScope);
            index++;
        }
        return ret;
    }

    public static Type stringToType(String typeName, Class classScope) throws ClassNotFoundException {
        Type typeMakeParameterizedType;
        try {
            if (typeName.indexOf("<") == -1) {
                typeMakeParameterizedType = AjTypeSystem.getAjType(Class.forName(typeName, false, classScope.getClassLoader()));
            } else {
                typeMakeParameterizedType = makeParameterizedType(typeName, classScope);
            }
            return typeMakeParameterizedType;
        } catch (ClassNotFoundException e) {
            TypeVariable[] tVars = classScope.getTypeParameters();
            for (int i = 0; i < tVars.length; i++) {
                if (tVars[i].getName().equals(typeName)) {
                    return tVars[i];
                }
            }
            throw new ClassNotFoundException(typeName);
        }
    }

    private static Type makeParameterizedType(String typeName, Class classScope) throws ClassNotFoundException {
        int paramStart = typeName.indexOf(60);
        String baseName = typeName.substring(0, paramStart);
        Class<?> cls = Class.forName(baseName, false, classScope.getClassLoader());
        int paramEnd = typeName.lastIndexOf(62);
        String params = typeName.substring(paramStart + 1, paramEnd);
        Type[] typeParams = commaSeparatedListToTypeArray(params, classScope);
        return new C17711(typeParams, cls);
    }

    /* JADX INFO: renamed from: org.mp4parser.aspectj.internal.lang.reflect.StringToType$1 */
    static class C17711 implements ParameterizedType {
        final /* synthetic */ Class val$baseClass;
        final /* synthetic */ Type[] val$typeParams;

        C17711(Type[] typeArr, Class cls) {
            this.val$typeParams = typeArr;
            this.val$baseClass = cls;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.val$typeParams;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.val$baseClass;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.val$baseClass.getEnclosingClass();
        }
    }
}
