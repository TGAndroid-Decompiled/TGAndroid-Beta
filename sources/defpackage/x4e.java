package defpackage;

import java.util.Arrays;
public final class x4e {
    public final s8f a;
    public final Boolean b;
    public final edf c;

    public x4e(dyd dydVar) {
        this.a = (s8f) dydVar.b;
        this.b = (Boolean) dydVar.c;
        this.c = (edf) dydVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x4e)) {
            return false;
        }
        x4e x4eVar = (x4e) obj;
        if (l6f.a(this.a, x4eVar.a) && l6f.a(this.b, x4eVar.b) && l6f.a(null, null) && l6f.a(this.c, x4eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
