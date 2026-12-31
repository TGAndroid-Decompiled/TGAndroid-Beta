package defpackage;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
public final class wi2 {
    public static final wi2 c = new wi2();
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();

    public static void b(HashMap hashMap, vi2 vi2Var, m66 m66Var, Class cls) {
        m66 m66Var2 = (m66) hashMap.get(vi2Var);
        if (m66Var2 != null) {
            if (m66Var == m66Var2) {
                return;
            }
            String name = vi2Var.b.getName();
            String name2 = cls.getName();
            throw new IllegalArgumentException("Method " + name + " in " + name2 + " already declared with different @OnLifecycleEvent value: previous value " + m66Var2 + ", new value " + m66Var);
        }
        hashMap.put(vi2Var, m66Var);
    }

    public final ui2 a(Class cls, Method[] methodArr) {
        Class<?>[] interfaces;
        int i;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.a;
        if (superclass != null) {
            ui2 ui2Var = (ui2) hashMap2.get(superclass);
            if (ui2Var == null) {
                ui2Var = a(superclass, null);
            }
            hashMap.putAll(ui2Var.b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            ui2 ui2Var2 = (ui2) hashMap2.get(cls2);
            if (ui2Var2 == null) {
                ui2Var2 = a(cls2, null);
            }
            for (Map.Entry entry : ui2Var2.b.entrySet()) {
                b(hashMap, (vi2) entry.getKey(), (m66) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e);
            }
        }
        boolean z = false;
        for (Method method : methodArr) {
            cy7 cy7Var = (cy7) method.getAnnotation(cy7.class);
            if (cy7Var != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (w66.class.isAssignableFrom(parameterTypes[0])) {
                        i = 1;
                    } else {
                        qf6.j("invalid parameter type. Must be one and instanceof LifecycleOwner");
                        return null;
                    }
                } else {
                    i = 0;
                }
                m66 value = cy7Var.value();
                if (parameterTypes.length > 1) {
                    if (m66.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == m66.ON_ANY) {
                            i = 2;
                        } else {
                            qf6.j("Second arg is supported only for ON_ANY value");
                            return null;
                        }
                    } else {
                        qf6.j("invalid parameter type. second arg must be an event");
                        return null;
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new vi2(i, method), value, cls);
                    z = true;
                } else {
                    qf6.j("cannot have more than 2 params");
                    return null;
                }
            }
        }
        ui2 ui2Var3 = new ui2(hashMap);
        hashMap2.put(cls, ui2Var3);
        this.b.put(cls, Boolean.valueOf(z));
        return ui2Var3;
    }
}
