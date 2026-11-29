package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class xy2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(xy2.class, "workerCtl$volatile");
    public static final long s = fy.a.objectFieldOffset(xy2.class.getDeclaredField("workerCtl$volatile"));
    public final p6d a;
    public final hb9 b;
    public yy2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final zy2 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public xy2(zy2 zy2Var, int i) {
        this.n = zy2Var;
        setDaemon(true);
        setContextClassLoader(zy2.class.getClassLoader());
        this.a = new p6d();
        this.b = new Object();
        this.c = yy2.d;
        this.nextParkedWorker = zy2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final wmb a(boolean z) {
        wmb e;
        wmb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        yy2 yy2Var = this.c;
        zy2 zy2Var = this.n;
        wmb wmbVar = null;
        boolean z2 = true;
        p6d p6dVar = this.a;
        yy2 yy2Var2 = yy2.a;
        if (yy2Var != yy2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = zy2.r;
            do {
                j = atomicLongFieldUpdater.get(zy2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    p6dVar.getClass();
                    long j2 = p6d.f;
                    loop1: while (true) {
                        unsafe = fy.a;
                        wmb wmbVar2 = (wmb) unsafe.getObjectVolatile(p6dVar, j2);
                        if (wmbVar2 == null || !wmbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = fy.a;
                            if (unsafe2.compareAndSwapObject(p6dVar, p6d.f, wmbVar2, (Object) null)) {
                                wmbVar = wmbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(p6dVar, j2) == wmbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(p6dVar, p6d.e);
                    int intVolatile2 = unsafe.getIntVolatile(p6dVar, p6d.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && fy.a.getIntVolatile(p6dVar, p6d.d) != 0) {
                            intVolatile2--;
                            wmb c = p6dVar.c(intVolatile2, true);
                            if (c != null) {
                                wmbVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (wmbVar == null) {
                        wmb wmbVar3 = (wmb) zy2Var.f.d();
                        if (wmbVar3 == null) {
                            return i(1);
                        }
                        return wmbVar3;
                    }
                    return wmbVar;
                }
            } while (!zy2.r.compareAndSet(zy2Var, j, j - 4398046511104L));
            this.c = yy2Var2;
        }
        if (z) {
            if (d(zy2Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            p6dVar.getClass();
            wmb wmbVar4 = (wmb) fy.a(p6d.f, p6dVar, null);
            if (wmbVar4 == null) {
                wmbVar4 = p6dVar.b();
            }
            if (wmbVar4 != null) {
                return wmbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            wmb e3 = e();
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

    public final wmb e() {
        int d = d(2);
        zy2 zy2Var = this.n;
        v15 v15Var = zy2Var.f;
        v15 v15Var2 = zy2Var.e;
        if (d == 0) {
            wmb wmbVar = (wmb) v15Var2.d();
            if (wmbVar != null) {
                return wmbVar;
            }
            return (wmb) v15Var.d();
        }
        wmb wmbVar2 = (wmb) v15Var.d();
        if (wmbVar2 != null) {
            return wmbVar2;
        }
        return (wmb) v15Var2.d();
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

    public final boolean h(yy2 yy2Var) {
        boolean z;
        yy2 yy2Var2 = this.c;
        if (yy2Var2 == yy2.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            zy2.r.addAndGet(this.n, 4398046511104L);
        }
        if (yy2Var2 != yy2Var) {
            this.c = yy2Var;
        }
        return z;
    }

    public final wmb i(int i) {
        int i2;
        long j;
        boolean z;
        wmb wmbVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = zy2.r;
        zy2 zy2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(zy2Var) & 2097151);
        wmb wmbVar2 = null;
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
            xy2 xy2Var = (xy2) zy2Var.h.b(d);
            if (xy2Var != null && xy2Var != this) {
                p6d p6dVar = xy2Var.a;
                if (i4 == 3) {
                    wmbVar = p6dVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    p6dVar.getClass();
                    Unsafe unsafe2 = fy.a;
                    int intVolatile = unsafe2.getIntVolatile(p6dVar, p6d.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(p6dVar, p6d.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (fy.a.getIntVolatile(p6dVar, p6d.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            wmb c = p6dVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                wmbVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    wmbVar = wmbVar2;
                }
                hb9 hb9Var = this.b;
                if (wmbVar != null) {
                    hb9Var.a = wmbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = p6d.f;
                    while (true) {
                        wmb wmbVar3 = (wmb) fy.a.getObjectVolatile(p6dVar, j5);
                        if (wmbVar3 == null) {
                            break;
                        }
                        if (wmbVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        anb.f.getClass();
                        p6d p6dVar2 = p6dVar;
                        long nanoTime = System.nanoTime() - wmbVar3.a;
                        long j6 = anb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = fy.a;
                            if (unsafe.compareAndSwapObject(p6dVar2, p6d.f, wmbVar3, (Object) null)) {
                                hb9Var.a = wmbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(p6dVar2, j5) == wmbVar3);
                        p6dVar = p6dVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    wmb wmbVar4 = (wmb) hb9Var.a;
                    hb9Var.a = null;
                    return wmbVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            wmbVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy2.run():void");
    }
}
