package defpackage;

import java.util.Arrays;
public final class yef {
    public final vef a;
    public final Integer b;

    public yef(pib pibVar) {
        this.a = (vef) pibVar.b;
        this.b = (Integer) pibVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yef)) {
            return false;
        }
        yef yefVar = (yef) obj;
        if (p1f.a(this.a, yefVar.a) && p1f.a(this.b, yefVar.b) && p1f.a(null, null) && p1f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
