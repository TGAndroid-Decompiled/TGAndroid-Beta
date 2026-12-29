package defpackage;

import sun.misc.Unsafe;
public abstract class xy2 extends oh0 {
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
            mz2 mz2Var = (mz2) getContext().get(fm5.b);
            if (mz2Var != null) {
                wy2Var = new os3(mz2Var, this);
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
        mc1 mc1Var;
        wy2 wy2Var = this.intercepted;
        if (wy2Var != null && wy2Var != this) {
            hz2 hz2Var = getContext().get(fm5.b);
            hz2Var.getClass();
            mz2 mz2Var = (mz2) hz2Var;
            os3 os3Var = (os3) wy2Var;
            do {
                unsafe = ny.a;
                j = os3.n;
            } while (unsafe.getObjectVolatile(os3Var, j) == k6f.b);
            Object objectVolatile = unsafe.getObjectVolatile(os3Var, j);
            if (objectVolatile instanceof mc1) {
                mc1Var = (mc1) objectVolatile;
            } else {
                mc1Var = null;
            }
            if (mc1Var != null) {
                mc1Var.n();
            }
        }
        this.intercepted = ur2.b;
    }

    public xy2(wy2 wy2Var, jz2 jz2Var) {
        super(wy2Var);
        this._context = jz2Var;
    }
}
