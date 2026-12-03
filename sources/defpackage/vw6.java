package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class vw6 {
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
    public final os5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final ks5 g;
    public final byte[] h;

    static {
        String str = hic.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public vw6(uw6 uw6Var) {
        boolean z;
        byte[] bArr;
        if (uw6Var.f && uw6Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        v2f.p(z);
        UUID uuid = uw6Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = uw6Var.b;
        this.c = uw6Var.c;
        this.d = uw6Var.d;
        this.f = uw6Var.f;
        this.e = uw6Var.e;
        this.g = uw6Var.g;
        byte[] bArr2 = uw6Var.h;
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
        if (!(obj instanceof vw6)) {
            return false;
        }
        vw6 vw6Var = (vw6) obj;
        if (this.a.equals(vw6Var.a) && Objects.equals(this.b, vw6Var.b) && Objects.equals(this.c, vw6Var.c) && this.d == vw6Var.d && this.f == vw6Var.f && this.e == vw6Var.e && this.g.equals(vw6Var.g) && Arrays.equals(this.h, vw6Var.h)) {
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
