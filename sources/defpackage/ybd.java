package defpackage;

import java.util.Arrays;
public final class ybd implements xo {
    public static final ybd c;
    public final boolean a;
    public final String b;

    static {
        nmb nmbVar = new nmb((byte) 9, false);
        nmbVar.b = Boolean.FALSE;
        c = new ybd(nmbVar);
    }

    public ybd(nmb nmbVar) {
        this.a = ((Boolean) nmbVar.b).booleanValue();
        this.b = (String) nmbVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ybd)) {
            return false;
        }
        ybd ybdVar = (ybd) obj;
        if (fye.a(null, null) && this.a == ybdVar.a && fye.a(this.b, ybdVar.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{null, Boolean.valueOf(this.a), this.b});
    }
}
