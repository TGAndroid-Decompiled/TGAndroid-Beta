package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class wr5 extends ci0 implements Serializable {
    public final transient be9 e;
    public final transient int f;

    public wr5(be9 be9Var, int i) {
        this.e = be9Var;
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
        return new bs5(this);
    }

    @Override
    public final Collection g() {
        return (rr5) super.g();
    }

    @Override
    public final Iterator h() {
        return new as5(this);
    }

    @Override
    public final Collection i(Object obj) {
        vr5 vr5Var = (vr5) this.e.get(obj);
        if (vr5Var == null) {
            mp4 mp4Var = vr5.b;
            return wd9.e;
        }
        return vr5Var;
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
    public zr5 a() {
        return this.e;
    }
}
