package defpackage;

import java.util.Set;
public final class vu5 extends wq {
    public final fj9 D() {
        if (this.b == 0) {
            return fj9.r;
        }
        return new fj9(this.b, (Object[]) this.c);
    }

    public final void E(Object obj, Object obj2) {
        super.x(obj, obj2);
    }

    public final void F(Set set) {
        super.y(set);
    }

    @Override
    public final jv5 e() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override
    public final wq x(Object obj, Object obj2) {
        super.x(obj, obj2);
        return this;
    }

    @Override
    public final wq y(Set set) {
        super.y(set);
        return this;
    }
}
