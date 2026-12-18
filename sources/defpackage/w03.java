package defpackage;

import sun.misc.Unsafe;
public abstract class w03 extends jh0 {
    private final i13 _context;
    private transient v03 intercepted;

    public w03(defpackage.v03 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w03.<init>(v03):void");
    }

    @Override
    public i13 getContext() {
        i13 i13Var = this._context;
        i13Var.getClass();
        return i13Var;
    }

    public final v03 intercepted() {
        v03 v03Var;
        v03 v03Var2 = this.intercepted;
        if (v03Var2 == null) {
            l13 l13Var = (l13) getContext().get(uq5.a);
            if (l13Var != null) {
                v03Var = new nu3(l13Var, this);
            } else {
                v03Var = this;
            }
            this.intercepted = v03Var;
            return v03Var;
        }
        return v03Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        ad1 ad1Var;
        v03 v03Var = this.intercepted;
        if (v03Var != null && v03Var != this) {
            g13 g13Var = getContext().get(uq5.a);
            g13Var.getClass();
            l13 l13Var = (l13) g13Var;
            nu3 nu3Var = (nu3) v03Var;
            do {
                unsafe = ey.a;
                j = nu3.n;
            } while (unsafe.getObjectVolatile(nu3Var, j) == hd8.b);
            Object objectVolatile = unsafe.getObjectVolatile(nu3Var, j);
            if (objectVolatile instanceof ad1) {
                ad1Var = (ad1) objectVolatile;
            } else {
                ad1Var = null;
            }
            if (ad1Var != null) {
                ad1Var.n();
            }
        }
        this.intercepted = nt2.b;
    }

    public w03(v03 v03Var, i13 i13Var) {
        super(v03Var);
        this._context = i13Var;
    }
}
