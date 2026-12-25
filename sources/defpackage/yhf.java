package defpackage;

import java.util.Arrays;
public final class yhf {
    public final ohf a;
    public final Integer b;

    public yhf(f5b f5bVar) {
        this.a = (ohf) f5bVar.b;
        this.b = (Integer) f5bVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yhf)) {
            return false;
        }
        yhf yhfVar = (yhf) obj;
        if (lif.a(this.a, yhfVar.a) && lif.a(this.b, yhfVar.b) && lif.a(null, null) && lif.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
