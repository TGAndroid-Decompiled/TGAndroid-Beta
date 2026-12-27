package defpackage;

import java.util.Iterator;
public final class xyf extends luf {
    public final transient Object s;

    public xyf(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final vtf A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            bsf bsfVar = vtf.n;
            if (objArr[i] == null) {
                yaf.i(ayb.i(i, "at index "));
                return null;
            }
        }
        return vtf.A(1, objArr);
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
        return new fwf(this.s);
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
        return qz6.n("[", this.s.toString(), "]");
    }

    @Override
    public final jee u() {
        return new fwf(this.s);
    }
}
