package defpackage;

import java.util.Iterator;
public final class ysg extends mog {
    public final transient Object s;

    public ysg(Object obj) {
        super((byte) 4);
        this.s = obj;
    }

    @Override
    public final xng A() {
        Object[] objArr = {this.s};
        for (int i = 0; i < 1; i++) {
            dmg dmgVar = xng.n;
            if (objArr[i] == null) {
                i3g.j(mob.j(i, "at index "));
                return null;
            }
        }
        return xng.A(1, objArr);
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
        return new gqg(this.s);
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
        return zt6.o("[", this.s.toString(), "]");
    }

    @Override
    public final s8f u() {
        return new gqg(this.s);
    }
}
