package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class wqg extends gmg implements dpg {
    public dpg n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof olg)) {
            if (obj instanceof rlg) {
                Throwable th = ((rlg) obj).a;
                if (th == null) {
                    gmg.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(rlg.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == gmg.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((olg) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof plg)) {
            return true;
        }
        return false;
    }

    public static Object h(dpg dpgVar) {
        Object obj;
        Throwable d;
        if (dpgVar instanceof wqg) {
            Object obj2 = ((wqg) dpgVar).a;
            if (obj2 instanceof olg) {
                olg olgVar = (olg) obj2;
                if (olgVar.a) {
                    RuntimeException runtimeException = olgVar.b;
                    obj2 = runtimeException != null ? new olg(false, runtimeException) : olg.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((dpgVar instanceof gmg) && (d = ((gmg) dpgVar).d()) != null) {
            return new rlg(d);
        } else {
            boolean isCancelled = dpgVar.isCancelled();
            boolean z = true;
            if ((!gmg.f) & isCancelled) {
                olg olgVar2 = olg.d;
                Objects.requireNonNull(olgVar2);
                return olgVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = dpgVar.get();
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
                    return new rlg(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new rlg(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(dpgVar)), e2));
                    }
                    return new olg(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new olg(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(dpgVar)), e3));
                    }
                    return new rlg(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new rlg(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new olg(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(dpgVar))));
            }
            if (obj == null) {
                return gmg.d;
            }
            return obj;
        }
    }

    public static void j(wqg wqgVar) {
        boolean z;
        slg slgVar;
        slg slgVar2 = null;
        while (true) {
            wqgVar.getClass();
            for (amg b = gmg.h.b(wqgVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            dpg dpgVar = wqgVar.n;
            boolean z2 = wqgVar.a instanceof olg;
            boolean z3 = true;
            if (dpgVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = wqgVar.a;
                dpgVar.cancel(((obj instanceof olg) && ((olg) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = wqgVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            wqgVar.n = null;
            wqgVar.r = null;
            slg slgVar3 = slgVar2;
            slg a = gmg.h.a(wqgVar);
            slg slgVar4 = slgVar3;
            while (a != null) {
                slg slgVar5 = a.c;
                a.c = slgVar4;
                slgVar4 = a;
                a = slgVar5;
            }
            while (slgVar4 != null) {
                Runnable runnable = slgVar4.a;
                slgVar = slgVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof plg) {
                    plg plgVar = (plg) runnable;
                    wqgVar = plgVar.a;
                    if (wqgVar.a == plgVar) {
                        if (gmg.h.f(wqgVar, plgVar, h(plgVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = slgVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                slgVar4 = slgVar;
            }
            return;
            slgVar2 = slgVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            gmg.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", ss6.p("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        slg slgVar;
        slg slgVar2 = slg.d;
        if (executor != null) {
            if (!isDone() && (slgVar = this.b) != slgVar2) {
                slg slgVar3 = new slg(runnable, executor);
                do {
                    slgVar3.c = slgVar;
                    if (!gmg.h.e(this, slgVar, slgVar3)) {
                        slgVar = this.b;
                    } else {
                        return;
                    }
                } while (slgVar != slgVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        i1g.h("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        olg olgVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof plg;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (gmg.f) {
            olgVar = new olg(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                olgVar = olg.c;
            } else {
                olgVar = olg.d;
            }
            Objects.requireNonNull(olgVar);
        }
        boolean z5 = false;
        while (true) {
            if (gmg.h.f(this, obj, olgVar)) {
                j(this);
                if (!(obj instanceof plg)) {
                    break;
                }
                dpg dpgVar = ((plg) obj).b;
                if (dpgVar instanceof wqg) {
                    this = (wqg) dpgVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof plg)) {
                        break;
                    }
                    z5 = true;
                } else {
                    dpgVar.cancel(z);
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
        if (this instanceof wqg) {
            Object obj = this.a;
            if (obj instanceof rlg) {
                return ((rlg) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        dpg dpgVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (dpgVar != null) {
            String o = ss6.o("inputFuture=[", dpgVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wqg.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof olg;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wqg.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        amg amgVar = amg.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            amg amgVar2 = this.c;
            if (amgVar2 != amgVar) {
                amg amgVar3 = new amg();
                do {
                    i4i i4iVar = gmg.h;
                    i4iVar.c(amgVar3, amgVar2);
                    if (i4iVar.g(this, amgVar2, amgVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(amgVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    amgVar2 = this.c;
                } while (amgVar2 != amgVar);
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
