package defpackage;

import j$.util.Objects;
public final class zp5 extends gp5 {
    @Override
    public final hp5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final aq5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                aq5 p = aq5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = aq5.c;
            return new apa(obj);
        }
        int i3 = aq5.c;
        return yb9.s;
    }
}
