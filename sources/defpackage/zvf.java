package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class zvf implements wyf {
    public static final Object d = new Object();
    public static final gf6 e = new gf6(p0g.class, (byte) 3);
    public static final boolean f;
    public static final qdh h;
    public volatile Object a;
    public volatile lvf b;
    public volatile tvf c;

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
            gf6 gf6Var = e;
            Logger c = gf6Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            gf6Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(tvf tvfVar) {
        tvfVar.a = null;
        while (true) {
            tvf tvfVar2 = this.c;
            if (tvfVar2 != tvf.c) {
                tvf tvfVar3 = null;
                while (tvfVar2 != null) {
                    tvf tvfVar4 = tvfVar2.b;
                    if (tvfVar2.a != null) {
                        tvfVar3 = tvfVar2;
                    } else if (tvfVar3 != null) {
                        tvfVar3.b = tvfVar4;
                        if (tvfVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, tvfVar2, tvfVar4)) {
                    }
                    tvfVar2 = tvfVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
