package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
public class y06 extends ej0 implements Serializable {
    public final transient eq9 e;
    public final transient int f;

    public y06(eq9 eq9Var, int i) {
        this.e = eq9Var;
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
        return new d16(this);
    }

    @Override
    public final Collection g() {
        return (s06) super.g();
    }

    @Override
    public final Iterator h() {
        return new c16(this);
    }

    @Override
    public final Collection i(Object obj) {
        x06 x06Var = (x06) this.e.get(obj);
        if (x06Var == null) {
            zv4 zv4Var = x06.b;
            return zp9.e;
        }
        return x06Var;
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
    public b16 a() {
        return this.e;
    }
}
