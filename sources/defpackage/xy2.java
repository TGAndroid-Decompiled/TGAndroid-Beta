package defpackage;

import sun.misc.Unsafe;
public abstract class xy2 extends ng0 {
    private final jz2 _context;
    private transient wy2 intercepted;

    public xy2(defpackage.wy2 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xy2.<init>(wy2):void");
    }

    @Override
    public jz2 getContext() {
        jz2 jz2Var = this._context;
        jz2Var.getClass();
        return jz2Var;
    }

    public final wy2 intercepted() {
        wy2 wy2Var;
        wy2 wy2Var2 = this.intercepted;
        if (wy2Var2 == null) {
            mz2 mz2Var = (mz2) getContext().get(gl2.b);
            if (mz2Var != null) {
                wy2Var = new zq3(mz2Var, this);
            } else {
                wy2Var = this;
            }
            this.intercepted = wy2Var;
            return wy2Var;
        }
        return wy2Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        vb1 vb1Var;
        wy2 wy2Var = this.intercepted;
        if (wy2Var != null && wy2Var != this) {
            hz2 hz2Var = getContext().get(gl2.b);
            hz2Var.getClass();
            mz2 mz2Var = (mz2) hz2Var;
            zq3 zq3Var = (zq3) wy2Var;
            do {
                unsafe = qx.a;
                j = zq3.n;
            } while (unsafe.getObjectVolatile(zq3Var, j) == rdc.b);
            Object objectVolatile = unsafe.getObjectVolatile(zq3Var, j);
            if (objectVolatile instanceof vb1) {
                vb1Var = (vb1) objectVolatile;
            } else {
                vb1Var = null;
            }
            if (vb1Var != null) {
                vb1Var.n();
            }
        }
        this.intercepted = nr2.b;
    }

    public xy2(wy2 wy2Var, jz2 jz2Var) {
        super(wy2Var);
        this._context = jz2Var;
    }
}
