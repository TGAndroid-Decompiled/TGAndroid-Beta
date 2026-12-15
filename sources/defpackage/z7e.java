package defpackage;

import java.util.Arrays;
public final class z7e {
    public final clf a;
    public final Boolean b;
    public final esf c;

    public z7e(zxd zxdVar) {
        this.a = (clf) zxdVar.b;
        this.b = (Boolean) zxdVar.c;
        this.c = (esf) zxdVar.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z7e)) {
            return false;
        }
        z7e z7eVar = (z7e) obj;
        if (h6f.a(this.a, z7eVar.a) && h6f.a(this.b, z7eVar.b) && h6f.a(null, null) && h6f.a(this.c, z7eVar.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
