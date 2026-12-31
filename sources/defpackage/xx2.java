package defpackage;
public abstract class xx2 extends c2 implements sx2 {
    public static final wx2 b = new wx2(bj5.b, new vx2((byte) 0));

    public xx2() {
        super(bj5.b);
    }

    public void d(ux2 ux2Var, Runnable runnable) {
        rc3.d.d(ux2Var, runnable);
    }

    public boolean e(ux2 ux2Var) {
        return !(this instanceof off);
    }

    public xx2 f(int i) {
        q2i.a(i);
        return new a86(this, i);
    }

    @Override
    public final sx2 get(tx2 tx2Var) {
        sx2 sx2Var;
        tx2Var.getClass();
        if (tx2Var instanceof wx2) {
            wx2 wx2Var = (wx2) tx2Var;
            tx2 tx2Var2 = this.a;
            if ((tx2Var2 != wx2Var && wx2Var.b != tx2Var2) || (sx2Var = (sx2) wx2Var.a.invoke(this)) == null) {
                return null;
            }
            return sx2Var;
        } else if (bj5.b != tx2Var) {
            return null;
        } else {
            return this;
        }
    }

    @Override
    public final ux2 minusKey(tx2 tx2Var) {
        tx2Var.getClass();
        if (tx2Var instanceof wx2) {
            wx2 wx2Var = (wx2) tx2Var;
            tx2 tx2Var2 = this.a;
            if (tx2Var2 != wx2Var && wx2Var.b != tx2Var2) {
                return this;
            }
            if (((sx2) wx2Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (bj5.b != tx2Var) {
            return this;
        }
        return c44.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + x93.a(this);
    }
}
