package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class zx2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(zx2.class, "workerCtl$volatile");
    public static final long s = jy.a.objectFieldOffset(zx2.class.getDeclaredField("workerCtl$volatile"));
    public final icg a;
    public final cd9 b;
    public ay2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final by2 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public zx2(by2 by2Var, int i) {
        this.n = by2Var;
        setDaemon(true);
        setContextClassLoader(by2.class.getClassLoader());
        this.a = new icg();
        this.b = new Object();
        this.c = ay2.d;
        this.nextParkedWorker = by2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final vqe a(boolean z) {
        vqe e;
        vqe e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        ay2 ay2Var = this.c;
        by2 by2Var = this.n;
        vqe vqeVar = null;
        boolean z2 = true;
        icg icgVar = this.a;
        ay2 ay2Var2 = ay2.a;
        if (ay2Var != ay2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = by2.r;
            do {
                j = atomicLongFieldUpdater.get(by2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    icgVar.getClass();
                    long j2 = icg.f;
                    loop1: while (true) {
                        unsafe = jy.a;
                        vqe vqeVar2 = (vqe) unsafe.getObjectVolatile(icgVar, j2);
                        if (vqeVar2 == null || !vqeVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = jy.a;
                            if (unsafe2.compareAndSwapObject(icgVar, icg.f, vqeVar2, (Object) null)) {
                                vqeVar = vqeVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(icgVar, j2) == vqeVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(icgVar, icg.e);
                    int intVolatile2 = unsafe.getIntVolatile(icgVar, icg.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && jy.a.getIntVolatile(icgVar, icg.d) != 0) {
                            intVolatile2--;
                            vqe c = icgVar.c(intVolatile2, true);
                            if (c != null) {
                                vqeVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (vqeVar == null) {
                        vqe vqeVar3 = (vqe) by2Var.f.d();
                        if (vqeVar3 == null) {
                            return i(1);
                        }
                        return vqeVar3;
                    }
                    return vqeVar;
                }
            } while (!by2.r.compareAndSet(by2Var, j, j - 4398046511104L));
            this.c = ay2Var2;
        }
        if (z) {
            if (d(by2Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            icgVar.getClass();
            vqe vqeVar4 = (vqe) jy.a(icg.f, icgVar, null);
            if (vqeVar4 == null) {
                vqeVar4 = icgVar.b();
            }
            if (vqeVar4 != null) {
                return vqeVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            vqe e3 = e();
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

    public final vqe e() {
        int d = d(2);
        by2 by2Var = this.n;
        v45 v45Var = by2Var.f;
        v45 v45Var2 = by2Var.e;
        if (d == 0) {
            vqe vqeVar = (vqe) v45Var2.d();
            if (vqeVar != null) {
                return vqeVar;
            }
            return (vqe) v45Var.d();
        }
        vqe vqeVar2 = (vqe) v45Var.d();
        if (vqeVar2 != null) {
            return vqeVar2;
        }
        return (vqe) v45Var2.d();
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

    public final boolean h(ay2 ay2Var) {
        boolean z;
        ay2 ay2Var2 = this.c;
        if (ay2Var2 == ay2.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            by2.r.addAndGet(this.n, 4398046511104L);
        }
        if (ay2Var2 != ay2Var) {
            this.c = ay2Var;
        }
        return z;
    }

    public final vqe i(int i) {
        int i2;
        long j;
        boolean z;
        vqe vqeVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = by2.r;
        by2 by2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(by2Var) & 2097151);
        vqe vqeVar2 = null;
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
            zx2 zx2Var = (zx2) by2Var.h.b(d);
            if (zx2Var != null && zx2Var != this) {
                icg icgVar = zx2Var.a;
                if (i4 == 3) {
                    vqeVar = icgVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    icgVar.getClass();
                    Unsafe unsafe2 = jy.a;
                    int intVolatile = unsafe2.getIntVolatile(icgVar, icg.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(icgVar, icg.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (jy.a.getIntVolatile(icgVar, icg.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            vqe c = icgVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                vqeVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    vqeVar = vqeVar2;
                }
                cd9 cd9Var = this.b;
                if (vqeVar != null) {
                    cd9Var.a = vqeVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = icg.f;
                    while (true) {
                        vqe vqeVar3 = (vqe) jy.a.getObjectVolatile(icgVar, j5);
                        if (vqeVar3 == null) {
                            break;
                        }
                        if (vqeVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        zqe.f.getClass();
                        icg icgVar2 = icgVar;
                        long nanoTime = System.nanoTime() - vqeVar3.a;
                        long j6 = zqe.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = jy.a;
                            if (unsafe.compareAndSwapObject(icgVar2, icg.f, vqeVar3, (Object) null)) {
                                cd9Var.a = vqeVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(icgVar2, j5) == vqeVar3);
                        icgVar = icgVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    vqe vqeVar4 = (vqe) cd9Var.a;
                    cd9Var.a = null;
                    return vqeVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            vqeVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zx2.run():void");
    }
}
