package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
public final class zi8 implements gj7 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public zi8(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    public static zi8 d(h48 h48Var) {
        int m = h48Var.m();
        String n = rj7.n(h48Var.y(h48Var.m(), StandardCharsets.US_ASCII));
        String y = h48Var.y(h48Var.m(), StandardCharsets.UTF_8);
        int m2 = h48Var.m();
        int m3 = h48Var.m();
        int m4 = h48Var.m();
        int m5 = h48Var.m();
        int m6 = h48Var.m();
        byte[] bArr = new byte[m6];
        h48Var.k(0, m6, bArr);
        return new zi8(m, n, y, m2, m3, m4, m5, bArr);
    }

    @Override
    public final qq4 a() {
        return null;
    }

    @Override
    public final void b(cx6 cx6Var) {
        cx6Var.a(this.a, this.h);
    }

    @Override
    public final byte[] c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zi8.class == obj.getClass()) {
                zi8 zi8Var = (zi8) obj;
                if (this.a == zi8Var.a && this.b.equals(zi8Var.b) && this.c.equals(zi8Var.c) && this.d == zi8Var.d && this.e == zi8Var.e && this.f == zi8Var.f && this.g == zi8Var.g && Arrays.equals(this.h, zi8Var.h)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((os2.k(os2.k((527 + this.a) * 31, 31, this.b), 31, this.c) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }
}
