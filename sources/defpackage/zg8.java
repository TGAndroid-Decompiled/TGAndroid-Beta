package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class zg8 implements di7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public zg8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static zg8 d(i18 i18Var) {
        int m = i18Var.m();
        String n = oi7.n(i18Var.y(i18Var.m(), StandardCharsets.US_ASCII));
        String y = i18Var.y(i18Var.m(), StandardCharsets.UTF_8);
        int m2 = i18Var.m();
        int m3 = i18Var.m();
        int m4 = i18Var.m();
        int m5 = i18Var.m();
        int m6 = i18Var.m();
        byte[] bArr = new byte[m6];
        i18Var.k(0, m6, bArr);
        return new zg8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final np4 a() {
        return null;
    }

    @Override
    public final void b(rv6 rv6Var) {
        rv6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zg8.class == obj.getClass()) {
                zg8 zg8Var = (zg8) obj;
                if (this.a == zg8Var.a && this.b.equals(zg8Var.b) && this.c.equals(zg8Var.c) && this.d == zg8Var.d && this.e == zg8Var.e && this.f == zg8Var.f && this.g == zg8Var.g && Arrays.equals(this.h, zg8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((ls2.j(ls2.j((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
