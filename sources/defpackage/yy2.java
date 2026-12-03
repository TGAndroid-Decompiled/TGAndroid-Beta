package defpackage;

import sun.misc.Unsafe;
public abstract class yy2 extends og0 {
    private final kz2 _context;
    private transient xy2 intercepted;

    public yy2(defpackage.xy2 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yy2.<init>(xy2):void");
    }

    @Override
    public kz2 getContext() {
        kz2 kz2Var = this._context;
        kz2Var.getClass();
        return kz2Var;
    }

    public final xy2 intercepted() {
        xy2 xy2Var;
        xy2 xy2Var2 = this.intercepted;
        if (xy2Var2 == null) {
            nz2 nz2Var = (nz2) getContext().get(hl2.b);
            if (nz2Var != null) {
                xy2Var = new ar3(nz2Var, this);
            } else {
                xy2Var = this;
            }
            this.intercepted = xy2Var;
            return xy2Var;
        }
        return xy2Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        wb1 wb1Var;
        xy2 xy2Var = this.intercepted;
        if (xy2Var != null && xy2Var != this) {
            iz2 iz2Var = getContext().get(hl2.b);
            iz2Var.getClass();
            nz2 nz2Var = (nz2) iz2Var;
            ar3 ar3Var = (ar3) xy2Var;
            do {
                unsafe = rx.a;
                j = ar3.n;
            } while (unsafe.getObjectVolatile(ar3Var, j) == rdc.b);
            Object objectVolatile = unsafe.getObjectVolatile(ar3Var, j);
            if (objectVolatile instanceof wb1) {
                wb1Var = (wb1) objectVolatile;
            } else {
                wb1Var = null;
            }
            if (wb1Var != null) {
                wb1Var.n();
            }
        }
        this.intercepted = or2.b;
    }

    public yy2(xy2 xy2Var, kz2 kz2Var) {
        super(xy2Var);
        this._context = kz2Var;
    }
}
