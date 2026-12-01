package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class vy2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(vy2.class, "workerCtl$volatile");
    public static final long s = dx.a.objectFieldOffset(vy2.class.getDeclaredField("workerCtl$volatile"));
    public final v8d a;
    public final fd9 b;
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
        this.a = new v8d();
        this.b = new Object();
        this.c = wy2.d;
        this.nextParkedWorker = xy2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final vob a(boolean z) {
        vob e;
        vob e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        wy2 wy2Var = this.c;
        xy2 xy2Var = this.n;
        vob vobVar = null;
        boolean z2 = true;
        v8d v8dVar = this.a;
        wy2 wy2Var2 = wy2.a;
        if (wy2Var != wy2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = xy2.r;
            do {
                j = atomicLongFieldUpdater.get(xy2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    v8dVar.getClass();
                    long j2 = v8d.f;
                    loop1: while (true) {
                        unsafe = dx.a;
                        vob vobVar2 = (vob) unsafe.getObjectVolatile(v8dVar, j2);
                        if (vobVar2 == null || !vobVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = dx.a;
                            if (unsafe2.compareAndSwapObject(v8dVar, v8d.f, vobVar2, (Object) null)) {
                                vobVar = vobVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(v8dVar, j2) == vobVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(v8dVar, v8d.e);
                    int intVolatile2 = unsafe.getIntVolatile(v8dVar, v8d.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && dx.a.getIntVolatile(v8dVar, v8d.d) != 0) {
                            intVolatile2--;
                            vob c = v8dVar.c(intVolatile2, true);
                            if (c != null) {
                                vobVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (vobVar == null) {
                        vob vobVar3 = (vob) xy2Var.f.d();
                        if (vobVar3 == null) {
                            return i(1);
                        }
                        return vobVar3;
                    }
                    return vobVar;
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
            v8dVar.getClass();
            vob vobVar4 = (vob) dx.a(v8d.f, v8dVar, null);
            if (vobVar4 == null) {
                vobVar4 = v8dVar.b();
            }
            if (vobVar4 != null) {
                return vobVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            vob e3 = e();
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

    public final vob e() {
        int d = d(2);
        xy2 xy2Var = this.n;
        r25 r25Var = xy2Var.f;
        r25 r25Var2 = xy2Var.e;
        if (d == 0) {
            vob vobVar = (vob) r25Var2.d();
            if (vobVar != null) {
                return vobVar;
            }
            return (vob) r25Var.d();
        }
        vob vobVar2 = (vob) r25Var.d();
        if (vobVar2 != null) {
            return vobVar2;
        }
        return (vob) r25Var2.d();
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

    public final vob i(int i) {
        int i2;
        long j;
        boolean z;
        vob vobVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = xy2.r;
        xy2 xy2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(xy2Var) & 2097151);
        vob vobVar2 = null;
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
                v8d v8dVar = vy2Var.a;
                if (i4 == 3) {
                    vobVar = v8dVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    v8dVar.getClass();
                    Unsafe unsafe2 = dx.a;
                    int intVolatile = unsafe2.getIntVolatile(v8dVar, v8d.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(v8dVar, v8d.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (dx.a.getIntVolatile(v8dVar, v8d.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            vob c = v8dVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                vobVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    vobVar = vobVar2;
                }
                fd9 fd9Var = this.b;
                if (vobVar != null) {
                    fd9Var.a = vobVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = v8d.f;
                    while (true) {
                        vob vobVar3 = (vob) dx.a.getObjectVolatile(v8dVar, j5);
                        if (vobVar3 == null) {
                            break;
                        }
                        if (vobVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        zob.f.getClass();
                        v8d v8dVar2 = v8dVar;
                        long nanoTime = System.nanoTime() - vobVar3.a;
                        long j6 = zob.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = dx.a;
                            if (unsafe.compareAndSwapObject(v8dVar2, v8d.f, vobVar3, (Object) null)) {
                                fd9Var.a = vobVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(v8dVar2, j5) == vobVar3);
                        v8dVar = v8dVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    vob vobVar4 = (vob) fd9Var.a;
                    fd9Var.a = null;
                    return vobVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            vobVar2 = null;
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
