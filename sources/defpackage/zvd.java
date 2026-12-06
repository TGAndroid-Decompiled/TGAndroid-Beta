package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
public abstract class zvd extends mmd {
    private static Map<Object, zvd> zzjr = new ConcurrentHashMap();
    protected gbe zzjp;
    private int zzjq;

    public zvd() {
        this.zzex = 0;
        this.zzjp = gbe.e;
        this.zzjq = -1;
    }

    public static Object b(Method method, zvd zvdVar, Object... objArr) {
        Throwable e;
        String str;
        try {
            return method.invoke(zvdVar, objArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            str = "Couldn't use Java reflection to implement protocol message reflection.";
            lec.g(str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3.getCause();
            if (!(e instanceof RuntimeException)) {
                if (!(e instanceof Error)) {
                    str = "Unexpected exception thrown by generated accessor method.";
                    lec.g(str, e);
                    return null;
                }
                throw ((Error) e);
            }
            throw ((RuntimeException) e);
        }
    }

    public static void c(Class cls, zvd zvdVar) {
        zzjr.put(cls, zvdVar);
    }

    public static zvd d(Class cls) {
        String str;
        zvd zvdVar = zzjr.get(cls);
        if (zvdVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zvdVar = zzjr.get(cls);
            } catch (ClassNotFoundException e) {
                du3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (zvdVar == null) {
            String name = cls.getName();
            if (name.length() != 0) {
                str = "Unable to get default instance for: ".concat(name);
            } else {
                str = new String("Unable to get default instance for: ");
            }
            throw new IllegalStateException(str);
        }
        return zvdVar;
    }

    public abstract Object a(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!((zvd) a(6)).getClass().isInstance(obj)) {
            return false;
        }
        w6e w6eVar = w6e.c;
        w6eVar.getClass();
        return w6eVar.a(getClass()).f(this, (zvd) obj);
    }

    public final int hashCode() {
        int i = this.zzex;
        if (i != 0) {
            return i;
        }
        w6e w6eVar = w6e.c;
        w6eVar.getClass();
        int e = w6eVar.a(getClass()).e(this);
        this.zzex = e;
        return e;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        urd.b(this, sb, 0);
        return sb.toString();
    }
}
