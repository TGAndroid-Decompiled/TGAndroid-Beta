package defpackage;

import java.util.Arrays;
public final class w9f {
    public final m9f a;
    public final Integer b;

    public w9f(awb awbVar) {
        this.a = (m9f) awbVar.b;
        this.b = (Integer) awbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w9f)) {
            return false;
        }
        w9f w9fVar = (w9f) obj;
        if (p9f.a(this.a, w9fVar.a) && p9f.a(this.b, w9fVar.b) && p9f.a(null, null) && p9f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
