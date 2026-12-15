package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class xu5 extends sh0 implements Serializable {
    public final transient ki9 e;
    public final transient int f;

    public xu5(ki9 ki9Var, int i) {
        this.e = ki9Var;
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
        return new cv5(this);
    }

    @Override
    public final Collection g() {
        return (qu5) super.g();
    }

    @Override
    public final Iterator h() {
        return new bv5(this);
    }

    @Override
    public final Collection i(Object obj) {
        wu5 wu5Var = (wu5) this.e.get(obj);
        if (wu5Var == null) {
            uu5 uu5Var = wu5.b;
            return fi9.e;
        }
        return wu5Var;
    }

    @Override
    public final Set j() {
        ki9 ki9Var = this.e;
        iv5 iv5Var = ki9Var.b;
        if (iv5Var == null) {
            ii9 d = ki9Var.d();
            ki9Var.b = d;
            return d;
        }
        return iv5Var;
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
    public av5 a() {
        return this.e;
    }
}
