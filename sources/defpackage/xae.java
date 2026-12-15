package defpackage;

import java.util.Arrays;
public abstract class xae {
    public static final Class a;
    public static final aee b;
    public static final aee c;
    public static final aee d;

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

    public static void a(aee aeeVar, nyd nydVar, nyd nydVar2) {
        aeeVar.getClass();
        ude udeVar = nydVar.zzjp;
        ude udeVar2 = nydVar2.zzjp;
        if (!udeVar2.equals(ude.e)) {
            int i = udeVar.a + udeVar2.a;
            int[] copyOf = Arrays.copyOf(udeVar.b, i);
            System.arraycopy(udeVar2.b, 0, copyOf, udeVar.a, udeVar2.a);
            Object[] copyOf2 = Arrays.copyOf(udeVar.c, i);
            System.arraycopy(udeVar2.c, 0, copyOf2, udeVar.a, udeVar2.a);
            udeVar = new ude(i, copyOf, copyOf2, true);
        }
        nydVar.zzjp = udeVar;
    }

    public static aee b(boolean z) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (aee) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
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
