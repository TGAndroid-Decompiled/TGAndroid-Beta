package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class wzd implements u2e {
    public static final Object d = new Object();
    public static final b96 e = new b96(o4e.class, (byte) 3);
    public static final boolean f;
    public static final chf h;
    public volatile Object a;
    public volatile izd b;
    public volatile qzd c;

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
            b96 b96Var = e;
            Logger c = b96Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            b96Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(qzd qzdVar) {
        qzdVar.a = null;
        while (true) {
            qzd qzdVar2 = this.c;
            if (qzdVar2 != qzd.c) {
                qzd qzdVar3 = null;
                while (qzdVar2 != null) {
                    qzd qzdVar4 = qzdVar2.b;
                    if (qzdVar2.a != null) {
                        qzdVar3 = qzdVar2;
                    } else if (qzdVar3 != null) {
                        qzdVar3.b = qzdVar4;
                        if (qzdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, qzdVar2, qzdVar4)) {
                    }
                    qzdVar2 = qzdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
