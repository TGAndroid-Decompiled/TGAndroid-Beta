package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class yr5 extends ir5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient de9 b;
    public transient as5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof yr5) {
                yr5 yr5Var = (yr5) obj;
                je9 je9Var = (je9) this;
                if (je9Var.size() == yr5Var.size() && o().size() == yr5Var.o().size()) {
                    for (dv7 dv7Var : yr5Var.o()) {
                        if (je9Var.e.b(dv7Var.a) != dv7Var.a()) {
                            return false;
                        }
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override
    public final or5 h() {
        de9 de9Var = this.b;
        if (de9Var == null) {
            or5 h = super.h();
            this.b = (de9) h;
            return h;
        }
        return de9Var;
    }

    @Override
    public final int hashCode() {
        return o4f.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        afc n = o().n();
        while (n.hasNext()) {
            dv7 dv7Var = (dv7) n.next();
            Arrays.fill(objArr, i, dv7Var.a() + i, dv7Var.a);
            i += dv7Var.a();
        }
        return i;
    }

    @Override
    public final afc iterator() {
        return new vr5(o().n());
    }

    public final as5 o() {
        as5 as5Var = this.c;
        if (as5Var == null) {
            if (isEmpty()) {
                as5Var = ke9.s;
            } else {
                as5Var = new xr5(this, (byte) 0);
            }
            this.c = as5Var;
        }
        return as5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
