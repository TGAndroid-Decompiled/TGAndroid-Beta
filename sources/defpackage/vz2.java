package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.LockSupport;
public final class vz2 implements Executor, Closeable {
    public static final AtomicLongFieldUpdater n = AtomicLongFieldUpdater.newUpdater(vz2.class, "parkedWorkersStack$volatile");
    public static final AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(vz2.class, "controlState$volatile");
    public static final AtomicIntegerFieldUpdater s = AtomicIntegerFieldUpdater.newUpdater(vz2.class, "_isTerminated$volatile");
    public static final xu5 w = new xu5("NOT_IN_STACK");
    private volatile int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile long controlState$volatile;
    public final String d;
    public final b45 e;
    public final b45 f;
    public final sk9 h;
    private volatile long parkedWorkersStack$volatile;

    public vz2(int i, long j, String str, int i2) {
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = str;
        if (i >= 1) {
            if (i2 >= i) {
                if (i2 <= 2097150) {
                    if (j > 0) {
                        this.e = new ni6();
                        this.f = new ni6();
                        this.h = new sk9((i + 1) << 1);
                        this.controlState$volatile = i << 42;
                        this._isTerminated$volatile = 0;
                        return;
                    }
                    dma.i(er8.n(j, "Idle worker keep alive time ", " must be positive"));
                    throw null;
                }
                dma.i(xg4.n(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
                throw null;
            }
            dma.i(f10.h(i2, i, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        dma.i(xg4.n(i, "Core pool size ", " should be at least 1"));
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
                tz2 tz2Var = new tz2(this, i3);
                this.h.c(i3, tz2Var);
                if (i3 == ((int) (atomicLongFieldUpdater.incrementAndGet(this) & 2097151))) {
                    int i4 = i2 + 1;
                    tz2Var.start();
                    return i4;
                }
                throw new IllegalArgumentException("Failed requirement.");
            }
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public final void b(Runnable runnable, boolean z) {
        mrb prbVar;
        long j;
        tz2 tz2Var;
        boolean a;
        uz2 uz2Var;
        qrb.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof mrb) {
            prbVar = (mrb) runnable;
            prbVar.a = nanoTime;
            prbVar.b = z;
        } else {
            prbVar = new prb(nanoTime, z, runnable);
        }
        boolean z2 = prbVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        if (z2) {
            j = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof tz2) {
            tz2Var = (tz2) currentThread;
        } else {
            tz2Var = null;
        }
        if (tz2Var == null || tz2Var.n != this) {
            tz2Var = null;
        }
        if (tz2Var != null && (uz2Var = tz2Var.c) != uz2.e && (prbVar.b || uz2Var != uz2.b)) {
            tz2Var.h = true;
            sbd sbdVar = tz2Var.a;
            sbdVar.getClass();
            prbVar = (mrb) wx.a(sbd.f, sbdVar, prbVar);
            if (prbVar != null) {
                AtomicReferenceArray atomicReferenceArray = sbdVar.a;
                if (sbdVar.a() != 127) {
                    if (prbVar.b) {
                        sbd.c.incrementAndGet(sbdVar);
                    }
                    int intVolatile = wx.a.getIntVolatile(sbdVar, sbd.g) & 127;
                    while (atomicReferenceArray.get(intVolatile) != null) {
                        Thread.yield();
                    }
                    atomicReferenceArray.lazySet(intVolatile, prbVar);
                    sbd.b.incrementAndGet(sbdVar);
                }
            }
            prbVar = null;
        }
        if (prbVar != null) {
            if (prbVar.b) {
                a = this.f.a(prbVar);
            } else {
                a = this.e.a(prbVar);
            }
            if (!a) {
                throw new RejectedExecutionException(f10.k(new StringBuilder(), this.d, " was terminated"));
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

    public final void c(tz2 tz2Var, int i, int i2) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = tz2Var.c();
                    while (true) {
                        if (c == w) {
                            i3 = -1;
                            break;
                        } else if (c == null) {
                            i3 = 0;
                            break;
                        } else {
                            tz2 tz2Var2 = (tz2) c;
                            int b = tz2Var2.b();
                            if (b != 0) {
                                i3 = b;
                                break;
                            }
                            c = tz2Var2.c();
                        }
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                vz2 vz2Var = this;
                if (atomicLongFieldUpdater.compareAndSet(vz2Var, j, j2 | i3)) {
                    return;
                }
                this = vz2Var;
            }
        }
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz2.close():void");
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
        vz2 vz2Var;
        xu5 xu5Var;
        int i;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = n;
            long j = atomicLongFieldUpdater.get(this);
            tz2 tz2Var = (tz2) this.h.b((int) (2097151 & j));
            if (tz2Var == null) {
                tz2Var = null;
                vz2Var = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = tz2Var.c();
                while (true) {
                    xu5Var = w;
                    if (c == xu5Var) {
                        i = -1;
                        break;
                    } else if (c == null) {
                        i = 0;
                        break;
                    } else {
                        tz2 tz2Var2 = (tz2) c;
                        i = tz2Var2.b();
                        if (i != 0) {
                            break;
                        }
                        c = tz2Var2.c();
                        atomicLongFieldUpdater = atomicLongFieldUpdater;
                        this = this;
                    }
                }
                if (i >= 0) {
                    vz2 vz2Var2 = this;
                    boolean compareAndSet = atomicLongFieldUpdater.compareAndSet(vz2Var2, j, j2 | i);
                    vz2Var = vz2Var2;
                    if (compareAndSet) {
                        tz2Var.g(xu5Var);
                    }
                    this = vz2Var;
                } else {
                    continue;
                }
            }
            if (tz2Var == null) {
                return false;
            }
            if (tz2.r.compareAndSet(tz2Var, -1, 0)) {
                LockSupport.unpark(tz2Var);
                return true;
            }
            this = vz2Var;
        }
    }

    @Override
    public final void execute(Runnable runnable) {
        b(runnable, false);
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        sk9 sk9Var = this.h;
        int a = sk9Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            tz2 tz2Var = (tz2) sk9Var.b(i6);
            if (tz2Var != null) {
                sbd sbdVar = tz2Var.a;
                sbdVar.getClass();
                Object objectVolatile = wx.a.getObjectVolatile(sbdVar, sbd.f);
                int a2 = sbdVar.a();
                if (objectVolatile != null) {
                    a2++;
                }
                int ordinal = tz2Var.c.ordinal();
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
        sb4.append(pb3.a(this));
        sb4.append("[Pool Size {core = ");
        int i7 = this.a;
        sb4.append(i7);
        sb4.append(", max = ");
        gu2.v(sb4, this.b, "}, Worker States {CPU = ", i, ", blocking = ");
        gu2.v(sb4, i2, ", parked = ", i3, ", dormant = ");
        gu2.v(sb4, i4, ", terminated = ", i5, "}, running workers queues = ");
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
