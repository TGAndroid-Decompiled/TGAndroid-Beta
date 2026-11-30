package defpackage;
public abstract class yx2 extends d2 implements tx2 {
    public static final xx2 b = new xx2(zj2.b, new wx2((byte) 0));

    public yx2() {
        super(zj2.b);
    }

    public void c(vx2 vx2Var, Runnable runnable) {
        zb3.d.c(vx2Var, runnable);
    }

    public boolean d(vx2 vx2Var) {
        return !(this instanceof hbc);
    }

    public yx2 e(int i) {
        gve.a(i);
        return new p56(this, i);
    }

    @Override
    public final tx2 get(ux2 ux2Var) {
        tx2 tx2Var;
        ux2Var.getClass();
        if (ux2Var instanceof xx2) {
            xx2 xx2Var = (xx2) ux2Var;
            ux2 ux2Var2 = this.a;
            if ((ux2Var2 != xx2Var && xx2Var.b != ux2Var2) || (tx2Var = (tx2) xx2Var.a.invoke(this)) == null) {
                return null;
            }
            return tx2Var;
        } else if (zj2.b != ux2Var) {
            return null;
        } else {
            return this;
        }
    }

    @Override
    public final vx2 minusKey(ux2 ux2Var) {
        ux2Var.getClass();
        if (ux2Var instanceof xx2) {
            xx2 xx2Var = (xx2) ux2Var;
            ux2 ux2Var2 = this.a;
            if (ux2Var2 != xx2Var && xx2Var.b != ux2Var2) {
                return this;
            }
            if (((tx2) xx2Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (zj2.b != ux2Var) {
            return this;
        }
        return d34.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + u93.a(this);
    }
}
