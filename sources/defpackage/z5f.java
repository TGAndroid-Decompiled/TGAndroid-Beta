package defpackage;

import java.util.Arrays;
public final class z5f {
    public final p5f a;
    public final Integer b;

    public z5f(jgc jgcVar) {
        this.a = (p5f) jgcVar.b;
        this.b = (Integer) jgcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z5f)) {
            return false;
        }
        z5f z5fVar = (z5f) obj;
        if (x5f.a(this.a, z5fVar.a) && x5f.a(this.b, z5fVar.b) && x5f.a(null, null) && x5f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
