package defpackage;

import java.util.Arrays;
public final class zdf {
    public final wdf a;
    public final Integer b;

    public zdf(qob qobVar) {
        this.a = (wdf) qobVar.b;
        this.b = (Integer) qobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zdf)) {
            return false;
        }
        zdf zdfVar = (zdf) obj;
        if (s0f.a(this.a, zdfVar.a) && s0f.a(this.b, zdfVar.b) && s0f.a(null, null) && s0f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
