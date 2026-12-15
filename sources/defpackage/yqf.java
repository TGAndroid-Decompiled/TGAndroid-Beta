package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class yqf extends zjf {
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
                c = unsafe.objectFieldOffset(brf.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(brf.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(brf.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(zqf.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(zqf.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                irb.c(e2);
            } catch (RuntimeException e3) {
                throw e3;
            }
        } catch (PrivilegedActionException e4) {
            gfc.h("Could not initialize intrinsics", e4.getCause());
        }
    }

    @Override
    public final vqf a(brf brfVar) {
        vqf vqfVar;
        vqf vqfVar2 = vqf.d;
        do {
            vqfVar = brfVar.b;
            if (vqfVar2 == vqfVar) {
                break;
            }
        } while (!e(brfVar, vqfVar, vqfVar2));
        return vqfVar;
    }

    @Override
    public final zqf b(brf brfVar) {
        zqf zqfVar;
        zqf zqfVar2 = zqf.c;
        do {
            zqfVar = brfVar.c;
            if (zqfVar2 == zqfVar) {
                break;
            }
        } while (!g(brfVar, zqfVar, zqfVar2));
        return zqfVar;
    }

    @Override
    public final void c(zqf zqfVar, zqf zqfVar2) {
        a.putObject(zqfVar, f, zqfVar2);
    }

    @Override
    public final void d(zqf zqfVar, Thread thread) {
        a.putObject(zqfVar, e, thread);
    }

    @Override
    public final boolean e(brf brfVar, vqf vqfVar, vqf vqfVar2) {
        return alf.a(a, brfVar, b, vqfVar, vqfVar2);
    }

    @Override
    public final boolean f(brf brfVar, Object obj, Object obj2) {
        return alf.a(a, brfVar, d, obj, obj2);
    }

    @Override
    public final boolean g(brf brfVar, zqf zqfVar, zqf zqfVar2) {
        return alf.a(a, brfVar, c, zqfVar, zqfVar2);
    }
}
