package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class y2b implements jn4, st4, kn4 {
    public static final long e = ex.a.objectFieldOffset(y2b.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public z2b[] a;
    public int b;
    public int c;
    public int d;

    public y2b(Object obj) {
        this._state$volatile = obj;
    }

    @Override
    public final jn4 D(int i, y01 y01Var) {
        if ((((i >= 0 && i < 2) || i == -2) && y01Var == y01.b) || ((i == 0 || i == -3) && y01Var == y01.a)) {
            return this;
        }
        return new li1(this, d34.a, i, y01Var, (byte) 1);
    }

    public final void a(z2b z2bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            z2bVar.getClass();
            z2bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = pid.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, ix2 ix2Var) {
        b(obj);
        return xbc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        z2b[] z2bVarArr;
        px5 px5Var;
        synchronized (this) {
            Unsafe unsafe = ex.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !us5.a(objectVolatile, obj)) {
                return false;
            }
            if (us5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                z2b[] z2bVarArr2 = this.a;
                while (true) {
                    if (z2bVarArr2 != null) {
                        for (z2b z2bVar : z2bVarArr2) {
                            if (z2bVar != null) {
                                AtomicReference atomicReference = z2bVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (px5Var = tkd.b)) {
                                        px5 px5Var2 = tkd.a;
                                        if (obj3 == px5Var2) {
                                            while (!atomicReference.compareAndSet(obj3, px5Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, px5Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((xa1) obj3).resumeWith(xbc.a);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    synchronized (this) {
                        i = this.d;
                        if (i == i3) {
                            this.d = i3 + 1;
                            return true;
                        }
                        z2bVarArr = this.a;
                    }
                    z2bVarArr2 = z2bVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object k(defpackage.kn4 r14, defpackage.ix2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y2b.k(kn4, ix2):java.lang.Object");
    }
}
