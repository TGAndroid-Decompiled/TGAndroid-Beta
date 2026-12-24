package defpackage;

import java.util.Arrays;
public final class zke {
    public final ayf a;
    public final Boolean b;
    public final a5g c;

    public zke(g5e g5eVar) {
        this.a = (ayf) g5eVar.b;
        this.b = (Boolean) g5eVar.c;
        this.c = (a5g) g5eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zke)) {
            return false;
        }
        zke zkeVar = (zke) obj;
        if (tjf.a(this.a, zkeVar.a) && tjf.a(this.b, zkeVar.b) && tjf.a(null, null) && tjf.a(this.c, zkeVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
