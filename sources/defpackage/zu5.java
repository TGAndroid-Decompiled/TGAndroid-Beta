package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class zu5 extends sh0 implements Serializable {
    public final transient ni9 e;
    public final transient int f;

    public zu5(ni9 ni9Var, int i) {
        this.e = ni9Var;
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
        return new ev5(this);
    }

    @Override
    public final Collection g() {
        return (su5) super.g();
    }

    @Override
    public final Iterator h() {
        return new dv5(this);
    }

    @Override
    public final Collection i(Object obj) {
        yu5 yu5Var = (yu5) this.e.get(obj);
        if (yu5Var == null) {
            wu5 wu5Var = yu5.b;
            return ii9.e;
        }
        return yu5Var;
    }

    @Override
    public final Set j() {
        ni9 ni9Var = this.e;
        kv5 kv5Var = ni9Var.b;
        if (kv5Var == null) {
            li9 d = ni9Var.d();
            ni9Var.b = d;
            return d;
        }
        return kv5Var;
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
    public cv5 a() {
        return this.e;
    }
}
