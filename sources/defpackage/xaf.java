package defpackage;

import java.util.Arrays;
public final class xaf {
    public final String a;
    public final String b;
    public final boolean c;

    public xaf(String str, String str2, boolean z) {
        hze.f(str);
        this.a = str;
        hze.f(str2);
        this.b = str2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xaf)) {
            return false;
        }
        xaf xafVar = (xaf) obj;
        if (fye.a(this.a, xafVar.a) && fye.a(this.b, xafVar.b) && fye.a(null, null) && this.c == xafVar.c) {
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
        hze.h(null);
        throw null;
    }
}
