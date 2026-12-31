package defpackage;

import java.io.Serializable;
public final class wzg extends yyg implements Serializable {
    public final yyg a;

    public wzg(yyg yygVar) {
        this.a = yygVar;
    }

    @Override
    public final yyg a() {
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
        if (obj instanceof wzg) {
            return this.a.equals(((wzg) obj).a);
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
