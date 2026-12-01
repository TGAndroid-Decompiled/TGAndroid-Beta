package defpackage;

import java.util.Arrays;
public final class ydf {
    public final vdf a;
    public final Integer b;

    public ydf(pob pobVar) {
        this.a = (vdf) pobVar.b;
        this.b = (Integer) pobVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ydf)) {
            return false;
        }
        ydf ydfVar = (ydf) obj;
        if (r0f.a(this.a, ydfVar.a) && r0f.a(this.b, ydfVar.b) && r0f.a(null, null) && r0f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
