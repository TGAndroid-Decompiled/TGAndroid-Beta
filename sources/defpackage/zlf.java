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
public abstract class zlf implements bb6 {
    public static final boolean d;
    public static final Logger e;
    public static final pef f;
    public static final Object h;
    public volatile Object a;
    public volatile tlf b;
    public volatile xlf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        ulf ulfVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(zlf.class.getName());
        try {
            th = null;
            th2 = null;
            ulfVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                ulfVar = new ulf(AtomicReferenceFieldUpdater.newUpdater(xlf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(xlf.class, xlf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(zlf.class, xlf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(zlf.class, tlf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(zlf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                ulfVar = new Object();
            }
        }
        f = ulfVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(zlf zlfVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = zlfVar.get();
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

    public static void g(zlf zlfVar) {
        for (xlf b = f.b(zlfVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        zlfVar.d();
        tlf a = f.a(zlfVar);
        tlf tlfVar = null;
        while (a != null) {
            tlf tlfVar2 = a.c;
            a.c = tlfVar;
            tlfVar = a;
            a = tlfVar2;
        }
        while (tlfVar != null) {
            Runnable runnable = tlfVar.a;
            tlf tlfVar3 = tlfVar.c;
            runnable.getClass();
            Executor executor = tlfVar.b;
            executor.getClass();
            h(runnable, executor);
            tlfVar = tlfVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", nf4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof rlf)) {
            if (!(obj instanceof slf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((slf) obj).a);
        }
        RuntimeException runtimeException = ((rlf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return vo8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        tlf tlfVar;
        tlf tlfVar2 = tlf.d;
        if (!isDone() && (tlfVar = this.b) != tlfVar2) {
            tlf tlfVar3 = new tlf(runnable, executor);
            do {
                tlfVar3.c = tlfVar;
                if (f.e(this, tlfVar, tlfVar3)) {
                    return;
                }
                tlfVar = this.b;
            } while (tlfVar != tlfVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        rlf rlfVar;
        rlf rlfVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                rlfVar2 = new rlf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    rlfVar = rlf.c;
                } else {
                    rlfVar = rlf.d;
                }
                rlfVar2 = rlfVar;
                rlfVar2.getClass();
            }
            if (f.f(this, obj, rlfVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zlf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(xlf xlfVar) {
        xlfVar.a = null;
        while (true) {
            xlf xlfVar2 = this.c;
            if (xlfVar2 != xlf.c) {
                xlf xlfVar3 = null;
                while (xlfVar2 != null) {
                    xlf xlfVar4 = xlfVar2.b;
                    if (xlfVar2.a != null) {
                        xlfVar3 = xlfVar2;
                    } else if (xlfVar3 != null) {
                        xlfVar3.b = xlfVar4;
                        if (xlfVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, xlfVar2, xlfVar4)) {
                    }
                    xlfVar2 = xlfVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof rlf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zlf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        xlf xlfVar = xlf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            xlf xlfVar2 = this.c;
            if (xlfVar2 != xlfVar) {
                xlf xlfVar3 = new xlf();
                do {
                    pef pefVar = f;
                    pefVar.c(xlfVar3, xlfVar2);
                    if (pefVar.g(this, xlfVar2, xlfVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(xlfVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    xlfVar2 = this.c;
                } while (xlfVar2 != xlfVar);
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
