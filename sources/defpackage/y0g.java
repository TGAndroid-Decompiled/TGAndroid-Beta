package defpackage;

import java.util.Arrays;
public final class y0g {
    public final s4h a;
    public final Boolean b;
    public final d9h c;

    public y0g(nof nofVar) {
        this.a = (s4h) nofVar.b;
        this.b = (Boolean) nofVar.c;
        this.c = (d9h) nofVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y0g)) {
            return false;
        }
        y0g y0gVar = (y0g) obj;
        if (a3h.a(this.a, y0gVar.a) && a3h.a(this.b, y0gVar.b) && a3h.a(null, null) && a3h.a(this.c, y0gVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
