package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class vu6 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final UUID a;
    public final Uri b;
    public final oq5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final kq5 g;
    public final byte[] h;

    static {
        String str = ifc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public vu6(uu6 uu6Var) {
        boolean z;
        byte[] bArr;
        if (uu6Var.f && uu6Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        kze.p(z);
        UUID uuid = uu6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = uu6Var.b;
        this.c = uu6Var.c;
        this.d = uu6Var.d;
        this.f = uu6Var.f;
        this.e = uu6Var.e;
        this.g = uu6Var.g;
        byte[] bArr2 = uu6Var.h;
        if (bArr2 != null) {
            bArr = Arrays.copyOf(bArr2, bArr2.length);
        } else {
            bArr = null;
        }
        this.h = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vu6)) {
            return false;
        }
        vu6 vu6Var = (vu6) obj;
        if (this.a.equals(vu6Var.a) && Objects.equals(this.b, vu6Var.b) && Objects.equals(this.c, vu6Var.c) && this.d == vu6Var.d && this.f == vu6Var.f && this.e == vu6Var.e && this.g.equals(vu6Var.g) && Arrays.equals(this.h, vu6Var.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int hashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        if (uri != null) {
            i2 = uri.hashCode();
        } else {
            i2 = 0;
        }
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.g.hashCode();
        return Arrays.hashCode(this.h) + ((hashCode3 + ((((((((hashCode2 + ((hashCode + i2) * 31)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.e ? 1 : 0)) * 31)) * 31);
    }
}
