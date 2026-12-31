package defpackage;

import java.util.Arrays;
public final class xgi {
    public final ugi a;
    public final Integer b;

    public xgi(mqg mqgVar) {
        this.a = (ugi) mqgVar.a;
        this.b = (Integer) mqgVar.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xgi)) {
            return false;
        }
        xgi xgiVar = (xgi) obj;
        if (t5i.a(this.a, xgiVar.a) && t5i.a(this.b, xgiVar.b) && t5i.a(null, null) && t5i.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
