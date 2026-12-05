package defpackage;

import java.util.Set;
public abstract class wsd extends nrd implements Set, j$.util.Set {
    public transient esd b;

    @Override
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                    return false;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override
    public final int hashCode() {
        int i;
        int i2 = 0;
        for (Object obj : this) {
            if (obj != null) {
                i = obj.hashCode();
            } else {
                i = 0;
            }
            i2 += i;
        }
        return i2;
    }

    @Override
    public esd k() {
        esd esdVar = this.b;
        if (esdVar == null) {
            esd n = n();
            this.b = n;
            return n;
        }
        return esdVar;
    }

    public esd n() {
        Object[] array = toArray(nrd.a);
        srd srdVar = esd.b;
        return esd.o(array.length, array);
    }
}
