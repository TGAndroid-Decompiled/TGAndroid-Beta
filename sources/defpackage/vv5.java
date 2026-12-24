package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class vv5 extends fv5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient gk9 b;
    public transient xv5 c;

    @Override
    public final lv5 c() {
        gk9 gk9Var = this.b;
        if (gk9Var == null) {
            lv5 c = super.c();
            this.b = (gk9) c;
            return c;
        }
        return gk9Var;
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof vv5) {
                vv5 vv5Var = (vv5) obj;
                mk9 mk9Var = (mk9) this;
                if (mk9Var.size() == vv5Var.size() && o().size() == vv5Var.o().size()) {
                    for (i08 i08Var : vv5Var.o()) {
                        if (mk9Var.e.b(i08Var.a) != i08Var.a()) {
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
    public final int hashCode() {
        return jdf.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        xmc n = o().n();
        while (n.hasNext()) {
            i08 i08Var = (i08) n.next();
            Arrays.fill(objArr, i, i08Var.a() + i, i08Var.a);
            i += i08Var.a();
        }
        return i;
    }

    @Override
    public final xmc iterator() {
        return new sv5(o().n());
    }

    public final xv5 o() {
        xv5 xv5Var = this.c;
        if (xv5Var == null) {
            if (isEmpty()) {
                xv5Var = nk9.s;
            } else {
                xv5Var = new uv5(this, (byte) 0);
            }
            this.c = xv5Var;
        }
        return xv5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
