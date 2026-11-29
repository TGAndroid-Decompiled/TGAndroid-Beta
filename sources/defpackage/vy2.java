package defpackage;
public abstract class vy2 extends d2 implements qy2 {
    public static final uy2 b = new uy2(yk2.b, new ty2((byte) 0));

    public vy2() {
        super(yk2.b);
    }

    public void c(sy2 sy2Var, Runnable runnable) {
        yc3.d.c(sy2Var, runnable);
    }

    public boolean d(sy2 sy2Var) {
        return !(this instanceof sbc);
    }

    public vy2 e(int i) {
        tve.a(i);
        return new k66(this, i);
    }

    @Override
    public final qy2 get(ry2 ry2Var) {
        qy2 qy2Var;
        ry2Var.getClass();
        if (ry2Var instanceof uy2) {
            uy2 uy2Var = (uy2) ry2Var;
            ry2 ry2Var2 = this.a;
            if ((ry2Var2 != uy2Var && uy2Var.b != ry2Var2) || (qy2Var = (qy2) uy2Var.a.invoke(this)) == null) {
                return null;
            }
            return qy2Var;
        } else if (yk2.b != ry2Var) {
            return null;
        } else {
            return this;
        }
    }

    @Override
    public final sy2 minusKey(ry2 ry2Var) {
        ry2Var.getClass();
        if (ry2Var instanceof uy2) {
            uy2 uy2Var = (uy2) ry2Var;
            ry2 ry2Var2 = this.a;
            if (ry2Var2 != uy2Var && uy2Var.b != ry2Var2) {
                return this;
            }
            if (((qy2) uy2Var.a.invoke(this)) == null) {
                return this;
            }
        } else if (yk2.b != ry2Var) {
            return this;
        }
        return z34.a;
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + ta3.a(this);
    }
}
