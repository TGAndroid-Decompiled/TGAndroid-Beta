package defpackage;

import java.util.Arrays;
public final class y2e {
    public final u6f a;
    public final Boolean b;
    public final gbf c;

    public y2e(z0e z0eVar) {
        this.a = (u6f) z0eVar.b;
        this.b = (Boolean) z0eVar.c;
        this.c = (gbf) z0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y2e)) {
            return false;
        }
        y2e y2eVar = (y2e) obj;
        if (m4f.a(this.a, y2eVar.a) && m4f.a(this.b, y2eVar.b) && m4f.a(null, null) && m4f.a(this.c, y2eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
