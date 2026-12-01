package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class yyd extends hud implements exd {
    public exd n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof ptd)) {
            if (obj instanceof std) {
                Throwable th = ((std) obj).a;
                if (th == null) {
                    hud.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(std.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == hud.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((ptd) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof qtd)) {
            return true;
        }
        return false;
    }

    public static Object h(exd exdVar) {
        Object obj;
        Throwable d;
        if (exdVar instanceof yyd) {
            Object obj2 = ((yyd) exdVar).a;
            if (obj2 instanceof ptd) {
                ptd ptdVar = (ptd) obj2;
                if (ptdVar.a) {
                    RuntimeException runtimeException = ptdVar.b;
                    obj2 = runtimeException != null ? new ptd(false, runtimeException) : ptd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((exdVar instanceof hud) && (d = ((hud) exdVar).d()) != null) {
            return new std(d);
        } else {
            boolean isCancelled = exdVar.isCancelled();
            boolean z = true;
            if ((!hud.f) & isCancelled) {
                ptd ptdVar2 = ptd.d;
                Objects.requireNonNull(ptdVar2);
                return ptdVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = exdVar.get();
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
                    return new std(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new std(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(exdVar)), e2));
                    }
                    return new ptd(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new ptd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(exdVar)), e3));
                    }
                    return new std(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new std(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new ptd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(exdVar))));
            }
            if (obj == null) {
                return hud.d;
            }
            return obj;
        }
    }

    public static void j(yyd yydVar) {
        boolean z;
        ttd ttdVar;
        ttd ttdVar2 = null;
        while (true) {
            yydVar.getClass();
            for (bud b = hud.h.b(yydVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            exd exdVar = yydVar.n;
            boolean z2 = yydVar.a instanceof ptd;
            boolean z3 = true;
            if (exdVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = yydVar.a;
                exdVar.cancel(((obj instanceof ptd) && ((ptd) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = yydVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            yydVar.n = null;
            yydVar.r = null;
            ttd ttdVar3 = ttdVar2;
            ttd a = hud.h.a(yydVar);
            ttd ttdVar4 = ttdVar3;
            while (a != null) {
                ttd ttdVar5 = a.c;
                a.c = ttdVar4;
                ttdVar4 = a;
                a = ttdVar5;
            }
            while (ttdVar4 != null) {
                Runnable runnable = ttdVar4.a;
                ttdVar = ttdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof qtd) {
                    qtd qtdVar = (qtd) runnable;
                    yydVar = qtdVar.a;
                    if (yydVar.a == qtdVar) {
                        if (hud.h.f(yydVar, qtdVar, h(qtdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = ttdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                ttdVar4 = ttdVar;
            }
            return;
            ttdVar2 = ttdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            hud.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", nf4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        ttd ttdVar;
        ttd ttdVar2 = ttd.d;
        if (executor != null) {
            if (!isDone() && (ttdVar = this.b) != ttdVar2) {
                ttd ttdVar3 = new ttd(runnable, executor);
                do {
                    ttdVar3.c = ttdVar;
                    if (!hud.h.e(this, ttdVar, ttdVar3)) {
                        ttdVar = this.b;
                    } else {
                        return;
                    }
                } while (ttdVar != ttdVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        p5d.j("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        ptd ptdVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof qtd;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (hud.f) {
            ptdVar = new ptd(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                ptdVar = ptd.c;
            } else {
                ptdVar = ptd.d;
            }
            Objects.requireNonNull(ptdVar);
        }
        boolean z5 = false;
        while (true) {
            if (hud.h.f(this, obj, ptdVar)) {
                j(this);
                if (!(obj instanceof qtd)) {
                    break;
                }
                exd exdVar = ((qtd) obj).b;
                if (exdVar instanceof yyd) {
                    this = (yyd) exdVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof qtd)) {
                        break;
                    }
                    z5 = true;
                } else {
                    exdVar.cancel(z);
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
        if (this instanceof yyd) {
            Object obj = this.a;
            if (obj instanceof std) {
                return ((std) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        exd exdVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (exdVar != null) {
            String o = rw6.o("inputFuture=[", exdVar.toString(), "]");
            if (scheduledFuture != null) {
                long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
                if (delay > 0) {
                    return o + ", remaining delay=[" + delay + " ms]";
                }
            }
            return o;
        }
        return null;
    }

    @Override
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yyd.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof ptd;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yyd.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        bud budVar = bud.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            bud budVar2 = this.c;
            if (budVar2 != budVar) {
                bud budVar3 = new bud();
                do {
                    hbf hbfVar = hud.h;
                    hbfVar.c(budVar3, budVar2);
                    if (hbfVar.g(this, budVar2, budVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(budVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    budVar2 = this.c;
                } while (budVar2 != budVar);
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
