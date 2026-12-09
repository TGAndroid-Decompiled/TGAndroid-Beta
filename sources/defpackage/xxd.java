package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class xxd implements u0e {
    public static final Object d = new Object();
    public static final c86 e = new c86(p2e.class, (byte) 3);
    public static final boolean f;
    public static final dff h;
    public volatile Object a;
    public volatile jxd b;
    public volatile rxd c;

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
            c86 c86Var = e;
            Logger c = c86Var.c();
            Level level = Level.SEVERE;
            c.logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            c86Var.c().logp(level, "com.google.common.util.concurrent.AbstractFutureState", "<clinit>", "AtomicReferenceFieldUpdaterAtomicHelper is broken!", th);
        }
    }

    public final void a(rxd rxdVar) {
        rxdVar.a = null;
        while (true) {
            rxd rxdVar2 = this.c;
            if (rxdVar2 != rxd.c) {
                rxd rxdVar3 = null;
                while (rxdVar2 != null) {
                    rxd rxdVar4 = rxdVar2.b;
                    if (rxdVar2.a != null) {
                        rxdVar3 = rxdVar2;
                    } else if (rxdVar3 != null) {
                        rxdVar3.b = rxdVar4;
                        if (rxdVar3.a == null) {
                            break;
                        }
                    } else if (h.g(this, rxdVar2, rxdVar4)) {
                    }
                    rxdVar2 = rxdVar4;
                }
                return;
            }
            return;
        }
    }

    public abstract Throwable d();
}
