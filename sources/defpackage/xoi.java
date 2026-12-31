package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class xoi extends cmi {
    public static final Unsafe a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final long f;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new ahf((byte) 5));
            }
            try {
                c = unsafe.objectFieldOffset(api.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(api.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(api.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(yoi.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(yoi.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                une.c(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            v8f.h("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final uoi a(api apiVar) {
        uoi uoiVar;
        uoi uoiVar2 = uoi.d;
        do {
            uoiVar = apiVar.b;
            if (uoiVar2 == uoiVar) {
                break;
            }
        } while (!e(apiVar, uoiVar, uoiVar2));
        return uoiVar;
    }

    @Override
    public final yoi b(api apiVar) {
        yoi yoiVar;
        yoi yoiVar2 = yoi.c;
        do {
            yoiVar = apiVar.c;
            if (yoiVar2 == yoiVar) {
                break;
            }
        } while (!g(apiVar, yoiVar, yoiVar2));
        return yoiVar;
    }

    @Override
    public final void c(yoi yoiVar, yoi yoiVar2) {
        a.putObject(yoiVar, f, yoiVar2);
    }

    @Override
    public final void d(yoi yoiVar, Thread thread) {
        a.putObject(yoiVar, e, thread);
    }

    @Override
    public final boolean e(api apiVar, uoi uoiVar, uoi uoiVar2) {
        return fmi.a(a, apiVar, b, uoiVar, uoiVar2);
    }

    @Override
    public final boolean f(api apiVar, Object obj, Object obj2) {
        return fmi.a(a, apiVar, d, obj, obj2);
    }

    @Override
    public final boolean g(api apiVar, yoi yoiVar, yoi yoiVar2) {
        return fmi.a(a, apiVar, c, yoiVar, yoiVar2);
    }
}
