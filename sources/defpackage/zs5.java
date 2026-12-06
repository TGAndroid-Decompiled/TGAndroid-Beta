package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class zs5 extends lh0 implements Serializable {
    public final transient ng9 e;
    public final transient int f;

    public zs5(ng9 ng9Var, int i) {
        this.e = ng9Var;
        this.f = i;
    }

    @Override
    public final boolean c(Object obj) {
        if (obj != null && super.c(obj)) {
            return true;
        }
        return false;
    }

    @Override
    public final Collection e() {
        return new et5(this);
    }

    @Override
    public final Collection g() {
        return (ss5) super.g();
    }

    @Override
    public final Iterator h() {
        return new dt5(this);
    }

    @Override
    public final Collection i(Object obj) {
        ys5 ys5Var = (ys5) this.e.get(obj);
        if (ys5Var == null) {
            ws5 ws5Var = ys5.b;
            return ig9.e;
        }
        return ys5Var;
    }

    @Override
    public final Set j() {
        ng9 ng9Var = this.e;
        kt5 kt5Var = ng9Var.b;
        if (kt5Var == null) {
            lg9 d = ng9Var.d();
            ng9Var.b = d;
            return d;
        }
        return kt5Var;
    }

    @Override
    public final boolean k(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final int l() {
        return this.f;
    }

    @Override
    public ct5 a() {
        return this.e;
    }
}
