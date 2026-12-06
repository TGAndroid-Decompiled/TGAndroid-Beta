package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;
public final class z7b implements qp4, bw4, rp4 {
    public static final long e = wx.a.objectFieldOffset(z7b.class.getDeclaredField("_state$volatile"));
    private volatile Object _state$volatile;
    public a8b[] a;
    public int b;
    public int c;
    public int d;

    public z7b(Object obj) {
        this._state$volatile = obj;
    }

    @Override
    public final qp4 D(int i, b21 b21Var) {
        if ((((i >= 0 && i < 2) || i == -2) && b21Var == b21.b) || ((i == 0 || i == -3) && b21Var == b21.a)) {
            return this;
        }
        return new qj1(this, c54.a, i, b21Var, (byte) 1);
    }

    public final void a(a8b a8bVar) {
        synchronized (this) {
            int i = this.b - 1;
            this.b = i;
            if (i == 0) {
                this.c = 0;
            }
            a8bVar.getClass();
            a8bVar.a.set(null);
        }
    }

    public final void b(Object obj) {
        if (obj == null) {
            obj = xod.a;
        }
        d(null, obj);
    }

    @Override
    public final Object c(Object obj, bz2 bz2Var) {
        b(obj);
        return chc.a;
    }

    public final boolean d(Object obj, Object obj2) {
        int i;
        a8b[] a8bVarArr;
        xu5 xu5Var;
        synchronized (this) {
            Unsafe unsafe = wx.a;
            long j = e;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (obj != null && !dw5.a(objectVolatile, obj)) {
                return false;
            }
            if (dw5.a(objectVolatile, obj2)) {
                return true;
            }
            unsafe.putObjectVolatile(this, j, obj2);
            int i2 = this.d;
            if ((i2 & 1) == 0) {
                int i3 = i2 + 1;
                this.d = i3;
                a8b[] a8bVarArr2 = this.a;
                while (true) {
                    if (a8bVarArr2 != null) {
                        for (a8b a8bVar : a8bVarArr2) {
                            if (a8bVar != null) {
                                AtomicReference atomicReference = a8bVar.a;
                                while (true) {
                                    Object obj3 = atomicReference.get();
                                    if (obj3 != null && obj3 != (xu5Var = pqd.b)) {
                                        xu5 xu5Var2 = pqd.a;
                                        if (obj3 == xu5Var2) {
                                            while (!atomicReference.compareAndSet(obj3, xu5Var)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            while (!atomicReference.compareAndSet(obj3, xu5Var2)) {
                                                if (atomicReference.get() != obj3) {
                                                    break;
                                                }
                                            }
                                            ((bc1) obj3).resumeWith(chc.a);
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
                        a8bVarArr = this.a;
                    }
                    a8bVarArr2 = a8bVarArr;
                    i3 = i;
                }
            } else {
                this.d = i2 + 2;
                return true;
            }
        }
    }

    @Override
    public final java.lang.Object j(defpackage.rp4 r14, defpackage.bz2 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7b.j(rp4, bz2):java.lang.Object");
    }
}
