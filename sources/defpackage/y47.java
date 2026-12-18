package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.Arrays;
import java.util.UUID;
public final class y47 {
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
    public final yz5 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final uz5 g;
    public final byte[] h;

    static {
        String str = ovc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public y47(x47 x47Var) {
        boolean z;
        byte[] bArr;
        if (x47Var.f && x47Var.b == null) {
            z = false;
        } else {
            z = true;
        }
        nif.q(z);
        UUID uuid = x47Var.a;
        uuid.getClass();
        this.a = uuid;
        this.b = x47Var.b;
        this.c = x47Var.c;
        this.d = x47Var.d;
        this.f = x47Var.f;
        this.e = x47Var.e;
        this.g = x47Var.g;
        byte[] bArr2 = x47Var.h;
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
        if (!(obj instanceof y47)) {
            return false;
        }
        y47 y47Var = (y47) obj;
        if (this.a.equals(y47Var.a) && Objects.equals(this.b, y47Var.b) && Objects.equals(this.c, y47Var.c) && this.d == y47Var.d && this.f == y47Var.f && this.e == y47Var.e && this.g.equals(y47Var.g) && Arrays.equals(this.h, y47Var.h)) {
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
