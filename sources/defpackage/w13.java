package defpackage;

import sun.misc.Unsafe;
public abstract class w13 extends ki0 {
    private final i23 _context;
    private transient v13 intercepted;

    public w13(defpackage.v13 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w13.<init>(v13):void");
    }

    @Override
    public i23 getContext() {
        i23 i23Var = this._context;
        i23Var.getClass();
        return i23Var;
    }

    public final v13 intercepted() {
        v13 v13Var;
        v13 v13Var2 = this.intercepted;
        if (v13Var2 == null) {
            l23 l23Var = (l23) getContext().get(xr5.a);
            if (l23Var != null) {
                v13Var = new sv3(l23Var, this);
            } else {
                v13Var = this;
            }
            this.intercepted = v13Var;
            return v13Var;
        }
        return v13Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        xd1 xd1Var;
        v13 v13Var = this.intercepted;
        if (v13Var != null && v13Var != this) {
            g23 g23Var = getContext().get(xr5.a);
            g23Var.getClass();
            l23 l23Var = (l23) g23Var;
            sv3 sv3Var = (sv3) v13Var;
            do {
                unsafe = ez.a;
                j = sv3.n;
            } while (unsafe.getObjectVolatile(sv3Var, j) == nrc.b);
            Object objectVolatile = unsafe.getObjectVolatile(sv3Var, j);
            if (objectVolatile instanceof xd1) {
                xd1Var = (xd1) objectVolatile;
            } else {
                xd1Var = null;
            }
            if (xd1Var != null) {
                xd1Var.n();
            }
        }
        this.intercepted = ou2.b;
    }

    public w13(v13 v13Var, i23 i23Var) {
        super(v13Var);
        this._context = i23Var;
    }
}
