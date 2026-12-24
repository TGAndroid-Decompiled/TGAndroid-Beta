package defpackage;

import j$.util.Objects;
public final class wv5 extends dv5 {
    @Override
    public final ev5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final xv5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                xv5 p = xv5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = xv5.c;
            return new hya(obj);
        }
        int i3 = xv5.c;
        return nk9.s;
    }
}
