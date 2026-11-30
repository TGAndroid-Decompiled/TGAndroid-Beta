package defpackage;

import java.io.Serializable;
public final class wtd extends ysd implements Serializable {
    public final ysd a;

    public wtd(ysd ysdVar) {
        this.a = ysdVar;
    }

    @Override
    public final ysd a() {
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
        if (obj instanceof wtd) {
            return this.a.equals(((wtd) obj).a);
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
