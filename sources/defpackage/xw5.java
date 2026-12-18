package defpackage;

import java.util.Arrays;
public final class xw5 implements cs7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public xw5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final ew4 a() {
        return null;
    }

    @Override
    public final void b(m57 m57Var) {
        String str = this.b;
        if (str != null) {
            m57Var.a = str;
        }
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xw5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((xw5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return cyb.h(cyb.j("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
