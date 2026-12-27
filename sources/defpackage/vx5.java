package defpackage;

import java.util.Arrays;
public final class vx5 implements kt7 {
    public final byte[] a;
    public final String b;
    public final String c;

    public vx5(byte[] bArr, String str, String str2) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    @Override
    public final cx4 a() {
        return null;
    }

    @Override
    public final void b(r67 r67Var) {
        String str = this.b;
        if (str != null) {
            r67Var.a = str;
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
        if (obj != null && vx5.class == obj.getClass()) {
            return Arrays.equals(this.a, ((vx5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public final String toString() {
        return ayb.j(ayb.m("ICY: title=\"", this.b, "\", url=\"", this.c, "\", rawMetadata.length=\""), this.a.length, "\"");
    }
}
