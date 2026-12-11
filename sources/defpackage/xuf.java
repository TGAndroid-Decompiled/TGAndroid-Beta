package defpackage;

import java.util.Set;
public abstract class xuf extends pmd implements Set {
    public transient wsf f;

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

    public final wsf l() {
        wsf wsfVar = this.f;
        if (wsfVar == null) {
            nvf nvfVar = new nvf((sid) this);
            this.f = nvfVar;
            return nvfVar;
        }
        return wsfVar;
    }
}
