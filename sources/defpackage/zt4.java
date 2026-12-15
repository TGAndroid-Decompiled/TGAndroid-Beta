package defpackage;

import java.lang.reflect.InvocationTargetException;
public final class zt4 {
    public static final iva b = new iva(0);
    public final fu4 a;

    public zt4(fu4 fu4Var) {
        this.a = fu4Var;
    }

    public static Class b(ClassLoader classLoader, String str) {
        iva ivaVar = b;
        iva ivaVar2 = (iva) ivaVar.get(classLoader);
        if (ivaVar2 == null) {
            ivaVar2 = new iva(0);
            ivaVar.put(classLoader, ivaVar2);
        }
        Class cls = (Class) ivaVar2.get(str);
        if (cls == null) {
            Class<?> cls2 = Class.forName(str, false, classLoader);
            ivaVar2.put(str, cls2);
            return cls2;
        }
        return cls;
    }

    public static Class c(ClassLoader classLoader, String str) {
        try {
            return b(classLoader, str);
        } catch (ClassCastException e) {
            throw new RuntimeException(go4.x("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e);
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(go4.x("Unable to instantiate fragment ", str, ": make sure class name exists"), e2);
        }
    }

    public final bt4 a(String str) {
        try {
            return (bt4) c(this.a.w.b.getClassLoader(), str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(go4.x("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(go4.x("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException(go4.x("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e3);
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(go4.x("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e4);
        }
    }
}
