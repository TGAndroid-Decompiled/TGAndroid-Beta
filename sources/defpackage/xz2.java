package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
public final class xz2 implements Executor, Closeable {
    public static final AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(xz2.class, "parkedWorkersStack$volatile");
    public static final AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(xz2.class, "controlState$volatile");
    public static final AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(xz2.class, "_isTerminated$volatile");
    public static final qv2 w = new qv2("NOT_IN_STACK", (byte) 3);
    private volatile int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile long controlState$volatile;
    public final String d;
    public final g55 e;
    public final g55 f;
    public final el9 h;
    private volatile long parkedWorkersStack$volatile;

    public xz2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i >= 1) {
            if (i2 >= i) {
                if (i2 <= 2097150) {
                    if (j > 0) {
                        this.e = new rj6();
                        this.f = new rj6();
                        this.h = new el9((i + 1) << 1);
                        this.controlState$volatile = i << 42;
                        this._isTerminated$volatile = 0;
                        return;
                    }
                    sma.i(zr8.n(j, "Idle worker keep alive time ", " must be positive"));
                    throw null;
                }
                sma.i(ah4.n(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
                throw null;
            }
            sma.i(j10.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        sma.i(ah4.n(i, "Core pool size ", " should be at least 1"));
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
                vz2 vz2Var = new vz2(this, i3);
                this.h.c(i3, vz2Var);
                if (i3 == ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                    int i4 = i2 + 1;
                    vz2Var.start();
                    return i4;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final void b(Runnable runnable, boolean z) {
        dsb gsbVar;
        long j;
        vz2 vz2Var;
        boolean a;
        wz2 wz2Var;
        hsb.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof dsb) {
            gsbVar = (dsb) runnable;
            gsbVar.a = nanoTime;
            gsbVar.b = z;
        } else {
            gsbVar = new gsb(nanoTime, z, runnable);
        }
        boolean z2 = gsbVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        if (z2) {
            j = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof vz2) {
            vz2Var = (vz2) currentThread;
        } else {
            vz2Var = null;
        }
        if (vz2Var == null || vz2Var.n != this) {
            vz2Var = null;
        }
        if (vz2Var != null && (wz2Var = vz2Var.c) != wz2.e && (gsbVar.b || wz2Var != wz2.b)) {
            vz2Var.h = true;
            dcd dcdVar = vz2Var.a;
            dcdVar.getClass();
            gsbVar = (dsb) ay.a(dcd.f, dcdVar, gsbVar);
            if (gsbVar != null) {
                AtomicReferenceArray atomicReferenceArray = dcdVar.a;
                if (dcdVar.a() != 127) {
                    if (gsbVar.b) {
                        dcd.c.incrementAndGet(dcdVar);
                    }
                    int intVolatile = ay.a.getIntVolatile(dcdVar, dcd.g) & 127;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, gsbVar);
                    dcd.b.incrementAndGet(dcdVar);
                }
            }
            gsbVar = null;
        }
        if (gsbVar != null) {
            if (gsbVar.b) {
                a = this.f.a(gsbVar);
            } else {
                a = this.e.a(gsbVar);
            }
            if (!a) {
                throw new RejectedExecutionException(j10.k(new StringBuilder(), this.d, " was terminated"));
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

    public final void c(vz2 vz2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = vz2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        } else if (c == null) {
                            i3 = 0;
                            break;
                        } else {
                            vz2 vz2Var2 = (vz2) c;
                            int b = vz2Var2.b();
                            if (b != 0) {
                                i3 = b;
                                break;
                            }
                            c = vz2Var2.c();
                        }
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                xz2 xz2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(xz2Var, j, j2 | i3)) {
                    return;
                }
                this = xz2Var;
            }
        }
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xz2.close():void");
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
        xz2 xz2Var;
        qv2 qv2Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            vz2 vz2Var = (vz2) this.h.b((int) (2097151 & j));
            if (vz2Var == null) {
                vz2Var = null;
                xz2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = vz2Var.c();
                while (true) {
                    qv2Var = w;
                    if (c == qv2Var) {
                        i = -1;
                        break;
                    } else if (c == null) {
                        i = 0;
                        break;
                    } else {
                        vz2 vz2Var2 = (vz2) c;
                        i = vz2Var2.b();
                        if (i != 0) {
                            break;
                        }
                        c = vz2Var2.c();
                        atomicLongFieldUpdater = atomicLongFieldUpdater;
                        this = this;
                    }
                }
                if (i >= 0) {
                    xz2 xz2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(xz2Var2, j, j2 | i);
                    xz2Var = xz2Var2;
                    if (compareAndSet) {
                        vz2Var.g(qv2Var);
                    }
                    this = xz2Var;
                } else {
                    continue;
                }
            }
            if (vz2Var == null) {
                return false;
            }
            if (vz2.r.compareAndSet(vz2Var, -1, 0)) {
                LockSupport.unpark(vz2Var);
                return true;
            }
            this = xz2Var;
        }
    }

    @Override
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        el9 el9Var = this.h;
        int a = el9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            vz2 vz2Var = (vz2) el9Var.b(i6);
            if (vz2Var != null) {
                dcd dcdVar = vz2Var.a;
                dcdVar.getClass();
                Object objectVolatile = ay.a.getObjectVolatile(dcdVar, dcd.f);
                int a2 = dcdVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = vz2Var.c.ordinal();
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
        sb4.append(sb3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        ku2.v(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        ku2.v(sb4, i2, ", parked = ", i3, ", dormant = ");
        ku2.v(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
