package defpackage;

import java.util.Arrays;
public final class x5e {
    public final ajf a;
    public final Boolean b;
    public final bqf c;

    public x5e(r0e r0eVar) {
        this.a = (ajf) r0eVar.b;
        this.b = (Boolean) r0eVar.c;
        this.c = (bqf) r0eVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x5e)) {
            return false;
        }
        x5e x5eVar = (x5e) obj;
        if (d4f.a(this.a, x5eVar.a) && d4f.a(this.b, x5eVar.b) && d4f.a(null, null) && d4f.a(this.c, x5eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
