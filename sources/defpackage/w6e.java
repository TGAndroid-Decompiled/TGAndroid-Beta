package defpackage;

import java.io.Serializable;
import java.util.Comparator;
public final class w6e extends tce implements Serializable {
    public final Comparator a;

    public w6e(Comparator comparator) {
        comparator.getClass();
        this.a = comparator;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        return this.a.compare(obj, obj2);
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w6e) {
            return this.a.equals(((w6e) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
