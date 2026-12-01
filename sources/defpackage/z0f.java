package defpackage;

import java.util.Arrays;
public final class z0f {
    public final p0f a;
    public final Integer b;

    public z0f(thb thbVar) {
        this.a = (p0f) thbVar.b;
        this.b = (Integer) thbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z0f)) {
            return false;
        }
        z0f z0fVar = (z0f) obj;
        if (o0f.a(this.a, z0fVar.a) && o0f.a(this.b, z0fVar.b) && o0f.a(null, null) && o0f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
