package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
public final class zdc extends AtomicReference implements Runnable {
    public static final kw d = new kw((byte) 8);
    public static final kw e = new kw((byte) 8);
    public static final kw f = new kw((byte) 16);
    public static final kw h = new kw((byte) 16);
    public final byte a = 0;
    public final Callable b;
    public final Object c;

    public zdc(gqf gqfVar, Callable callable) {
        this.c = gqfVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        cw5 cw5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof cw5;
            kw kwVar = e;
            if (!z2) {
                if (runnable != kwVar) {
                    break;
                }
            } else {
                cw5Var = (cw5) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == kwVar || compareAndSet(runnable, kwVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(cw5Var);
                }
            } else {
                Thread.yield();
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    public final void b(Thread thread) {
        Runnable runnable = (Runnable) get();
        lpf lpfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof lpf;
            kw kwVar = h;
            if (!z2) {
                if (runnable != kwVar) {
                    break;
                }
            } else {
                lpfVar = (lpf) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == kwVar || compareAndSet(runnable, kwVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(lpfVar);
                }
            } else {
                Thread.yield();
            }
            runnable = (Runnable) get();
        }
        if (z) {
            thread.interrupt();
        }
    }

    @Override
    public final void run() {
        Object call;
        byte b = this.a;
        Callable callable = this.b;
        Object obj = null;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                aec aecVar = (aec) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = aecVar.isDone();
                    kw kwVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, kwVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    aecVar.m(th);
                                    return;
                                }
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, kwVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    aecVar.l(null);
                                }
                            }
                        }
                    }
                    if (!isDone) {
                        return;
                    }
                    return;
                }
                return;
            default:
                gqf gqfVar = (gqf) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = gqfVar.isDone();
                    kw kwVar2 = f;
                    if (!isDone2) {
                        try {
                            call = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread2, kwVar2)) {
                                    b(currentThread2);
                                }
                                if (xof.f.f(gqfVar, null, new qof(th2))) {
                                    xof.g(gqfVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, kwVar2)) {
                                    b(currentThread2);
                                }
                                if (xof.f.f(gqfVar, null, xof.h)) {
                                    xof.g(gqfVar);
                                }
                                throw th3;
                            }
                        }
                    } else {
                        call = null;
                    }
                    if (!compareAndSet(currentThread2, kwVar2)) {
                        b(currentThread2);
                    }
                    if (!isDone2) {
                        if (call == null) {
                            call = xof.h;
                        }
                        if (xof.f.f(gqfVar, null, call)) {
                            xof.g(gqfVar);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final String toString() {
        byte b = this.a;
        Callable callable = this.b;
        String str = "running=[NOT STARTED YET]";
        switch (b) {
            case 0:
                Runnable runnable = (Runnable) get();
                if (runnable == d) {
                    str = "running=[DONE]";
                } else if (runnable instanceof cw5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = f10.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof lpf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = xg4.y("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return xg4.y(str, ", ", callable.toString());
        }
    }

    public zdc(aec aecVar, Callable callable) {
        this.c = aecVar;
        callable.getClass();
        this.b = callable;
    }
}
