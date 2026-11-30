package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.LockSupport;
public final class x8c extends AtomicReference implements Runnable {
    public static final sv d = new sv((byte) 8);
    public static final sv e = new sv((byte) 8);
    public static final sv f = new sv((byte) 16);
    public static final sv h = new sv((byte) 16);
    public final byte a = 1;
    public final Callable b;
    public final Object c;

    public x8c(rkf rkfVar, Callable callable) {
        this.c = rkfVar;
        callable.getClass();
        this.b = callable;
    }

    public final void a(Thread thread) {
        Runnable runnable = (Runnable) get();
        ts5 ts5Var = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof ts5;
            sv svVar = e;
            if (!z2) {
                if (runnable != svVar) {
                    break;
                }
            } else {
                ts5Var = (ts5) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == svVar || compareAndSet(runnable, svVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(ts5Var);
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
        wjf wjfVar = null;
        boolean z = false;
        int i = 0;
        while (true) {
            boolean z2 = runnable instanceof wjf;
            sv svVar = h;
            if (!z2) {
                if (runnable != svVar) {
                    break;
                }
            } else {
                wjfVar = (wjf) runnable;
            }
            i++;
            if (i > 1000) {
                if (runnable == svVar || compareAndSet(runnable, svVar)) {
                    if (!Thread.interrupted() && !z) {
                        z = false;
                    } else {
                        z = true;
                    }
                    LockSupport.park(wjfVar);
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
                y8c y8cVar = (y8c) obj2;
                Thread currentThread = Thread.currentThread();
                if (compareAndSet(null, currentThread)) {
                    boolean isDone = y8cVar.isDone();
                    sv svVar = d;
                    if (!isDone) {
                        try {
                            obj = callable.call();
                        } catch (Throwable th) {
                            try {
                                if (th instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread, svVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    y8cVar.m(th);
                                    return;
                                }
                                return;
                            } finally {
                                if (!compareAndSet(currentThread, svVar)) {
                                    a(currentThread);
                                }
                                if (!isDone) {
                                    y8cVar.l(null);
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
                rkf rkfVar = (rkf) obj2;
                Thread currentThread2 = Thread.currentThread();
                if (compareAndSet(null, currentThread2)) {
                    boolean isDone2 = rkfVar.isDone();
                    sv svVar2 = f;
                    if (!isDone2) {
                        try {
                            call = callable.call();
                        } catch (Throwable th2) {
                            try {
                                if (th2 instanceof InterruptedException) {
                                    Thread.currentThread().interrupt();
                                }
                                if (!compareAndSet(currentThread2, svVar2)) {
                                    b(currentThread2);
                                }
                                if (ijf.f.f(rkfVar, null, new bjf(th2))) {
                                    ijf.g(rkfVar);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (!compareAndSet(currentThread2, svVar2)) {
                                    b(currentThread2);
                                }
                                if (ijf.f.f(rkfVar, null, ijf.h)) {
                                    ijf.g(rkfVar);
                                }
                                throw th3;
                            }
                        }
                    } else {
                        call = null;
                    }
                    if (!compareAndSet(currentThread2, svVar2)) {
                        b(currentThread2);
                    }
                    if (!isDone2) {
                        if (call == null) {
                            call = ijf.h;
                        }
                        if (ijf.f.f(rkfVar, null, call)) {
                            ijf.g(rkfVar);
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
                } else if (runnable instanceof ts5) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable instanceof Thread) {
                    str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
                }
                StringBuilder l = b00.l(str, ", ");
                l.append(callable.toString());
                return l.toString();
            default:
                Runnable runnable2 = (Runnable) get();
                if (runnable2 == f) {
                    str = "running=[DONE]";
                } else if (runnable2 instanceof wjf) {
                    str = "running=[INTERRUPTED]";
                } else if (runnable2 instanceof Thread) {
                    str = me4.y("running=[RUNNING ON ", ((Thread) runnable2).getName(), "]");
                }
                return me4.y(str, ", ", callable.toString());
        }
    }

    public x8c(y8c y8cVar, Callable callable) {
        this.c = y8cVar;
        callable.getClass();
        this.b = callable;
    }
}
