package defpackage;

import java.util.Arrays;
public abstract class wne {
    public static final Class a;
    public static final zqe b;
    public static final zqe c;
    public static final zqe d;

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

    public static void a(zqe zqeVar, mbe mbeVar, mbe mbeVar2) {
        zqeVar.getClass();
        tqe tqeVar = mbeVar.zzjp;
        tqe tqeVar2 = mbeVar2.zzjp;
        if (!tqeVar2.equals(tqe.e)) {
            int i = tqeVar.a + tqeVar2.a;
            int[] copyOf = Arrays.copyOf(tqeVar.b, i);
            System.arraycopy(tqeVar2.b, 0, copyOf, tqeVar.a, tqeVar2.a);
            Object[] copyOf2 = Arrays.copyOf(tqeVar.c, i);
            System.arraycopy(tqeVar2.c, 0, copyOf2, tqeVar.a, tqeVar2.a);
            tqeVar = new tqe(i, copyOf, copyOf2, true);
        }
        mbeVar.zzjp = tqeVar;
    }

    public static zqe b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (zqe) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
