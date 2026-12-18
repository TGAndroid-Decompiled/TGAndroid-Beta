package defpackage;

import java.util.Set;
public abstract class z5e extends p4e implements Set, j$.util.Set {
    public transient g5e b;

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
    public g5e k() {
        g5e g5eVar = this.b;
        if (g5eVar == null) {
            g5e n = n();
            this.b = n;
            return n;
        }
        return g5eVar;
    }

    public g5e n() {
        Object[] array = toArray(p4e.a);
        u4e u4eVar = g5e.b;
        return g5e.o(array.length, array);
    }
}
