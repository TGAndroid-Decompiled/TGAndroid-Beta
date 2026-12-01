package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class yr5 extends ir5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient zd9 b;
    public transient as5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof yr5) {
                yr5 yr5Var = (yr5) obj;
                fe9 fe9Var = (fe9) this;
                if (fe9Var.size() == yr5Var.size() && o().size() == yr5Var.o().size()) {
                    for (zu7 zu7Var : yr5Var.o()) {
                        if (fe9Var.e.b(zu7Var.a) != zu7Var.a()) {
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
        zd9 zd9Var = this.b;
        if (zd9Var == null) {
            or5 h = super.h();
            this.b = (zd9) h;
            return h;
        }
        return zd9Var;
    }

    @Override
    public final int hashCode() {
        return k4f.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        vec n = o().n();
        while (n.hasNext()) {
            zu7 zu7Var = (zu7) n.next();
            Arrays.fill(objArr, i, zu7Var.a() + i, zu7Var.a);
            i += zu7Var.a();
        }
        return i;
    }

    @Override
    public final vec iterator() {
        return new vr5(o().n());
    }

    public final as5 o() {
        as5 as5Var = this.c;
        if (as5Var == null) {
            if (isEmpty()) {
                as5Var = ge9.s;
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
