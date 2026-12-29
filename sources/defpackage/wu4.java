package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class wu4 {
    public static final qva b = new qva(0);
    public final cv4 a;

    public wu4(cv4 cv4Var) {
        this.a = cv4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        qva qvaVar = b;
        qva qvaVar2 = (qva) qvaVar.get(classLoader);
        if (qvaVar2 == null) {
            qvaVar2 = new qva(0);
            qvaVar.put(classLoader, qvaVar2);
        }
        Class cls = (Class) qvaVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            qvaVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(zt6.o("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(zt6.o("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final au4 a(String str) {
        try {
            return (au4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(zt6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(zt6.o("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(zt6.o("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(zt6.o("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
