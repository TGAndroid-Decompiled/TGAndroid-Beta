package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
public class ycf implements yud {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(ycf.class.getName());
    public static final h9f f;
    public static final Object h;
    public volatile Object a;
    public volatile gke b;
    public volatile y7f c;

    static {
        rue rueVar;
        try {
            th = null;
            rueVar = new rue(AtomicReferenceFieldUpdater.newUpdater(y7f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(y7f.class, y7f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ycf.class, y7f.class, "c"), AtomicReferenceFieldUpdater.newUpdater(ycf.class, gke.class, "b"), AtomicReferenceFieldUpdater.newUpdater(ycf.class, Object.class, "a"));
        } catch (Throwable th) {
            th = th;
            rueVar = new Object();
        }
        Throwable th2 = th;
        f = rueVar;
        if (th2 != null) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "<clinit>", "SafeAtomicHelper is broken!", th2);
        }
        h = new Object();
    }

    public static void d(ycf ycfVar) {
        y7f y7fVar;
        h9f h9fVar;
        gke gkeVar;
        gke gkeVar2;
        gke gkeVar3;
        do {
            y7fVar = ycfVar.c;
            h9fVar = f;
        } while (!h9fVar.e(ycfVar, y7fVar, y7f.c));
        while (true) {
            gkeVar = null;
            if (y7fVar == null) {
                break;
            }
            Thread thread = y7fVar.a;
            if (thread != null) {
                y7fVar.a = null;
                LockSupport.unpark(thread);
            }
            y7fVar = y7fVar.b;
        }
        do {
            gkeVar2 = ycfVar.b;
        } while (!h9fVar.c(ycfVar, gkeVar2, gke.d));
        while (true) {
            gkeVar3 = gkeVar;
            gkeVar = gkeVar2;
            if (gkeVar == null) {
                break;
            }
            gkeVar2 = gkeVar.c;
            gkeVar.c = gkeVar3;
        }
        while (gkeVar3 != null) {
            Runnable runnable = gkeVar3.a;
            gke gkeVar4 = gkeVar3.c;
            f(runnable, gkeVar3.b);
            gkeVar3 = gkeVar4;
        }
    }

    public static void f(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.logp(Level.SEVERE, "com.android.billingclient.util.concurrent.AbstractResolvableFuture", "executeListener", te4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e2);
        }
    }

    public static final Object h(Object obj) {
        if (!(obj instanceof h1e)) {
            if (!(obj instanceof aee)) {
                if (obj == h) {
                    return null;
                }
                return obj;
            }
            throw new ExecutionException(((aee) obj).a);
        }
        CancellationException cancellationException = ((h1e) obj).a;
        CancellationException cancellationException2 = new CancellationException("Task was cancelled.");
        cancellationException2.initCause(cancellationException);
        throw cancellationException2;
    }

    public String a() {
        if (this instanceof ScheduledFuture) {
            return um8.n(((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS), "remaining delay=[", " ms]");
        }
        return null;
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        executor.getClass();
        gke gkeVar = this.b;
        gke gkeVar2 = gke.d;
        if (gkeVar != gkeVar2) {
            gke gkeVar3 = new gke(runnable, executor);
            do {
                gkeVar3.c = gkeVar;
                if (f.c(this, gkeVar, gkeVar3)) {
                    return;
                }
                gkeVar = this.b;
            } while (gkeVar != gkeVar2);
            f(runnable, executor);
        }
        f(runnable, executor);
    }

    @Override
    public final boolean cancel(boolean z) {
        h1e h1eVar;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                h1eVar = new h1e(new CancellationException("Future.cancel() was called."));
            } else if (z) {
                h1eVar = h1e.b;
            } else {
                h1eVar = h1e.c;
            }
            if (f.d(this, obj, h1eVar)) {
                d(this);
                return true;
            }
            return false;
        }
        return false;
    }

    public final void e(StringBuilder sb) {
        Object obj;
        String valueOf;
        boolean z = false;
        while (true) {
            try {
                try {
                    obj = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e3) {
                sb.append("FAILURE, cause=[");
                sb.append(e3.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == this) {
            valueOf = "this future";
        } else {
            valueOf = String.valueOf(obj);
        }
        sb.append(valueOf);
        sb.append("]");
    }

    public final void g(y7f y7fVar) {
        y7fVar.a = null;
        while (true) {
            y7f y7fVar2 = this.c;
            if (y7fVar2 != y7f.c) {
                y7f y7fVar3 = null;
                while (y7fVar2 != null) {
                    y7f y7fVar4 = y7fVar2.b;
                    if (y7fVar2.a != null) {
                        y7fVar3 = y7fVar2;
                    } else if (y7fVar3 != null) {
                        y7fVar3.b = y7fVar4;
                        if (y7fVar3.a == null) {
                            break;
                        }
                    } else if (f.e(this, y7fVar2, y7fVar4)) {
                    }
                    y7fVar2 = y7fVar4;
                }
                return;
            }
            return;
        }
    }

    @Override
    public final Object get(long j, TimeUnit timeUnit) {
        long j2;
        long nanos = timeUnit.toNanos(j);
        if (!Thread.interrupted()) {
            Object obj = this.a;
            if (obj != null) {
                return h(obj);
            }
            if (nanos > 0) {
                j2 = System.nanoTime() + nanos;
            } else {
                j2 = 0;
            }
            if (nanos >= 1000) {
                y7f y7fVar = this.c;
                y7f y7fVar2 = y7f.c;
                if (y7fVar != y7fVar2) {
                    y7f y7fVar3 = new y7f();
                    do {
                        h9f h9fVar = f;
                        h9fVar.a(y7fVar3, y7fVar);
                        if (h9fVar.e(this, y7fVar, y7fVar3)) {
                            do {
                                LockSupport.parkNanos(this, nanos);
                                if (!Thread.interrupted()) {
                                    Object obj2 = this.a;
                                    if (obj2 != null) {
                                        return h(obj2);
                                    }
                                    nanos = j2 - System.nanoTime();
                                } else {
                                    g(y7fVar3);
                                    throw new InterruptedException();
                                }
                            } while (nanos >= 1000);
                            g(y7fVar3);
                        } else {
                            y7fVar = this.c;
                        }
                    } while (y7fVar != y7fVar2);
                    return h(this.a);
                }
                return h(this.a);
            }
            while (nanos > 0) {
                Object obj3 = this.a;
                if (obj3 != null) {
                    return h(obj3);
                }
                if (!Thread.interrupted()) {
                    nanos = j2 - System.nanoTime();
                } else {
                    throw new InterruptedException();
                }
            }
            String ycfVar = toString();
            String obj4 = timeUnit.toString();
            Locale locale = Locale.ROOT;
            String lowerCase = obj4.toLowerCase(locale);
            String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
            if (nanos + 1000 < 0) {
                String concat = str.concat(" (plus ");
                long j3 = -nanos;
                long convert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
                long nanos2 = j3 - timeUnit.toNanos(convert);
                int i = (convert > 0L ? 1 : (convert == 0L ? 0 : -1));
                boolean z = true;
                if (i != 0 && nanos2 <= 1000) {
                    z = false;
                }
                if (i > 0) {
                    String str2 = concat + convert + " " + lowerCase;
                    if (z) {
                        str2 = str2.concat(",");
                    }
                    concat = str2.concat(" ");
                }
                if (z) {
                    concat = um8.n(nanos2, concat, " nanoseconds ");
                }
                str = concat.concat("delay)");
            }
            if (isDone()) {
                throw new TimeoutException(str.concat(" but future completed as timeout expired"));
            }
            throw new TimeoutException(te4.y(str, " for ", ycfVar));
        }
        throw new InterruptedException();
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof h1e;
    }

    @Override
    public final boolean isDone() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        String concat;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.a instanceof h1e) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            e(sb);
        } else {
            try {
                concat = a();
            } catch (RuntimeException e2) {
                concat = "Exception thrown from implementation: ".concat(String.valueOf(e2.getClass()));
            }
            if (concat != null && !concat.isEmpty()) {
                um8.z("PENDING, info=[", concat, "]", sb);
            } else if (isDone()) {
                e(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override
    public final Object get() {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return h(obj2);
            }
            y7f y7fVar = this.c;
            y7f y7fVar2 = y7f.c;
            if (y7fVar != y7fVar2) {
                y7f y7fVar3 = new y7f();
                do {
                    h9f h9fVar = f;
                    h9fVar.a(y7fVar3, y7fVar);
                    if (h9fVar.e(this, y7fVar, y7fVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                g(y7fVar3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return h(obj);
                    }
                    y7fVar = this.c;
                } while (y7fVar != y7fVar2);
                return h(this.a);
            }
            return h(this.a);
        }
        throw new InterruptedException();
    }
}
