package defpackage;

import java.util.Arrays;
public abstract class zae {
    public static final Class a;
    public static final cee b;
    public static final cee c;
    public static final cee d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        b = b(false);
        c = b(true);
        d = new Object();
    }

    public static void a(cee ceeVar, pyd pydVar, pyd pydVar2) {
        ceeVar.getClass();
        wde wdeVar = pydVar.zzjp;
        wde wdeVar2 = pydVar2.zzjp;
        if (!wdeVar2.equals(wde.e)) {
            int i = wdeVar.a + wdeVar2.a;
            int[] copyOf = Arrays.copyOf(wdeVar.b, i);
            System.arraycopy(wdeVar2.b, 0, copyOf, wdeVar.a, wdeVar2.a);
            Object[] copyOf2 = Arrays.copyOf(wdeVar.c, i);
            System.arraycopy(wdeVar2.c, 0, copyOf2, wdeVar.a, wdeVar2.a);
            wdeVar = new wde(i, copyOf, copyOf2, true);
        }
        pydVar.zzjp = wdeVar;
    }

    public static cee b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (cee) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static boolean c(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
