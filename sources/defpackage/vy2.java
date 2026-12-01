package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class vy2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(vy2.class, "workerCtl$volatile");
    public static final long s = dx.a.objectFieldOffset(vy2.class.getDeclaredField("workerCtl$volatile"));
    public final y8d a;
    public final id9 b;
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
        this.a = new y8d();
        this.b = new Object();
        this.c = wy2.d;
        this.nextParkedWorker = xy2.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final yob a(boolean z) {
        yob e;
        yob e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        wy2 wy2Var = this.c;
        xy2 xy2Var = this.n;
        yob yobVar = null;
        boolean z2 = true;
        y8d y8dVar = this.a;
        wy2 wy2Var2 = wy2.a;
        if (wy2Var != wy2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = xy2.r;
            do {
                j = atomicLongFieldUpdater.get(xy2Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    y8dVar.getClass();
                    long j2 = y8d.f;
                    loop1: while (true) {
                        unsafe = dx.a;
                        yob yobVar2 = (yob) unsafe.getObjectVolatile(y8dVar, j2);
                        if (yobVar2 == null || !yobVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = dx.a;
                            if (unsafe2.compareAndSwapObject(y8dVar, y8d.f, yobVar2, (Object) null)) {
                                yobVar = yobVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(y8dVar, j2) == yobVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(y8dVar, y8d.e);
                    int intVolatile2 = unsafe.getIntVolatile(y8dVar, y8d.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && dx.a.getIntVolatile(y8dVar, y8d.d) != 0) {
                            intVolatile2--;
                            yob c = y8dVar.c(intVolatile2, true);
                            if (c != null) {
                                yobVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (yobVar == null) {
                        yob yobVar3 = (yob) xy2Var.f.d();
                        if (yobVar3 == null) {
                            return i(1);
                        }
                        return yobVar3;
                    }
                    return yobVar;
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
            y8dVar.getClass();
            yob yobVar4 = (yob) dx.a(y8d.f, y8dVar, null);
            if (yobVar4 == null) {
                yobVar4 = y8dVar.b();
            }
            if (yobVar4 != null) {
                return yobVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            yob e3 = e();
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

    public final yob e() {
        int d = d(2);
        xy2 xy2Var = this.n;
        s25 s25Var = xy2Var.f;
        s25 s25Var2 = xy2Var.e;
        if (d == 0) {
            yob yobVar = (yob) s25Var2.d();
            if (yobVar != null) {
                return yobVar;
            }
            return (yob) s25Var.d();
        }
        yob yobVar2 = (yob) s25Var.d();
        if (yobVar2 != null) {
            return yobVar2;
        }
        return (yob) s25Var2.d();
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

    public final yob i(int i) {
        int i2;
        long j;
        boolean z;
        yob yobVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = xy2.r;
        xy2 xy2Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(xy2Var) & 2097151);
        yob yobVar2 = null;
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
                y8d y8dVar = vy2Var.a;
                if (i4 == 3) {
                    yobVar = y8dVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    y8dVar.getClass();
                    Unsafe unsafe2 = dx.a;
                    int intVolatile = unsafe2.getIntVolatile(y8dVar, y8d.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(y8dVar, y8d.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (dx.a.getIntVolatile(y8dVar, y8d.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            yob c = y8dVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                yobVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    yobVar = yobVar2;
                }
                id9 id9Var = this.b;
                if (yobVar != null) {
                    id9Var.a = yobVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = y8d.f;
                    while (true) {
                        yob yobVar3 = (yob) dx.a.getObjectVolatile(y8dVar, j5);
                        if (yobVar3 == null) {
                            break;
                        }
                        if (yobVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        cpb.f.getClass();
                        y8d y8dVar2 = y8dVar;
                        long nanoTime = System.nanoTime() - yobVar3.a;
                        long j6 = cpb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = dx.a;
                            if (unsafe.compareAndSwapObject(y8dVar2, y8d.f, yobVar3, (Object) null)) {
                                id9Var.a = yobVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(y8dVar2, j5) == yobVar3);
                        y8dVar = y8dVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    yob yobVar4 = (yob) id9Var.a;
                    id9Var.a = null;
                    return yobVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            yobVar2 = null;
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
