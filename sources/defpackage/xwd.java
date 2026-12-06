package defpackage;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;
public final class xwd extends jef {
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
                c = unsafe.objectFieldOffset(exd.class.getDeclaredField("c"));
                b = unsafe.objectFieldOffset(exd.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(exd.class.getDeclaredField("a"));
                e = unsafe.objectFieldOffset(ywd.class.getDeclaredField("a"));
                f = unsafe.objectFieldOffset(ywd.class.getDeclaredField("b"));
                a = unsafe;
            } catch (NoSuchFieldException e2) {
                fpb.d(e2);
            }
        } catch (PrivilegedActionException e3) {
            lec.g("Could not initialize intrinsics", e3.getCause());
        }
    }

    @Override
    public final qwd a(w1e w1eVar) {
        qwd qwdVar;
        qwd qwdVar2 = qwd.d;
        do {
            qwdVar = w1eVar.b;
            if (qwdVar2 == qwdVar) {
                break;
            }
        } while (!e(w1eVar, qwdVar, qwdVar2));
        return qwdVar;
    }

    @Override
    public final ywd b(w1e w1eVar) {
        ywd ywdVar;
        ywd ywdVar2 = ywd.c;
        do {
            ywdVar = w1eVar.c;
            if (ywdVar2 == ywdVar) {
                break;
            }
        } while (!g(w1eVar, ywdVar, ywdVar2));
        return ywdVar;
    }

    @Override
    public final void c(ywd ywdVar, ywd ywdVar2) {
        a.putObject(ywdVar, f, ywdVar2);
    }

    @Override
    public final void d(ywd ywdVar, Thread thread) {
        a.putObject(ywdVar, e, thread);
    }

    @Override
    public final boolean e(w1e w1eVar, qwd qwdVar, qwd qwdVar2) {
        return lef.a(a, w1eVar, b, qwdVar, qwdVar2);
    }

    @Override
    public final boolean f(exd exdVar, Object obj, Object obj2) {
        return lef.a(a, exdVar, d, obj, obj2);
    }

    @Override
    public final boolean g(exd exdVar, ywd ywdVar, ywd ywdVar2) {
        return lef.a(a, exdVar, c, ywdVar, ywdVar2);
    }
}
