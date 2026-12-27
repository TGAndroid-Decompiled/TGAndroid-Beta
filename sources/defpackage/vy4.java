package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class vy4 {
    public static final x4b b = new x4b(0);
    public final bz4 a;

    public vy4(bz4 bz4Var) {
        this.a = bz4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        x4b x4bVar = b;
        x4b x4bVar2 = (x4b) x4bVar.get(classLoader);
        if (x4bVar2 == null) {
            x4bVar2 = new x4b(0);
            x4bVar.put(classLoader, x4bVar2);
        }
        Class cls = (Class) x4bVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            x4bVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(qz6.n("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(qz6.n("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final yx4 a(String str) {
        try {
            return (yx4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(qz6.n("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(qz6.n("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(qz6.n("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(qz6.n("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
