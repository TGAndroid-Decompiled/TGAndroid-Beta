package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class wlf extends pef {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 6));
            }
            try {
                c = unsafe.objectFieldOffset(zlf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(zlf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(zlf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(xlf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(xlf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                nmb.h(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            hic.g("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final tlf a(zlf zlfVar) {
        tlf tlfVar;
        tlf tlfVar2 = tlf.d;
        do {
            tlfVar = zlfVar.b;
            if (tlfVar2 == tlfVar) {
                break;
            }
        } while (!e(zlfVar, tlfVar, tlfVar2));
        return tlfVar;
    }

    @Override
    public final xlf b(zlf zlfVar) {
        xlf xlfVar;
        xlf xlfVar2 = xlf.c;
        do {
            xlfVar = zlfVar.c;
            if (xlfVar2 == xlfVar) {
                break;
            }
        } while (!g(zlfVar, xlfVar, xlfVar2));
        return xlfVar;
    }

    @Override
    public final void c(xlf xlfVar, xlf xlfVar2) {
        a.putObject(xlfVar, f, xlfVar2);
    }

    @Override
    public final void d(xlf xlfVar, Thread thread) {
        a.putObject(xlfVar, e, thread);
    }

    @Override
    public final boolean e(zlf zlfVar, tlf tlfVar, tlf tlfVar2) {
        return tef.a(a, zlfVar, b, tlfVar, tlfVar2);
    }

    @Override
    public final boolean f(zlf zlfVar, Object obj, Object obj2) {
        return tef.a(a, zlfVar, d, obj, obj2);
    }

    @Override
    public final boolean g(zlf zlfVar, xlf xlfVar, xlf xlfVar2) {
        return tef.a(a, zlfVar, c, xlfVar, xlfVar2);
    }
}
