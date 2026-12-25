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
public abstract class y2g implements bl6 {
    public static final boolean d;
    public static final Logger e;
    public static final pxf f;
    public static final Object h;
    public volatile Object a;
    public volatile s2g b;
    public volatile w2g c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        t2g t2gVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(y2g.class.getName());
        try {
            th = null;
            th2 = null;
            t2gVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                t2gVar = new t2g(AtomicReferenceFieldUpdater.newUpdater(w2g.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(w2g.class, w2g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(y2g.class, w2g.class, "c"), AtomicReferenceFieldUpdater.newUpdater(y2g.class, s2g.class, "b"), AtomicReferenceFieldUpdater.newUpdater(y2g.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                t2gVar = new Object();
            }
        }
        f = t2gVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(y2g y2gVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = y2gVar.get();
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

    public static void g(y2g y2gVar) {
        for (w2g b = f.b(y2gVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        y2gVar.d();
        s2g a = f.a(y2gVar);
        s2g s2gVar = null;
        while (a != null) {
            s2g s2gVar2 = a.c;
            a.c = s2gVar;
            s2gVar = a;
            a = s2gVar2;
        }
        while (s2gVar != null) {
            Runnable runnable = s2gVar.a;
            s2g s2gVar3 = s2gVar.c;
            runnable.getClass();
            Executor executor = s2gVar.b;
            executor.getClass();
            h(runnable, executor);
            s2gVar = s2gVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", jz6.o("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof q2g)) {
            if (!(obj instanceof r2g)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((r2g) obj).a);
        }
        RuntimeException runtimeException = ((q2g) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return k09.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        s2g s2gVar;
        s2g s2gVar2 = s2g.d;
        if (executor != null) {
            if (!isDone() && (s2gVar = this.b) != s2gVar2) {
                s2g s2gVar3 = new s2g(runnable, executor);
                do {
                    s2gVar3.c = s2gVar;
                    if (f.e(this, s2gVar, s2gVar3)) {
                        return;
                    }
                    s2gVar = this.b;
                } while (s2gVar != s2gVar2);
                h(runnable, executor);
                return;
            }
            h(runnable, executor);
            return;
        }
        pod.j("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        q2g q2gVar;
        q2g q2gVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                q2gVar2 = new q2g(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    q2gVar = q2g.c;
                } else {
                    q2gVar = q2g.d;
                }
                q2gVar2 = q2gVar;
                q2gVar2.getClass();
            }
            if (f.f(this, obj, q2gVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y2g.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(w2g w2gVar) {
        w2gVar.a = null;
        while (true) {
            w2g w2gVar2 = this.c;
            if (w2gVar2 != w2g.c) {
                w2g w2gVar3 = null;
                while (w2gVar2 != null) {
                    w2g w2gVar4 = w2gVar2.b;
                    if (w2gVar2.a != null) {
                        w2gVar3 = w2gVar2;
                    } else if (w2gVar3 != null) {
                        w2gVar3.b = w2gVar4;
                        if (w2gVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, w2gVar2, w2gVar4)) {
                    }
                    w2gVar2 = w2gVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof q2g;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y2g.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        w2g w2gVar = w2g.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            w2g w2gVar2 = this.c;
            if (w2gVar2 != w2gVar) {
                w2g w2gVar3 = new w2g();
                do {
                    pxf pxfVar = f;
                    pxfVar.c(w2gVar3, w2gVar2);
                    if (pxfVar.g(this, w2gVar2, w2gVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(w2gVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    w2gVar2 = this.c;
                } while (w2gVar2 != w2gVar);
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
