package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class ws4 {
    public static final lra b = new lra(0);
    public final ct4 a;

    public ws4(ct4 ct4Var) {
        this.a = ct4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        lra lraVar = b;
        lra lraVar2 = (lra) lraVar.get(classLoader);
        if (lraVar2 == null) {
            lraVar2 = new lra(0);
            lraVar.put(classLoader, lraVar2);
        }
        Class cls = (Class) lraVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            lraVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(jg4.y("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(jg4.y("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final zr4 a(String str) {
        try {
            return (zr4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(jg4.y("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(jg4.y("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(jg4.y("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(jg4.y("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
