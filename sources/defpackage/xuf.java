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
public abstract class xuf implements cf6 {
    public static final boolean d;
    public static final Logger e;
    public static final qnf f;
    public static final Object h;
    public volatile Object a;
    public volatile ruf b;
    public volatile vuf c;

    static {
        boolean z;
        Throwable th;
        Throwable th2;
        suf sufVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(xuf.class.getName());
        try {
            th = null;
            th2 = null;
            sufVar = new Object();
        } catch (Error | RuntimeException e2) {
            try {
                th2 = e2;
                sufVar = new suf(AtomicReferenceFieldUpdater.newUpdater(vuf.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(vuf.class, vuf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(xuf.class, vuf.class, "c"), AtomicReferenceFieldUpdater.newUpdater(xuf.class, ruf.class, "b"), AtomicReferenceFieldUpdater.newUpdater(xuf.class, Object.class, "a"));
                th = null;
            } catch (Error | RuntimeException e3) {
                th = e3;
                th2 = e2;
                sufVar = new Object();
            }
        }
        f = sufVar;
        if (th != null) {
            Logger logger = e;
            Level level = Level.SEVERE;
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "UnsafeAtomicHelper is broken!", th2);
            logger.logp(level, "com.google.common.util.concurrent.AbstractFuture", "<clinit>", "SafeAtomicHelper is broken!", th);
        }
        h = new Object();
    }

    public static Object e(xuf xufVar) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = xufVar.get();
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

    public static void g(xuf xufVar) {
        for (vuf b = f.b(xufVar); b != null; b = b.b) {
            Thread thread = b.a;
            if (thread != null) {
                b.a = null;
                LockSupport.unpark(thread);
            }
        }
        xufVar.d();
        ruf a = f.a(xufVar);
        ruf rufVar = null;
        while (a != null) {
            ruf rufVar2 = a.c;
            a.c = rufVar;
            rufVar = a;
            a = rufVar2;
        }
        while (rufVar != null) {
            Runnable runnable = rufVar.a;
            ruf rufVar3 = rufVar.c;
            runnable.getClass();
            Executor executor = rufVar.b;
            executor.getClass();
            h(runnable, executor);
            rufVar = rufVar3;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ho4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object j(Object obj) {
        if (!(obj instanceof puf)) {
            if (!(obj instanceof quf)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((quf) obj).a);
        }
        RuntimeException runtimeException = ((puf) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return vu8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void b(Runnable runnable, Executor executor) {
        ruf rufVar;
        ruf rufVar2 = ruf.d;
        if (!isDone() && (rufVar = this.b) != rufVar2) {
            ruf rufVar3 = new ruf(runnable, executor);
            do {
                rufVar3.c = rufVar;
                if (f.e(this, rufVar, rufVar3)) {
                    return;
                }
                rufVar = this.b;
            } while (rufVar != rufVar2);
            h(runnable, executor);
        }
        h(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        puf pufVar;
        puf pufVar2;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                pufVar2 = new puf(z, new CancellationException("Future.cancel() was called."));
            } else {
                if (z) {
                    pufVar = puf.c;
                } else {
                    pufVar = puf.d;
                }
                pufVar2 = pufVar;
                pufVar2.getClass();
            }
            if (f.f(this, obj, pufVar2)) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xuf.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(vuf vufVar) {
        vufVar.a = null;
        while (true) {
            vuf vufVar2 = this.c;
            if (vufVar2 != vuf.c) {
                vuf vufVar3 = null;
                while (vufVar2 != null) {
                    vuf vufVar4 = vufVar2.b;
                    if (vufVar2.a != null) {
                        vufVar3 = vufVar2;
                    } else if (vufVar3 != null) {
                        vufVar3.b = vufVar4;
                        if (vufVar3.a == null) {
                            break;
                        }
                    } else if (f.g(this, vufVar2, vufVar4)) {
                    }
                    vufVar2 = vufVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof puf;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xuf.toString():java.lang.String");
    }

    public void d() {
    }

    @Override
    public final Object get() {
        Object obj;
        vuf vufVar = vuf.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return j(obj2);
            }
            vuf vufVar2 = this.c;
            if (vufVar2 != vufVar) {
                vuf vufVar3 = new vuf();
                do {
                    qnf qnfVar = f;
                    qnfVar.c(vufVar3, vufVar2);
                    if (qnfVar.g(this, vufVar2, vufVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                i(vufVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return j(obj);
                    }
                    vufVar2 = this.c;
                } while (vufVar2 != vufVar);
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
