package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;
import sun.misc.Unsafe;
public final class yh6 {
    public static final xt2 e;
    public static final long f;
    public static final long g;
    private volatile Object _next$volatile;
    private volatile long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final AtomicReferenceArray d;

    static {
        Unsafe unsafe = jy.a;
        f = unsafe.objectFieldOffset(yh6.class.getDeclaredField("_next$volatile"));
        g = unsafe.objectFieldOffset(yh6.class.getDeclaredField("_state$volatile"));
        e = new xt2("REMOVE_FROZEN", (byte) 4);
    }

    public yh6(int i, boolean z) {
        this.a = i;
        this.b = z;
        int i2 = i - 1;
        this.c = i2;
        this.d = new AtomicReferenceArray(i);
        if (i2 <= 1073741823) {
            if ((i & i2) == 0) {
                return;
            }
            une.b("Check failed.");
            throw null;
        }
        une.b("Check failed.");
        throw null;
    }

    public final int a(Runnable runnable) {
        yh6 yh6Var = this;
        while (true) {
            Unsafe unsafe = jy.a;
            long j = g;
            long longVolatile = unsafe.getLongVolatile(yh6Var, j);
            if ((3458764513820540928L & longVolatile) != 0) {
                if ((longVolatile & 2305843009213693952L) != 0) {
                    return 2;
                }
                return 1;
            }
            int i = (int) (1073741823 & longVolatile);
            int i2 = (int) ((1152921503533105152L & longVolatile) >> 30);
            int i3 = yh6Var.c;
            if (((i2 + 2) & i3) != (i & i3)) {
                boolean z = yh6Var.b;
                AtomicReferenceArray atomicReferenceArray = yh6Var.d;
                if (!z && atomicReferenceArray.get(i2 & i3) != null) {
                    int i4 = yh6Var.a;
                    if (i4 < 1024 || ((i2 - i) & 1073741823) > (i4 >> 1)) {
                        return 1;
                    }
                } else {
                    if (unsafe.compareAndSwapLong(yh6Var, g, longVolatile, ((-1152921503533105153L) & longVolatile) | (((i2 + 1) & 1073741823) << 30))) {
                        atomicReferenceArray.set(i3 & i2, runnable);
                        yh6 yh6Var2 = this;
                        while ((jy.a.getLongVolatile(yh6Var2, j) & 1152921504606846976L) != 0) {
                            yh6Var2 = yh6Var2.c();
                            AtomicReferenceArray atomicReferenceArray2 = yh6Var2.d;
                            int i5 = yh6Var2.c & i2;
                            Object obj = atomicReferenceArray2.get(i5);
                            if ((obj instanceof xh6) && ((xh6) obj).a == i2) {
                                atomicReferenceArray2.set(i5, runnable);
                                continue;
                            } else {
                                yh6Var2 = null;
                                continue;
                            }
                            if (yh6Var2 == null) {
                                return 0;
                            }
                        }
                        return 0;
                    }
                    yh6Var = this;
                }
            } else {
                return 1;
            }
        }
    }

    public final boolean b() {
        while (true) {
            long longVolatile = jy.a.getLongVolatile(this, g);
            if ((longVolatile & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & longVolatile) != 0) {
                return false;
            }
            yh6 yh6Var = this;
            if (jy.a.compareAndSwapLong(yh6Var, g, longVolatile, longVolatile | 2305843009213693952L)) {
                return true;
            }
            this = yh6Var;
        }
    }

    public final yh6 c() {
        long j;
        Unsafe unsafe;
        while (true) {
            Unsafe unsafe2 = jy.a;
            long j2 = g;
            long longVolatile = unsafe2.getLongVolatile(this, j2);
            if ((longVolatile & 1152921504606846976L) != 0) {
                j = longVolatile;
                break;
            }
            j = 1152921504606846976L | longVolatile;
            if (unsafe2.compareAndSwapLong(this, j2, longVolatile, j)) {
                break;
            }
        }
        while (true) {
            Unsafe unsafe3 = jy.a;
            long j3 = f;
            yh6 yh6Var = (yh6) unsafe3.getObjectVolatile(this, j3);
            if (yh6Var != null) {
                return yh6Var;
            }
            yh6 yh6Var2 = new yh6(this.a << 1, this.b);
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i3 = this.c;
                int i4 = i & i3;
                if (i4 == (i3 & i2)) {
                    break;
                }
                Object obj = this.d.get(i4);
                if (obj == null) {
                    obj = new xh6(i);
                }
                yh6Var2.d.set(yh6Var2.c & i, obj);
                i++;
            }
            jy.a.putLongVolatile(yh6Var2, g, j & (-1152921504606846977L));
            do {
                unsafe = jy.a;
                if (!unsafe.compareAndSwapObject(this, f, (Object) null, yh6Var2)) {
                }
            } while (unsafe.getObjectVolatile(this, j3) == null);
        }
    }

    public final java.lang.Object d() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh6.d():java.lang.Object");
    }
}
