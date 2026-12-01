package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
public final class xy2 implements Executor, Closeable {
    public static final AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(xy2.class, "parkedWorkersStack$volatile");
    public static final AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(xy2.class, "controlState$volatile");
    public static final AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(xy2.class, "_isTerminated$volatile");
    public static final yd3 w = new yd3("NOT_IN_STACK", (byte) 2);
    private volatile int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile long controlState$volatile;
    public final String d;
    public final r25 e;
    public final r25 f;
    public final li9 h;
    private volatile long parkedWorkersStack$volatile;

    public xy2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i >= 1) {
            if (i2 >= i) {
                if (i2 <= 2097150) {
                    if (j > 0) {
                        this.e = new ch6();
                        this.f = new ch6();
                        this.h = new li9((i + 1) << 1);
                        this.controlState$volatile = i << 42;
                        this._isTerminated$volatile = 0;
                        return;
                    }
                    wka.h(zo8.n(j, "Idle worker keep alive time ", " must be positive"));
                    throw null;
                }
                wka.h(nf4.o(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
                throw null;
            }
            wka.h(m00.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        wka.h(nf4.o(i, "Core pool size ", " should be at least 1"));
        throw null;
    }

    public final int a() {
        boolean z;
        synchronized (this.h) {
            if (s.get(this) != 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return -1;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = r;
            long j = atomicLongFieldUpdater.get(this);
            int i = (int) (j & 2097151);
            int i2 = i - ((int) ((j & 4398044413952L) >> 21));
            if (i2 < 0) {
                i2 = 0;
            }
            if (i2 >= this.a) {
                return 0;
            }
            if (i >= this.b) {
                return 0;
            }
            int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
            if (i3 > 0 && this.h.b(i3) == null) {
                vy2 vy2Var = new vy2(this, i3);
                this.h.c(i3, vy2Var);
                if (i3 == ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                    int i4 = i2 + 1;
                    vy2Var.start();
                    return i4;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final void b(Runnable runnable, boolean z) {
        zob cpbVar;
        long j;
        vy2 vy2Var;
        boolean a;
        wy2 wy2Var;
        dpb.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof zob) {
            cpbVar = (zob) runnable;
            cpbVar.a = nanoTime;
            cpbVar.b = z;
        } else {
            cpbVar = new cpb(nanoTime, z, runnable);
        }
        boolean z2 = cpbVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        if (z2) {
            j = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof vy2) {
            vy2Var = (vy2) currentThread;
        } else {
            vy2Var = null;
        }
        if (vy2Var == null || vy2Var.n != this) {
            vy2Var = null;
        }
        if (vy2Var != null && (wy2Var = vy2Var.c) != wy2.e && (cpbVar.b || wy2Var != wy2.b)) {
            vy2Var.h = true;
            z8d z8dVar = vy2Var.a;
            z8dVar.getClass();
            cpbVar = (zob) dx.a(z8d.f, z8dVar, cpbVar);
            if (cpbVar != null) {
                AtomicReferenceArray atomicReferenceArray = z8dVar.a;
                if (z8dVar.a() != 127) {
                    if (cpbVar.b) {
                        z8d.c.incrementAndGet(z8dVar);
                    }
                    int intVolatile = dx.a.getIntVolatile(z8dVar, z8d.g) & 127;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, cpbVar);
                    z8d.b.incrementAndGet(z8dVar);
                }
            }
            cpbVar = null;
        }
        if (cpbVar != null) {
            if (cpbVar.b) {
                a = this.f.a(cpbVar);
            } else {
                a = this.e.a(cpbVar);
            }
            if (!a) {
                throw new RejectedExecutionException(m00.k(new StringBuilder(), this.d, " was terminated"));
            }
        }
        if (z2) {
            if (!e() && !d(j)) {
                e();
            }
        } else if (e() || d(atomicLongFieldUpdater.get(this))) {
        } else {
            e();
        }
    }

    public final void c(vy2 vy2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = vy2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        } else if (c == null) {
                            i3 = 0;
                            break;
                        } else {
                            vy2 vy2Var2 = (vy2) c;
                            int b = vy2Var2.b();
                            if (b != 0) {
                                i3 = b;
                                break;
                            }
                            c = vy2Var2.c();
                        }
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                xy2 xy2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(xy2Var, j, j2 | i3)) {
                    return;
                }
                this = xy2Var;
            }
        }
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy2.close():void");
    }

    public final boolean d(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.a;
        if (i < i2) {
            int a = a();
            if (a == 1 && i2 > 1) {
                a();
            }
            if (a > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        xy2 xy2Var;
        yd3 yd3Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            vy2 vy2Var = (vy2) this.h.b((int) (2097151 & j));
            if (vy2Var == null) {
                vy2Var = null;
                xy2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = vy2Var.c();
                while (true) {
                    yd3Var = w;
                    if (c == yd3Var) {
                        i = -1;
                        break;
                    } else if (c == null) {
                        i = 0;
                        break;
                    } else {
                        vy2 vy2Var2 = (vy2) c;
                        i = vy2Var2.b();
                        if (i != 0) {
                            break;
                        }
                        c = vy2Var2.c();
                        atomicLongFieldUpdater = atomicLongFieldUpdater;
                        this = this;
                    }
                }
                if (i >= 0) {
                    xy2 xy2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(xy2Var2, j, j2 | i);
                    xy2Var = xy2Var2;
                    if (compareAndSet) {
                        vy2Var.g(yd3Var);
                    }
                    this = xy2Var;
                } else {
                    continue;
                }
            }
            if (vy2Var == null) {
                return false;
            }
            if (vy2.r.compareAndSet(vy2Var, -1, 0)) {
                LockSupport.unpark(vy2Var);
                return true;
            }
            this = xy2Var;
        }
    }

    @Override
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        li9 li9Var = this.h;
        int a = li9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            vy2 vy2Var = (vy2) li9Var.b(i6);
            if (vy2Var != null) {
                z8d z8dVar = vy2Var.a;
                z8dVar.getClass();
                Object objectVolatile = dx.a.getObjectVolatile(z8dVar, z8d.f);
                int a2 = z8dVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = vy2Var.c.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            if (ordinal != 3) {
                                if (ordinal == 4) {
                                    i5++;
                                } else {
                                    throw new RuntimeException();
                                }
                            } else {
                                i4++;
                                if (a2 > 0) {
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(a2);
                                    sb.append('d');
                                    arrayList.add(sb.toString());
                                }
                            }
                        } else {
                            i3++;
                        }
                    } else {
                        i2++;
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(a2);
                        sb2.append('b');
                        arrayList.add(sb2.toString());
                    }
                } else {
                    i++;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(a2);
                    sb3.append('c');
                    arrayList.add(sb3.toString());
                }
            }
        }
        long j = r.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(ra3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        et2.v(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        et2.v(sb4, i2, ", parked = ", i3, ", dormant = ");
        et2.v(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.e.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i7 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
