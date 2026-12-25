package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class zy4 {
    public static final f4b b = new f4b(0);
    public final fz4 a;

    public zy4(fz4 fz4Var) {
        this.a = fz4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        f4b f4bVar = b;
        f4b f4bVar2 = (f4b) f4bVar.get(classLoader);
        if (f4bVar2 == null) {
            f4bVar2 = new f4b(0);
            f4bVar.put(classLoader, f4bVar2);
        }
        Class cls = (Class) f4bVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            f4bVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(jz6.n("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(jz6.n("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final cy4 a(String str) {
        try {
            return (cy4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(jz6.n("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(jz6.n("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(jz6.n("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(jz6.n("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
