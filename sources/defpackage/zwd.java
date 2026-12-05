package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class zwd implements xzd {
    public static final Object d = new Object();
    public static final q66 e = new q66(r1e.class, (byte) 3);
    public static final boolean f;
    public static final def h;
    public volatile Object a;
    public volatile lwd b;
    public volatile twd c;

    static {
        boolean z;
        Object obj;
        Throwable th;
        Throwable th2;
        ?? r0;
        Object obj2;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        f = z;
        String property = System.getProperty("java.runtime.name", "");
        Throwable th3 = null;
        if (property != null && !property.contains("Android")) {
            try {
                obj2 = new Object();
            } catch (NoClassDefFoundError unused2) {
                obj2 = new Object();
            }
        } else {
            try {
                obj2 = new Object();
            } catch (Error | Exception e2) {
                try {
                    obj = new Object();
                } catch (Error | Exception e3) {
                    th3 = e3;
                    obj = new Object();
                }
                th = th3;
                th2 = e2;
                r0 = obj;
            }
        }
        th = null;
        th2 = null;
        r0 = obj2;
        h = r0;
        if (th != null) {
            q66 q66Var = e;
            Logger c = q66Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            q66Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(twd twdVar) {
        twdVar.a = null;
        while (true) {
            twd twdVar2 = this.c;
            if (twdVar2 != twd.c) {
                twd twdVar3 = null;
                while (twdVar2 != null) {
                    twd twdVar4 = twdVar2.b;
                    if (twdVar2.a != null) {
                        twdVar3 = twdVar2;
                    } else if (twdVar3 != null) {
                        twdVar3.b = twdVar4;
                        if (twdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, twdVar2, twdVar4)) {
                    }
                    twdVar2 = twdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
