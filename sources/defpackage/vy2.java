package defpackage;

import sun.misc.Unsafe;
public abstract class vy2 extends oh0 {
    private final hz2 _context;
    private transient uy2 intercepted;

    public vy2(defpackage.uy2 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vy2.<init>(uy2):void");
    }

    @Override
    public hz2 getContext() {
        hz2 hz2Var = this._context;
        hz2Var.getClass();
        return hz2Var;
    }

    public final uy2 intercepted() {
        uy2 uy2Var;
        uy2 uy2Var2 = this.intercepted;
        if (uy2Var2 == null) {
            kz2 kz2Var = (kz2) getContext().get(dm5.b);
            if (kz2Var != null) {
                uy2Var = new ns3(kz2Var, this);
            } else {
                uy2Var = this;
            }
            this.intercepted = uy2Var;
            return uy2Var;
        }
        return uy2Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        lc1 lc1Var;
        uy2 uy2Var = this.intercepted;
        if (uy2Var != null && uy2Var != this) {
            fz2 fz2Var = getContext().get(dm5.b);
            fz2Var.getClass();
            kz2 kz2Var = (kz2) fz2Var;
            ns3 ns3Var = (ns3) uy2Var;
            do {
                unsafe = ny.a;
                j = ns3.n;
            } while (unsafe.getObjectVolatile(ns3Var, j) == l1g.b);
            Object objectVolatile = unsafe.getObjectVolatile(ns3Var, j);
            if (objectVolatile instanceof lc1) {
                lc1Var = (lc1) objectVolatile;
            } else {
                lc1Var = null;
            }
            if (lc1Var != null) {
                lc1Var.n();
            }
        }
        this.intercepted = tr2.b;
    }

    public vy2(uy2 uy2Var, hz2 hz2Var) {
        super(uy2Var);
        this._context = hz2Var;
    }
}
