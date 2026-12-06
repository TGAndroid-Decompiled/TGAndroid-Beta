package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class xof implements lc6 {
    public static final boolean d;
    public static final Logger e;
    public static final rhf f;
    public static final Object h;
    public volatile Object a;
    public volatile rof b;
    public volatile vof c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        sof sofVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(xof.class.getName());
        try {
            th = null;
            th2 = null;
            sofVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                sofVar = new sof(AtomicReferenceFieldUpdater.newUpdater(vof.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(vof.class, vof.class, "b"), AtomicReferenceFieldUpdater.newUpdater(xof.class, vof.class, "c"), AtomicReferenceFieldUpdater.newUpdater(xof.class, rof.class, "b"), AtomicReferenceFieldUpdater.newUpdater(xof.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                sofVar = new Object();
            }
        }
        f = sofVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(xof xofVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = xofVar.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static void g(xof xofVar) {
        for (vof b = f.b(xofVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        xofVar.d();
        rof a = f.a(xofVar);
        rof rofVar = null;
        while (a != null) {
            rof rofVar2 = a.c;
            a.c = rofVar;
            rofVar = a;
            a = rofVar2;
        }
        while (rofVar != null) {
            Runnable runnable = rofVar.a;
            rof rofVar3 = rofVar.c;
            runnable.getClass();
            Executor executor = rofVar.b;
            executor.getClass();
            h(runnable, executor);
            rofVar = rofVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", xg4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof pof)) {
            if (!(obj instanceof qof)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((qof) obj).a);
        }
        RuntimeException runtimeException = ((pof) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return er8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        rof rofVar;
        rof rofVar2 = rof.d;
        if (!isDone() && (rofVar = this.b) != rofVar2) {
            rof rofVar3 = new rof(runnable, executor);
            do {
                rofVar3.c = rofVar;
                if (f.e(this, rofVar, rofVar3)) {
                    return;
                }
                rofVar = this.b;
            } while (rofVar != rofVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        pof pofVar;
        pof pofVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                pofVar2 = new pof(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    pofVar = pof.c;
                } else {
                    pofVar = pof.d;
                }
                pofVar2 = pofVar;
                pofVar2.getClass();
            }
            if (f.f(this, obj, pofVar2)) {
                g(this);
                return true;
            }
            return false;
        }
        return false;
    }

    public final void f(StringBuilder sb) {
        try {
            Object e2 = e(this);
            sb.append("SUCCESS, result=[");
            if (e2 == null) {
                sb.append("null");
            } else if (e2 == this) {
                sb.append("this future");
            } else {
                sb.append(e2.getClass().getName());
                sb.append("@");
                sb.append(Integer.toHexString(System.identityHashCode(e2)));
            }
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e4) {
            sb.append("FAILURE, cause=[");
            sb.append(e4.getCause());
            sb.append("]");
        }
    }

    @Override
    public final java.lang.Object get(long r18, java.util.concurrent.TimeUnit r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xof.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(vof vofVar) {
        vofVar.a = null;
        while (true) {
            vof vofVar2 = this.c;
            if (vofVar2 != vof.c) {
                vof vofVar3 = null;
                while (vofVar2 != null) {
                    vof vofVar4 = vofVar2.b;
                    if (vofVar2.a != null) {
                        vofVar3 = vofVar2;
                    } else if (vofVar3 != null) {
                        vofVar3.b = vofVar4;
                        if (vofVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, vofVar2, vofVar4)) {
                    }
                    vofVar2 = vofVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof pof;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xof.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        vof vofVar = vof.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            vof vofVar2 = this.c;
            if (vofVar2 != vofVar) {
                vof vofVar3 = new vof();
                do {
                    rhf rhfVar = f;
                    rhfVar.c(vofVar3, vofVar2);
                    if (rhfVar.g(this, vofVar2, vofVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(vofVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    vofVar2 = this.c;
                } while (vofVar2 != vofVar);
                Object obj3 = this.a;
                obj3.getClass();
                return j(obj3);
            }
            Object obj32 = this.a;
            obj32.getClass();
            return j(obj32);
        }
        throw new InterruptedException();
    }
}
