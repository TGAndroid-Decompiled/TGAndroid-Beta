package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class xs4 {
    public static final lra b = new lra(0);
    public final dt4 a;

    public xs4(dt4 dt4Var) {
        this.a = dt4Var;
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
            throw new RuntimeException(en4.x("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(en4.x("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final as4 a(String str) {
        try {
            return (as4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(en4.x("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(en4.x("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(en4.x("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(en4.x("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
