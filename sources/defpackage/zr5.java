package defpackage;

import j$.util.Collection;
import java.util.Arrays;
public abstract class zr5 extends jr5 implements Collection, java.util.Collection {
    public static final int d = 0;
    public transient ce9 b;
    public transient bs5 c;

    @Override
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof zr5) {
                zr5 zr5Var = (zr5) obj;
                ie9 ie9Var = (ie9) this;
                if (ie9Var.size() == zr5Var.size() && o().size() == zr5Var.o().size()) {
                    for (cv7 cv7Var : zr5Var.o()) {
                        if (ie9Var.e.b(cv7Var.a) != cv7Var.a()) {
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
    public final pr5 h() {
        ce9 ce9Var = this.b;
        if (ce9Var == null) {
            pr5 h = super.h();
            this.b = (ce9) h;
            return h;
        }
        return ce9Var;
    }

    @Override
    public final int hashCode() {
        return n4f.c(o());
    }

    @Override
    public final int i(int i, Object[] objArr) {
        yec n = o().n();
        while (n.hasNext()) {
            cv7 cv7Var = (cv7) n.next();
            Arrays.fill(objArr, i, cv7Var.a() + i, cv7Var.a);
            i += cv7Var.a();
        }
        return i;
    }

    @Override
    public final yec iterator() {
        return new wr5(o().n());
    }

    public final bs5 o() {
        bs5 bs5Var = this.c;
        if (bs5Var == null) {
            if (isEmpty()) {
                bs5Var = je9.s;
            } else {
                bs5Var = new yr5(this, (byte) 0);
            }
            this.c = bs5Var;
        }
        return bs5Var;
    }

    @Override
    public final String toString() {
        return o().toString();
    }
}
