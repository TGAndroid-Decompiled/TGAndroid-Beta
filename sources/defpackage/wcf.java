package defpackage;

import java.util.Arrays;
public final class wcf {
    public final tcf a;
    public final Integer b;

    public wcf(ylc ylcVar) {
        this.a = (tcf) ylcVar.b;
        this.b = (Integer) ylcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof wcf)) {
            return false;
        }
        wcf wcfVar = (wcf) obj;
        if (nze.a(this.a, wcfVar.a) && nze.a(this.b, wcfVar.b) && nze.a(null, null) && nze.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
