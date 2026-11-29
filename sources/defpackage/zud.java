package defpackage;

import java.util.Iterator;
public final class zud extends mqd {
    public final transient Object s;

    public zud(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final xpd A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            dod dodVar = xpd.n;
            if (objArr[i] == null) {
                w3d.j(mk9.k(i, "at index "));
                return null;
            }
        }
        return xpd.A(1, objArr);
    }

    @Override
    public final boolean contains(Object obj) {
        return this.s.equals(obj);
    }

    @Override
    public final int hashCode() {
        return this.s.hashCode();
    }

    @Override
    public final Iterator iterator() {
        return new gsd(this.s);
    }

    @Override
    public final int p(Object[] objArr) {
        objArr[0] = this.s;
        return 1;
    }

    @Override
    public final int size() {
        return 1;
    }

    @Override
    public final String toString() {
        return te4.y("[", this.s.toString(), "]");
    }

    @Override
    public final xcc u() {
        return new gsd(this.s);
    }
}
