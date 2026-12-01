package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class vy2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(vy2.class, "workerCtl$volatile");
    public static final long s = dx.a.objectFieldOffset(vy2.class.getDeclaredField("workerCtl$volatile"));
    public final z8d a;
    public final jd9 b;
    public wy2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final xy2 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public vy2(xy2 xy2Var, int i) {
        this.n = xy2Var;
        setDaemon(true);
        setContextClassLoader(xy2.class.getClassLoader());
        this.a = new z8d();
        this.b = new Object();
        this.c = wy2.d;
        this.nextParkedWorker = xy2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final zob a(boolean z) {
        zob e;
        zob e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        wy2 wy2Var = this.c;
        xy2 xy2Var = this.n;
        zob zobVar = null;
        boolean z2 = true;
        z8d z8dVar = this.a;
        wy2 wy2Var2 = wy2.a;
        if (wy2Var != wy2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = xy2.r;
            do {
                j = atomicLongFieldUpdater.get(xy2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    z8dVar.getClass();
                    long j2 = z8d.f;
                    loop1: while (true) {
                        unsafe = dx.a;
                        zob zobVar2 = (zob) unsafe.getObjectVolatile(z8dVar, j2);
                        if (zobVar2 == null || !zobVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = dx.a;
                            if (unsafe2.compareAndSwapObject(z8dVar, z8d.f, zobVar2, (Object) null)) {
                                zobVar = zobVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(z8dVar, j2) == zobVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(z8dVar, z8d.e);
                    int intVolatile2 = unsafe.getIntVolatile(z8dVar, z8d.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && dx.a.getIntVolatile(z8dVar, z8d.d) != 0) {
                            intVolatile2--;
                            zob c = z8dVar.c(intVolatile2, true);
                            if (c != null) {
                                zobVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (zobVar == null) {
                        zob zobVar3 = (zob) xy2Var.f.d();
                        if (zobVar3 == null) {
                            return i(1);
                        }
                        return zobVar3;
                    }
                    return zobVar;
                }
            } while (!xy2.r.compareAndSet(xy2Var, j, j - 4398046511104L));
            this.c = wy2Var2;
        }
        if (z) {
            if (d(xy2Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            z8dVar.getClass();
            zob zobVar4 = (zob) dx.a(z8d.f, z8dVar, null);
            if (zobVar4 == null) {
                zobVar4 = z8dVar.b();
            }
            if (zobVar4 != null) {
                return zobVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            zob e3 = e();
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

    public final zob e() {
        int d = d(2);
        xy2 xy2Var = this.n;
        r25 r25Var = xy2Var.f;
        r25 r25Var2 = xy2Var.e;
        if (d == 0) {
            zob zobVar = (zob) r25Var2.d();
            if (zobVar != null) {
                return zobVar;
            }
            return (zob) r25Var.d();
        }
        zob zobVar2 = (zob) r25Var.d();
        if (zobVar2 != null) {
            return zobVar2;
        }
        return (zob) r25Var2.d();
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

    public final boolean h(wy2 wy2Var) {
        boolean z;
        wy2 wy2Var2 = this.c;
        if (wy2Var2 == wy2.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            xy2.r.addAndGet(this.n, 4398046511104L);
        }
        if (wy2Var2 != wy2Var) {
            this.c = wy2Var;
        }
        return z;
    }

    public final zob i(int i) {
        int i2;
        long j;
        boolean z;
        zob zobVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = xy2.r;
        xy2 xy2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(xy2Var) & 2097151);
        zob zobVar2 = null;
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
            vy2 vy2Var = (vy2) xy2Var.h.b(d);
            if (vy2Var != null && vy2Var != this) {
                z8d z8dVar = vy2Var.a;
                if (i4 == 3) {
                    zobVar = z8dVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    z8dVar.getClass();
                    Unsafe unsafe2 = dx.a;
                    int intVolatile = unsafe2.getIntVolatile(z8dVar, z8d.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(z8dVar, z8d.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (dx.a.getIntVolatile(z8dVar, z8d.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            zob c = z8dVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                zobVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    zobVar = zobVar2;
                }
                jd9 jd9Var = this.b;
                if (zobVar != null) {
                    jd9Var.a = zobVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = z8d.f;
                    while (true) {
                        zob zobVar3 = (zob) dx.a.getObjectVolatile(z8dVar, j5);
                        if (zobVar3 == null) {
                            break;
                        }
                        if (zobVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        dpb.f.getClass();
                        z8d z8dVar2 = z8dVar;
                        long nanoTime = System.nanoTime() - zobVar3.a;
                        long j6 = dpb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = dx.a;
                            if (unsafe.compareAndSwapObject(z8dVar2, z8d.f, zobVar3, (Object) null)) {
                                jd9Var.a = zobVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(z8dVar2, j5) == zobVar3);
                        z8dVar = z8dVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    zob zobVar4 = (zob) jd9Var.a;
                    jd9Var.a = null;
                    return zobVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            zobVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vy2.run():void");
    }
}
