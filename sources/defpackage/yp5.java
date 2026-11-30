package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class yp5 extends ip5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient rb9 b;
    public transient aq5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof yp5) {
                yp5 yp5Var = (yp5) obj;
                xb9 xb9Var = (xb9) this;
                if (xb9Var.size() == yp5Var.size() && o().size() == yp5Var.o().size()) {
                    for (qs7 qs7Var : yp5Var.o()) {
                        if (xb9Var.e.b(qs7Var.a) != qs7Var.a()) {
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
    public final op5 h() {
        rb9 rb9Var = this.b;
        if (rb9Var == null) {
            op5 h = super.h();
            this.b = (rb9) h;
            return h;
        }
        return rb9Var;
    }

    @Override
    public final int hashCode() {
        return o1f.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        mcc n = o().n();
        while (n.hasNext()) {
            qs7 qs7Var = (qs7) n.next();
            Arrays.fill(objArr, i, qs7Var.a() + i, qs7Var.a);
            i += qs7Var.a();
        }
        return i;
    }

    @Override
    public final mcc iterator() {
        return new vp5(o().n());
    }

    public final aq5 o() {
        aq5 aq5Var = this.c;
        if (aq5Var == null) {
            if (isEmpty()) {
                aq5Var = yb9.s;
            } else {
                aq5Var = new xp5(this, (byte) 0);
            }
            this.c = aq5Var;
        }
        return aq5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
