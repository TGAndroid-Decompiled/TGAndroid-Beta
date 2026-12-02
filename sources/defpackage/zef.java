package defpackage;

import java.util.Arrays;
public final class zef {
    public final wef a;
    public final Integer b;

    public zef(qib qibVar) {
        this.a = (wef) qibVar.b;
        this.b = (Integer) qibVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zef)) {
            return false;
        }
        zef zefVar = (zef) obj;
        if (q1f.a(this.a, zefVar.a) && q1f.a(this.b, zefVar.b) && q1f.a(null, null) && q1f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
