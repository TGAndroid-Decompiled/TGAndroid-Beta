package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class xx4 {
    public static final j3b b = new j3b(0);
    public final dy4 a;

    public xx4(dy4 dy4Var) {
        this.a = dy4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        j3b j3bVar = b;
        j3b j3bVar2 = (j3b) j3bVar.get(classLoader);
        if (j3bVar2 == null) {
            j3bVar2 = new j3b(0);
            j3bVar.put(classLoader, j3bVar2);
        }
        Class cls = (Class) j3bVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            j3bVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(ny6.m("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(ny6.m("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final ax4 a(String str) {
        try {
            return (ax4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(ny6.m("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(ny6.m("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(ny6.m("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(ny6.m("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
