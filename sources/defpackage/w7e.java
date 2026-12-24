package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class w7e extends g3e implements d6e {
    public d6e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof o2e)) {
            if (obj instanceof r2e) {
                Throwable th = ((r2e) obj).a;
                if (th == null) {
                    g3e.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(r2e.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == g3e.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((o2e) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof p2e)) {
            return true;
        }
        return false;
    }

    public static Object h(d6e d6eVar) {
        Object obj;
        Throwable d;
        if (d6eVar instanceof w7e) {
            Object obj2 = ((w7e) d6eVar).a;
            if (obj2 instanceof o2e) {
                o2e o2eVar = (o2e) obj2;
                if (o2eVar.a) {
                    RuntimeException runtimeException = o2eVar.b;
                    obj2 = runtimeException != null ? new o2e(false, runtimeException) : o2e.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((d6eVar instanceof g3e) && (d = ((g3e) d6eVar).d()) != null) {
            return new r2e(d);
        } else {
            boolean isCancelled = d6eVar.isCancelled();
            boolean z = true;
            if ((!g3e.f) & isCancelled) {
                o2e o2eVar2 = o2e.d;
                Objects.requireNonNull(o2eVar2);
                return o2eVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = d6eVar.get();
                        break;
                    } catch (InterruptedException unused) {
                        z2 = z;
                    } catch (Throwable th) {
                        if (z2) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                } catch (Error e) {
                    e = e;
                    return new r2e(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new r2e(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(d6eVar)), e2));
                    }
                    return new o2e(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new o2e(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(d6eVar)), e3));
                    }
                    return new r2e(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new r2e(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new o2e(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(d6eVar))));
            }
            if (obj == null) {
                return g3e.d;
            }
            return obj;
        }
    }

    public static void j(w7e w7eVar) {
        boolean z;
        s2e s2eVar;
        s2e s2eVar2 = null;
        while (true) {
            w7eVar.getClass();
            for (a3e b = g3e.h.b(w7eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            d6e d6eVar = w7eVar.n;
            boolean z2 = w7eVar.a instanceof o2e;
            boolean z3 = true;
            if (d6eVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = w7eVar.a;
                d6eVar.cancel(((obj instanceof o2e) && ((o2e) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = w7eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            w7eVar.n = null;
            w7eVar.r = null;
            s2e s2eVar3 = s2eVar2;
            s2e a = g3e.h.a(w7eVar);
            s2e s2eVar4 = s2eVar3;
            while (a != null) {
                s2e s2eVar5 = a.c;
                a.c = s2eVar4;
                s2eVar4 = a;
                a = s2eVar5;
            }
            while (s2eVar4 != null) {
                Runnable runnable = s2eVar4.a;
                s2eVar = s2eVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof p2e) {
                    p2e p2eVar = (p2e) runnable;
                    w7eVar = p2eVar.a;
                    if (w7eVar.a == p2eVar) {
                        if (g3e.h.f(w7eVar, p2eVar, h(p2eVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = s2eVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                s2eVar4 = s2eVar;
            }
            return;
            s2eVar2 = s2eVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            g3e.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ho4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        s2e s2eVar;
        s2e s2eVar2 = s2e.d;
        if (executor != null) {
            if (!isDone() && (s2eVar = this.b) != s2eVar2) {
                s2e s2eVar3 = new s2e(runnable, executor);
                do {
                    s2eVar3.c = s2eVar;
                    if (!g3e.h.e(this, s2eVar, s2eVar3)) {
                        s2eVar = this.b;
                    } else {
                        return;
                    }
                } while (s2eVar != s2eVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        hed.e("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        o2e o2eVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof p2e;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (g3e.f) {
            o2eVar = new o2e(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                o2eVar = o2e.c;
            } else {
                o2eVar = o2e.d;
            }
            Objects.requireNonNull(o2eVar);
        }
        boolean z5 = false;
        while (true) {
            if (g3e.h.f(this, obj, o2eVar)) {
                j(this);
                if (!(obj instanceof p2e)) {
                    break;
                }
                d6e d6eVar = ((p2e) obj).b;
                if (d6eVar instanceof w7e) {
                    this = (w7e) d6eVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof p2e)) {
                        break;
                    }
                    z5 = true;
                } else {
                    d6eVar.cancel(z);
                    break;
                }
            } else {
                obj = this.a;
                if (g(obj)) {
                    return z5;
                }
            }
        }
        return true;
    }

    @Override
    public final Throwable d() {
        if (this instanceof w7e) {
            Object obj = this.a;
            if (obj instanceof r2e) {
                return ((r2e) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        d6e d6eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (d6eVar != null) {
            String x = ho4.x("inputFuture=[", d6eVar.toString(), "]");
            if (scheduledFuture != null) {
                long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
                if (delay > 0) {
                    return x + ", remaining delay=[" + delay + " ms]";
                }
            }
            return x;
        }
        return null;
    }

    @Override
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w7e.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
    }

    public final void i(StringBuilder sb) {
        Object obj;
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
            } catch (ExecutionException e) {
                sb.append("FAILURE, cause=[");
                sb.append(e.getCause());
                sb.append("]");
                return;
            } catch (Exception e2) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e2.getClass());
                sb.append(" thrown from get()]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        if (obj == null) {
            sb.append("null");
        } else if (obj == this) {
            sb.append("this future");
        } else {
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
        sb.append("]");
    }

    @Override
    public final boolean isCancelled() {
        return this.a instanceof o2e;
    }

    @Override
    public final boolean isDone() {
        boolean z;
        Object obj = this.a;
        boolean g = g(obj);
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        return z & g;
    }

    public final java.lang.String toString() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w7e.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        a3e a3eVar = a3e.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            a3e a3eVar2 = this.c;
            if (a3eVar2 != a3eVar) {
                a3e a3eVar3 = new a3e();
                do {
                    jkf jkfVar = g3e.h;
                    jkfVar.c(a3eVar3, a3eVar2);
                    if (jkfVar.g(this, a3eVar2, a3eVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(a3eVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    a3eVar2 = this.c;
                } while (a3eVar2 != a3eVar);
                Object obj3 = this.a;
                Objects.requireNonNull(obj3);
                return e(obj3);
            }
            Object obj32 = this.a;
            Objects.requireNonNull(obj32);
            return e(obj32);
        }
        throw new InterruptedException();
    }
}
