package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class zxd extends gtd implements ewd {
    public ewd n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof osd)) {
            if (obj instanceof rsd) {
                Throwable th = ((rsd) obj).a;
                if (th == null) {
                    gtd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(rsd.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == gtd.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((osd) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof psd)) {
            return true;
        }
        return false;
    }

    public static Object h(ewd ewdVar) {
        Object obj;
        Throwable d;
        if (ewdVar instanceof zxd) {
            Object obj2 = ((zxd) ewdVar).a;
            if (obj2 instanceof osd) {
                osd osdVar = (osd) obj2;
                if (osdVar.a) {
                    RuntimeException runtimeException = osdVar.b;
                    obj2 = runtimeException != null ? new osd(false, runtimeException) : osd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((ewdVar instanceof gtd) && (d = ((gtd) ewdVar).d()) != null) {
            return new rsd(d);
        } else {
            boolean isCancelled = ewdVar.isCancelled();
            boolean z = true;
            if ((!gtd.f) & isCancelled) {
                osd osdVar2 = osd.d;
                Objects.requireNonNull(osdVar2);
                return osdVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = ewdVar.get();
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
                    return new rsd(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new rsd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(ewdVar)), e2));
                    }
                    return new osd(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new osd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(ewdVar)), e3));
                    }
                    return new rsd(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new rsd(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new osd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(ewdVar))));
            }
            if (obj == null) {
                return gtd.d;
            }
            return obj;
        }
    }

    public static void j(zxd zxdVar) {
        boolean z;
        ssd ssdVar;
        ssd ssdVar2 = null;
        while (true) {
            zxdVar.getClass();
            for (atd b = gtd.h.b(zxdVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            ewd ewdVar = zxdVar.n;
            boolean z2 = zxdVar.a instanceof osd;
            boolean z3 = true;
            if (ewdVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = zxdVar.a;
                ewdVar.cancel(((obj instanceof osd) && ((osd) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = zxdVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            zxdVar.n = null;
            zxdVar.r = null;
            ssd ssdVar3 = ssdVar2;
            ssd a = gtd.h.a(zxdVar);
            ssd ssdVar4 = ssdVar3;
            while (a != null) {
                ssd ssdVar5 = a.c;
                a.c = ssdVar4;
                ssdVar4 = a;
                a = ssdVar5;
            }
            while (ssdVar4 != null) {
                Runnable runnable = ssdVar4.a;
                ssdVar = ssdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof psd) {
                    psd psdVar = (psd) runnable;
                    zxdVar = psdVar.a;
                    if (zxdVar.a == psdVar) {
                        if (gtd.h.f(zxdVar, psdVar, h(psdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = ssdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                ssdVar4 = ssdVar;
            }
            return;
            ssdVar2 = ssdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            gtd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", se4.r("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        ssd ssdVar;
        ssd ssdVar2 = ssd.d;
        if (executor != null) {
            if (!isDone() && (ssdVar = this.b) != ssdVar2) {
                ssd ssdVar3 = new ssd(runnable, executor);
                do {
                    ssdVar3.c = ssdVar;
                    if (!gtd.h.e(this, ssdVar, ssdVar3)) {
                        ssdVar = this.b;
                    } else {
                        return;
                    }
                } while (ssdVar != ssdVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        p4d.j("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        osd osdVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof psd;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (gtd.f) {
            osdVar = new osd(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                osdVar = osd.c;
            } else {
                osdVar = osd.d;
            }
            Objects.requireNonNull(osdVar);
        }
        boolean z5 = false;
        while (true) {
            if (gtd.h.f(this, obj, osdVar)) {
                j(this);
                if (!(obj instanceof psd)) {
                    break;
                }
                ewd ewdVar = ((psd) obj).b;
                if (ewdVar instanceof zxd) {
                    this = (zxd) ewdVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof psd)) {
                        break;
                    }
                    z5 = true;
                } else {
                    ewdVar.cancel(z);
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
        if (this instanceof zxd) {
            Object obj = this.a;
            if (obj instanceof rsd) {
                return ((rsd) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        ewd ewdVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (ewdVar != null) {
            String o = uv6.o("inputFuture=[", ewdVar.toString(), "]");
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxd.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof osd;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxd.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        atd atdVar = atd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            atd atdVar2 = this.c;
            if (atdVar2 != atdVar) {
                atd atdVar3 = new atd();
                do {
                    gaf gafVar = gtd.h;
                    gafVar.c(atdVar3, atdVar2);
                    if (gafVar.g(this, atdVar2, atdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(atdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    atdVar2 = this.c;
                } while (atdVar2 != atdVar);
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
