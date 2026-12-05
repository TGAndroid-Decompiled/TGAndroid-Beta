package defpackage;

import java.util.Iterator;
public final class yzd extends lvd {
    public final transient Object s;

    public yzd(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final wud A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            ctd ctdVar = wud.n;
            if (objArr[i] == null) {
                b8d.i(io9.j(i, "at index "));
                return null;
            }
        }
        return wud.A(1, objArr);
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
        return new fxd(this.s);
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
        return wx6.o("[", this.s.toString(), "]");
    }

    @Override
    public final khc u() {
        return new fxd(this.s);
    }
}
