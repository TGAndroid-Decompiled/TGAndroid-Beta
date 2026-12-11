package defpackage;

import java.io.Serializable;
public final class xzd extends azd implements Serializable {
    public final azd a;

    public xzd(azd azdVar) {
        this.a = azdVar;
    }

    @Override
    public final azd a() {
        return this.a;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        return this.a.compare(obj2, obj);
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xzd) {
            return this.a.equals(((xzd) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return -this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString().concat(".reverse()");
    }
}
