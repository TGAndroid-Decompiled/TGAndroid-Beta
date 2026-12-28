package defpackage;

import java.util.Arrays;
public final class z4i {
    public final String a;
    public final String b;
    public final boolean c;

    public z4i(String str, String str2, boolean z) {
        dvh.f(str);
        this.a = str;
        dvh.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z4i)) {
            return false;
        }
        z4i z4iVar = (z4i) obj;
        if (tth.a(this.a, z4iVar.a) && tth.a(this.b, z4iVar.b) && tth.a(null, null) && this.c == z4iVar.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, 4225, Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str = this.a;
        if (str != null) {
            return str;
        }
        dvh.h(null);
        throw null;
    }
}
