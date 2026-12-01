package defpackage;

import j$.util.Objects;
public final class zr5 extends gr5 {
    @Override
    public final hr5 a(Object obj) {
        f(obj);
        return this;
    }

    public final void f(Object obj) {
        obj.getClass();
        c(obj);
    }

    public final as5 g() {
        int i = this.b;
        if (i != 0) {
            Object[] objArr = this.a;
            if (i != 1) {
                as5 p = as5.p(i, objArr);
                this.b = p.size();
                this.c = true;
                return p;
            }
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            int i2 = as5.c;
            return new kra(obj);
        }
        int i3 = as5.c;
        return ge9.s;
    }
}
