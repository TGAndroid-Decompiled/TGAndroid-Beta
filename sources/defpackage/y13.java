package defpackage;

import sun.misc.Unsafe;
public abstract class y13 extends ki0 {
    private final k23 _context;
    private transient x13 intercepted;

    public y13(defpackage.x13 r2) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y13.<init>(x13):void");
    }

    @Override
    public k23 getContext() {
        k23 k23Var = this._context;
        k23Var.getClass();
        return k23Var;
    }

    public final x13 intercepted() {
        x13 x13Var;
        x13 x13Var2 = this.intercepted;
        if (x13Var2 == null) {
            n23 n23Var = (n23) getContext().get(bs5.a);
            if (n23Var != null) {
                x13Var = new uv3(n23Var, this);
            } else {
                x13Var = this;
            }
            this.intercepted = x13Var;
            return x13Var;
        }
        return x13Var2;
    }

    @Override
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        zd1 zd1Var;
        x13 x13Var = this.intercepted;
        if (x13Var != null && x13Var != this) {
            i23 i23Var = getContext().get(bs5.a);
            i23Var.getClass();
            n23 n23Var = (n23) i23Var;
            uv3 uv3Var = (uv3) x13Var;
            do {
                unsafe = ez.a;
                j = uv3.n;
            } while (unsafe.getObjectVolatile(uv3Var, j) == we8.b);
            Object objectVolatile = unsafe.getObjectVolatile(uv3Var, j);
            if (objectVolatile instanceof zd1) {
                zd1Var = (zd1) objectVolatile;
            } else {
                zd1Var = null;
            }
            if (zd1Var != null) {
                zd1Var.n();
            }
        }
        this.intercepted = qu2.b;
    }

    public y13(x13 x13Var, k23 k23Var) {
        super(x13Var);
        this._context = k23Var;
    }
}
