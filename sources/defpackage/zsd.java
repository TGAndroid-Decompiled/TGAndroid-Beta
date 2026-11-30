package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class zsd extends gaf {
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
                unsafe = (Unsafe) AccessController.doPrivileged(new r2((byte) 2));
            }
            try {
                c = unsafe.objectFieldOffset(gtd.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(gtd.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(gtd.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(atd.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(atd.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                llb.h(e2);
            }
        } catch (PrivilegedActionException e3) {
            fhc.g("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final ssd a(zxd zxdVar) {
        ssd ssdVar;
        ssd ssdVar2 = ssd.d;
        do {
            ssdVar = zxdVar.b;
            if (ssdVar2 == ssdVar) {
                break;
            }
        } while (!e(zxdVar, ssdVar, ssdVar2));
        return ssdVar;
    }

    @Override
    public final atd b(zxd zxdVar) {
        atd atdVar;
        atd atdVar2 = atd.c;
        do {
            atdVar = zxdVar.c;
            if (atdVar2 == atdVar) {
                break;
            }
        } while (!g(zxdVar, atdVar, atdVar2));
        return atdVar;
    }

    @Override
    public final void c(atd atdVar, atd atdVar2) {
        a.putObject(atdVar, f, atdVar2);
    }

    @Override
    public final void d(atd atdVar, Thread thread) {
        a.putObject(atdVar, e, thread);
    }

    @Override
    public final boolean e(zxd zxdVar, ssd ssdVar, ssd ssdVar2) {
        return kaf.a(a, zxdVar, b, ssdVar, ssdVar2);
    }

    @Override
    public final boolean f(gtd gtdVar, Object obj, Object obj2) {
        return kaf.a(a, gtdVar, d, obj, obj2);
    }

    @Override
    public final boolean g(gtd gtdVar, atd atdVar, atd atdVar2) {
        return kaf.a(a, gtdVar, c, atdVar, atdVar2);
    }
}
