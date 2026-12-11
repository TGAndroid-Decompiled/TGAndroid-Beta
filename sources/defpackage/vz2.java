package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class vz2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(vz2.class, "workerCtl$volatile");
    public static final long s = ay.a.objectFieldOffset(vz2.class.getDeclaredField("workerCtl$volatile"));
    public final dcd a;
    public final jg9 b;
    public wz2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final xz2 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public vz2(xz2 xz2Var, int i) {
        this.n = xz2Var;
        setDaemon(true);
        setContextClassLoader(xz2.class.getClassLoader());
        this.a = new dcd();
        this.b = new Object();
        this.c = wz2.d;
        this.nextParkedWorker = xz2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final dsb a(boolean z) {
        dsb e;
        dsb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        wz2 wz2Var = this.c;
        xz2 xz2Var = this.n;
        dsb dsbVar = null;
        boolean z2 = true;
        dcd dcdVar = this.a;
        wz2 wz2Var2 = wz2.a;
        if (wz2Var != wz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = xz2.r;
            do {
                j = atomicLongFieldUpdater.get(xz2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    dcdVar.getClass();
                    long j2 = dcd.f;
                    loop1: while (true) {
                        unsafe = ay.a;
                        dsb dsbVar2 = (dsb) unsafe.getObjectVolatile(dcdVar, j2);
                        if (dsbVar2 == null || !dsbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = ay.a;
                            if (unsafe2.compareAndSwapObject(dcdVar, dcd.f, dsbVar2, (Object) null)) {
                                dsbVar = dsbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(dcdVar, j2) == dsbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(dcdVar, dcd.e);
                    int intVolatile2 = unsafe.getIntVolatile(dcdVar, dcd.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && ay.a.getIntVolatile(dcdVar, dcd.d) != 0) {
                            intVolatile2--;
                            dsb c = dcdVar.c(intVolatile2, true);
                            if (c != null) {
                                dsbVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (dsbVar == null) {
                        dsb dsbVar3 = (dsb) xz2Var.f.d();
                        if (dsbVar3 == null) {
                            return i(1);
                        }
                        return dsbVar3;
                    }
                    return dsbVar;
                }
            } while (!xz2.r.compareAndSet(xz2Var, j, j - 4398046511104L));
            this.c = wz2Var2;
        }
        if (z) {
            if (d(xz2Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            dcdVar.getClass();
            dsb dsbVar4 = (dsb) ay.a(dcd.f, dcdVar, null);
            if (dsbVar4 == null) {
                dsbVar4 = dcdVar.b();
            }
            if (dsbVar4 != null) {
                return dsbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            dsb e3 = e();
            if (e3 != null) {
                return e3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.f;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.f = i5;
        int i6 = i - 1;
        if ((i6 & i) == 0) {
            return i5 & i6;
        }
        return (i5 & Integer.MAX_VALUE) % i;
    }

    public final dsb e() {
        int d = d(2);
        xz2 xz2Var = this.n;
        g55 g55Var = xz2Var.f;
        g55 g55Var2 = xz2Var.e;
        if (d == 0) {
            dsb dsbVar = (dsb) g55Var2.d();
            if (dsbVar != null) {
                return dsbVar;
            }
            return (dsb) g55Var.d();
        }
        dsb dsbVar2 = (dsb) g55Var.d();
        if (dsbVar2 != null) {
            return dsbVar2;
        }
        return (dsb) g55Var2.d();
    }

    public final void f(int i) {
        String valueOf;
        StringBuilder sb = new StringBuilder();
        sb.append(this.n.d);
        sb.append("-worker-");
        if (i == 0) {
            valueOf = "TERMINATED";
        } else {
            valueOf = String.valueOf(i);
        }
        sb.append(valueOf);
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(wz2 wz2Var) {
        boolean z;
        wz2 wz2Var2 = this.c;
        if (wz2Var2 == wz2.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            xz2.r.addAndGet(this.n, 4398046511104L);
        }
        if (wz2Var2 != wz2Var) {
            this.c = wz2Var;
        }
        return z;
    }

    public final dsb i(int i) {
        int i2;
        long j;
        boolean z;
        dsb dsbVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = xz2.r;
        xz2 xz2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(xz2Var) & 2097151);
        dsb dsbVar2 = null;
        if (i5 < 2) {
            return null;
        }
        int d = d(i5);
        int i6 = 0;
        long j4 = Long.MAX_VALUE;
        while (i6 < i5) {
            d++;
            if (d > i5) {
                d = 1;
            }
            vz2 vz2Var = (vz2) xz2Var.h.b(d);
            if (vz2Var != null && vz2Var != this) {
                dcd dcdVar = vz2Var.a;
                if (i4 == 3) {
                    dsbVar = dcdVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    dcdVar.getClass();
                    Unsafe unsafe2 = ay.a;
                    int intVolatile = unsafe2.getIntVolatile(dcdVar, dcd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(dcdVar, dcd.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (ay.a.getIntVolatile(dcdVar, dcd.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            dsb c = dcdVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                dsbVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    dsbVar = dsbVar2;
                }
                jg9 jg9Var = this.b;
                if (dsbVar != null) {
                    jg9Var.a = dsbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = dcd.f;
                    while (true) {
                        dsb dsbVar3 = (dsb) ay.a.getObjectVolatile(dcdVar, j5);
                        if (dsbVar3 == null) {
                            break;
                        }
                        if (dsbVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        hsb.f.getClass();
                        dcd dcdVar2 = dcdVar;
                        long nanoTime = System.nanoTime() - dsbVar3.a;
                        long j6 = hsb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = ay.a;
                            if (unsafe.compareAndSwapObject(dcdVar2, dcd.f, dsbVar3, (Object) null)) {
                                jg9Var.a = dsbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(dcdVar2, j5) == dsbVar3);
                        dcdVar = dcdVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    dsb dsbVar4 = (dsb) jg9Var.a;
                    jg9Var.a = null;
                    return dsbVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            dsbVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vz2.run():void");
    }
}
