package defpackage;

import j$.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
public final class w1e extends exd implements b0e {
    public b0e n;
    public ScheduledFuture r;

    public static Object e(Object obj) {
        if (!(obj instanceof mwd)) {
            if (obj instanceof pwd) {
                Throwable th = ((pwd) obj).a;
                if (th == null) {
                    exd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "getDoneValue", "Failure.exception is unexpectedly null.");
                    throw new ExecutionException(pwd.c.a);
                }
                throw new ExecutionException(th);
            } else if (obj == exd.d) {
                return null;
            } else {
                return obj;
            }
        }
        RuntimeException runtimeException = ((mwd) obj).b;
        CancellationException cancellationException = new CancellationException("Task was cancelled.");
        cancellationException.initCause(runtimeException);
        throw cancellationException;
    }

    public static boolean g(Object obj) {
        if (!(obj instanceof nwd)) {
            return true;
        }
        return false;
    }

    public static Object h(b0e b0eVar) {
        Object obj;
        Throwable d;
        if (b0eVar instanceof w1e) {
            Object obj2 = ((w1e) b0eVar).a;
            if (obj2 instanceof mwd) {
                mwd mwdVar = (mwd) obj2;
                if (mwdVar.a) {
                    RuntimeException runtimeException = mwdVar.b;
                    obj2 = runtimeException != null ? new mwd(false, runtimeException) : mwd.d;
                }
            }
            Objects.requireNonNull(obj2);
            return obj2;
        } else if ((b0eVar instanceof exd) && (d = ((exd) b0eVar).d()) != null) {
            return new pwd(d);
        } else {
            boolean isCancelled = b0eVar.isCancelled();
            boolean z = true;
            if ((!exd.f) & isCancelled) {
                mwd mwdVar2 = mwd.d;
                Objects.requireNonNull(mwdVar2);
                return mwdVar2;
            }
            boolean z2 = false;
            while (true) {
                try {
                    try {
                        obj = b0eVar.get();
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
                    return new pwd(e);
                } catch (CancellationException e2) {
                    if (!isCancelled) {
                        return new pwd(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: ".concat(String.valueOf(b0eVar)), e2));
                    }
                    return new mwd(false, e2);
                } catch (ExecutionException e3) {
                    if (isCancelled) {
                        return new mwd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(b0eVar)), e3));
                    }
                    return new pwd(e3.getCause());
                } catch (Exception e4) {
                    e = e4;
                    return new pwd(e);
                }
            }
            if (z2) {
                Thread.currentThread().interrupt();
            }
            if (isCancelled) {
                return new mwd(false, new IllegalArgumentException("get() did not throw CancellationException, despite reporting isCancelled() == true: ".concat(String.valueOf(b0eVar))));
            }
            if (obj == null) {
                return exd.d;
            }
            return obj;
        }
    }

    public static void j(w1e w1eVar) {
        boolean z;
        qwd qwdVar;
        qwd qwdVar2 = null;
        while (true) {
            w1eVar.getClass();
            for (ywd b = exd.h.b(w1eVar); b != null; b = b.b) {
                Thread thread = b.a;
                if (thread != null) {
                    b.a = null;
                    LockSupport.unpark(thread);
                }
            }
            b0e b0eVar = w1eVar.n;
            boolean z2 = w1eVar.a instanceof mwd;
            boolean z3 = true;
            if (b0eVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (z & z2) {
                Object obj = w1eVar.a;
                b0eVar.cancel(((obj instanceof mwd) && ((mwd) obj).a) ? false : false);
            }
            ScheduledFuture scheduledFuture = w1eVar.r;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            w1eVar.n = null;
            w1eVar.r = null;
            qwd qwdVar3 = qwdVar2;
            qwd a = exd.h.a(w1eVar);
            qwd qwdVar4 = qwdVar3;
            while (a != null) {
                qwd qwdVar5 = a.c;
                a.c = qwdVar4;
                qwdVar4 = a;
                a = qwdVar5;
            }
            while (qwdVar4 != null) {
                Runnable runnable = qwdVar4.a;
                qwdVar = qwdVar4.c;
                Objects.requireNonNull(runnable);
                if (runnable instanceof nwd) {
                    nwd nwdVar = (nwd) runnable;
                    w1eVar = nwdVar.a;
                    if (w1eVar.a == nwdVar) {
                        if (exd.h.f(w1eVar, nwdVar, h(nwdVar.b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = qwdVar4.b;
                    Objects.requireNonNull(executor);
                    k(runnable, executor);
                }
                qwdVar4 = qwdVar;
            }
            return;
            qwdVar2 = qwdVar;
        }
    }

    public static void k(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e) {
            exd.e.c().logp(Level.SEVERE, "com.google.common.util.concurrent.AbstractFuture", "executeListener", xg4.q("RuntimeException while executing runnable ", String.valueOf(runnable), " with executor ", String.valueOf(executor)), (Throwable) e);
        }
    }

    @Override
    public final void c(Runnable runnable, Executor executor) {
        qwd qwdVar;
        qwd qwdVar2 = qwd.d;
        if (executor != null) {
            if (!isDone() && (qwdVar = this.b) != qwdVar2) {
                qwd qwdVar3 = new qwd(runnable, executor);
                do {
                    qwdVar3.c = qwdVar;
                    if (!exd.h.e(this, qwdVar, qwdVar3)) {
                        qwdVar = this.b;
                    } else {
                        return;
                    }
                } while (qwdVar != qwdVar2);
                k(runnable, executor);
                return;
            }
            k(runnable, executor);
            return;
        }
        i8d.i("Executor was null.");
    }

    @Override
    public final boolean cancel(boolean z) {
        boolean z2;
        mwd mwdVar;
        boolean z3;
        Object obj = this.a;
        boolean z4 = obj instanceof nwd;
        if (obj == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!(z2 | z4)) {
            return false;
        }
        if (exd.f) {
            mwdVar = new mwd(z, new CancellationException("Future.cancel() was called."));
        } else {
            if (z) {
                mwdVar = mwd.c;
            } else {
                mwdVar = mwd.d;
            }
            Objects.requireNonNull(mwdVar);
        }
        boolean z5 = false;
        while (true) {
            if (exd.h.f(this, obj, mwdVar)) {
                j(this);
                if (!(obj instanceof nwd)) {
                    break;
                }
                b0e b0eVar = ((nwd) obj).b;
                if (b0eVar instanceof w1e) {
                    this = (w1e) b0eVar;
                    obj = this.a;
                    if (obj == null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 && !(obj instanceof nwd)) {
                        break;
                    }
                    z5 = true;
                } else {
                    b0eVar.cancel(z);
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
        if (this instanceof w1e) {
            Object obj = this.a;
            if (obj instanceof pwd) {
                return ((pwd) obj).a;
            }
            return null;
        }
        return null;
    }

    public final String f() {
        b0e b0eVar = this.n;
        ScheduledFuture scheduledFuture = this.r;
        if (b0eVar != null) {
            String y = xg4.y("inputFuture=[", b0eVar.toString(), "]");
            if (scheduledFuture != null) {
                long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
                if (delay > 0) {
                    return y + ", remaining delay=[" + delay + " ms]";
                }
            }
            return y;
        }
        return null;
    }

    @Override
    public final java.lang.Object get(long r20, java.util.concurrent.TimeUnit r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w1e.get(long, java.util.concurrent.TimeUnit):java.lang.Object");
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
        return this.a instanceof mwd;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w1e.toString():java.lang.String");
    }

    @Override
    public final Object get() {
        Object obj;
        ywd ywdVar = ywd.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if ((obj2 != null) && g(obj2)) {
                return e(obj2);
            }
            ywd ywdVar2 = this.c;
            if (ywdVar2 != ywdVar) {
                ywd ywdVar3 = new ywd();
                do {
                    jef jefVar = exd.h;
                    jefVar.c(ywdVar3, ywdVar2);
                    if (jefVar.g(this, ywdVar2, ywdVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                a(ywdVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & g(obj)));
                        return e(obj);
                    }
                    ywdVar2 = this.c;
                } while (ywdVar2 != ywdVar);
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
