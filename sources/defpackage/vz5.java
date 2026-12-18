package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class vz5 extends ei0 implements Serializable {
    public final transient mp9 e;
    public final transient int f;

    public vz5(mp9 mp9Var, int i) {
        this.e = mp9Var;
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
        return new a06(this);
    }

    @Override
    public final Collection g() {
        return (pz5) super.g();
    }

    @Override
    public final Iterator h() {
        return new zz5(this);
    }

    @Override
    public final Collection i(Object obj) {
        uz5 uz5Var = (uz5) this.e.get(obj);
        if (uz5Var == null) {
            xu4 xu4Var = uz5.b;
            return hp9.e;
        }
        return uz5Var;
    }

    @Override
    public final Set j() {
        return this.e.keySet();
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
    public yz5 a() {
        return this.e;
    }
}
