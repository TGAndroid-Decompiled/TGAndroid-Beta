package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import sun.misc.Unsafe;
public final class yz2 extends Thread {
    public static final AtomicIntegerFieldUpdater r = AtomicIntegerFieldUpdater.newUpdater(yz2.class, "workerCtl$volatile");
    public static final long s = cy.a.objectFieldOffset(yz2.class.getDeclaredField("workerCtl$volatile"));
    public final lcd a;
    public final sg9 b;
    public zz2 c;
    public long d;
    public long e;
    public int f;
    public boolean h;
    private volatile int indexInArray;
    public final a03 n;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl$volatile;

    public yz2(a03 a03Var, int i) {
        this.n = a03Var;
        setDaemon(true);
        setContextClassLoader(a03.class.getClassLoader());
        this.a = new lcd();
        this.b = new Object();
        this.c = zz2.d;
        this.nextParkedWorker = a03.w;
        int nanoTime = (int) System.nanoTime();
        this.f = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final hsb a(boolean z) {
        hsb e;
        hsb e2;
        long j;
        Unsafe unsafe;
        Unsafe unsafe2;
        zz2 zz2Var = this.c;
        a03 a03Var = this.n;
        hsb hsbVar = null;
        boolean z2 = true;
        lcd lcdVar = this.a;
        zz2 zz2Var2 = zz2.a;
        if (zz2Var != zz2Var2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = a03.r;
            do {
                j = atomicLongFieldUpdater.get(a03Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    lcdVar.getClass();
                    long j2 = lcd.f;
                    loop1: while (true) {
                        unsafe = cy.a;
                        hsb hsbVar2 = (hsb) unsafe.getObjectVolatile(lcdVar, j2);
                        if (hsbVar2 == null || !hsbVar2.b) {
                            break;
                        }
                        do {
                            unsafe2 = cy.a;
                            if (unsafe2.compareAndSwapObject(lcdVar, lcd.f, hsbVar2, (Object) null)) {
                                hsbVar = hsbVar2;
                                break loop1;
                            }
                        } while (unsafe2.getObjectVolatile(lcdVar, j2) == hsbVar2);
                    }
                    int intVolatile = unsafe.getIntVolatile(lcdVar, lcd.e);
                    int intVolatile2 = unsafe.getIntVolatile(lcdVar, lcd.g);
                    while (true) {
                        if (intVolatile != intVolatile2 && cy.a.getIntVolatile(lcdVar, lcd.d) != 0) {
                            intVolatile2--;
                            hsb c = lcdVar.c(intVolatile2, true);
                            if (c != null) {
                                hsbVar = c;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (hsbVar == null) {
                        hsb hsbVar3 = (hsb) a03Var.f.d();
                        if (hsbVar3 == null) {
                            return i(1);
                        }
                        return hsbVar3;
                    }
                    return hsbVar;
                }
            } while (!a03.r.compareAndSet(a03Var, j, j - 4398046511104L));
            this.c = zz2Var2;
        }
        if (z) {
            if (d(a03Var.a << 1) != 0) {
                z2 = false;
            }
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            lcdVar.getClass();
            hsb hsbVar4 = (hsb) cy.a(lcd.f, lcdVar, null);
            if (hsbVar4 == null) {
                hsbVar4 = lcdVar.b();
            }
            if (hsbVar4 != null) {
                return hsbVar4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            hsb e3 = e();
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

    public final hsb e() {
        int d = d(2);
        a03 a03Var = this.n;
        g55 g55Var = a03Var.f;
        g55 g55Var2 = a03Var.e;
        if (d == 0) {
            hsb hsbVar = (hsb) g55Var2.d();
            if (hsbVar != null) {
                return hsbVar;
            }
            return (hsb) g55Var.d();
        }
        hsb hsbVar2 = (hsb) g55Var.d();
        if (hsbVar2 != null) {
            return hsbVar2;
        }
        return (hsb) g55Var2.d();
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

    public final boolean h(zz2 zz2Var) {
        boolean z;
        zz2 zz2Var2 = this.c;
        if (zz2Var2 == zz2.a) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            a03.r.addAndGet(this.n, 4398046511104L);
        }
        if (zz2Var2 != zz2Var) {
            this.c = zz2Var;
        }
        return z;
    }

    public final hsb i(int i) {
        int i2;
        long j;
        boolean z;
        hsb hsbVar;
        long j2;
        long j3;
        int i3;
        Unsafe unsafe;
        int i4 = i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = a03.r;
        a03 a03Var = this.n;
        int i5 = (int) (atomicLongFieldUpdater.get(a03Var) & 2097151);
        hsb hsbVar2 = null;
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
            yz2 yz2Var = (yz2) a03Var.h.b(d);
            if (yz2Var != null && yz2Var != this) {
                lcd lcdVar = yz2Var.a;
                if (i4 == 3) {
                    hsbVar = lcdVar.b();
                    i2 = i5;
                    j = 0;
                } else {
                    lcdVar.getClass();
                    Unsafe unsafe2 = cy.a;
                    int intVolatile = unsafe2.getIntVolatile(lcdVar, lcd.e);
                    j = 0;
                    int intVolatile2 = unsafe2.getIntVolatile(lcdVar, lcd.g);
                    if (i4 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    while (true) {
                        if (intVolatile != intVolatile2) {
                            if (z) {
                                i2 = i5;
                                if (cy.a.getIntVolatile(lcdVar, lcd.d) == 0) {
                                    break;
                                }
                            } else {
                                i2 = i5;
                            }
                            int i7 = intVolatile + 1;
                            hsb c = lcdVar.c(intVolatile, z);
                            if (c == null) {
                                intVolatile = i7;
                                i5 = i2;
                            } else {
                                hsbVar = c;
                                break;
                            }
                        } else {
                            i2 = i5;
                            break;
                        }
                    }
                    hsbVar = hsbVar2;
                }
                sg9 sg9Var = this.b;
                if (hsbVar != null) {
                    sg9Var.a = hsbVar;
                    j3 = -1;
                    j2 = -1;
                } else {
                    j2 = -1;
                    long j5 = lcd.f;
                    while (true) {
                        hsb hsbVar3 = (hsb) cy.a.getObjectVolatile(lcdVar, j5);
                        if (hsbVar3 == null) {
                            break;
                        }
                        if (hsbVar3.b) {
                            i3 = 1;
                        } else {
                            i3 = 2;
                        }
                        if ((i3 & i) == 0) {
                            break;
                        }
                        lsb.f.getClass();
                        lcd lcdVar2 = lcdVar;
                        long nanoTime = System.nanoTime() - hsbVar3.a;
                        long j6 = lsb.b;
                        if (nanoTime < j6) {
                            j3 = j6 - nanoTime;
                            break;
                        }
                        do {
                            unsafe = cy.a;
                            if (unsafe.compareAndSwapObject(lcdVar2, lcd.f, hsbVar3, (Object) null)) {
                                sg9Var.a = hsbVar3;
                                j3 = -1;
                                break;
                            }
                        } while (unsafe.getObjectVolatile(lcdVar2, j5) == hsbVar3);
                        lcdVar = lcdVar2;
                    }
                    j3 = -2;
                }
                if (j3 == j2) {
                    hsb hsbVar4 = (hsb) sg9Var.a;
                    sg9Var.a = null;
                    return hsbVar4;
                } else if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            } else {
                i2 = i5;
            }
            i6++;
            i4 = i;
            i5 = i2;
            hsbVar2 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.e = j4;
        return null;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz2.run():void");
    }
}
