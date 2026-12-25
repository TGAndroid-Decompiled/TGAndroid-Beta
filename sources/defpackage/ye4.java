package defpackage;

import j$.util.Objects;
public final class ye4 {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final int h;
    public final rq2 i;
    public final int j;
    public final int k;
    public final int l;
    public final String m;
    public final String n;
    public final byte o;
    public final ve4 p;
    public final zp9 q;

    public ye4(zp9 zp9Var, long j, long j2, int i, int i2, int i3, String str, String str2, int i4, rq2 rq2Var, int i5, int i6, int i7, String str3, String str4, int i8, ve4 ve4Var) {
        this.q = zp9Var;
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = rq2Var;
        this.j = i5;
        this.k = i6;
        this.l = i7;
        this.m = str3;
        this.n = str4;
        this.o = i8;
        this.p = ve4Var;
        a(str2, i8, zp9Var, 1);
        a(str4, i8, zp9Var, 2);
    }

    public static void a(String str, int i, zp9 zp9Var, int i2) {
        String str2;
        if (str != null && i != 1) {
            boolean z = false;
            zv4 listIterator = zp9Var.listIterator(0);
            while (listIterator.hasNext()) {
                xe4 xe4Var = (xe4) listIterator.next();
                if (i2 == 1) {
                    str2 = xe4Var.d;
                } else {
                    str2 = xe4Var.e;
                }
                if (str2 == null) {
                    if (!z) {
                        z = true;
                    } else {
                        return;
                    }
                } else if (!z) {
                    z = true;
                } else {
                    return;
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ye4) {
                ye4 ye4Var = (ye4) obj;
                if (Objects.equals(this.q, ye4Var.q) && this.a == ye4Var.a && this.b == ye4Var.b && this.c == ye4Var.c && this.d == ye4Var.d && this.e == ye4Var.e && Objects.equals(this.f, ye4Var.f) && Objects.equals(this.g, ye4Var.g) && this.h == ye4Var.h && Objects.equals(this.i, ye4Var.i) && this.j == ye4Var.j && this.k == ye4Var.k && this.l == ye4Var.l && Objects.equals(this.m, ye4Var.m) && Objects.equals(this.n, ye4Var.n) && this.o == ye4Var.o && this.p == ye4Var.p) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = Objects.hashCode(this.f);
        int hashCode2 = Objects.hashCode(this.g);
        int hashCode3 = Objects.hashCode(this.i);
        int hashCode4 = Objects.hashCode(this.m);
        int hashCode5 = Objects.hashCode(this.n);
        return Objects.hashCode(this.p) + ((((hashCode5 + ((hashCode4 + ((((((((hashCode3 + ((((hashCode2 + ((hashCode + (((((((((((Objects.hashCode(this.q) * 31) + ((int) this.a)) * 31) + ((int) this.b)) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31)) * 31)) * 31) + this.h) * 31)) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31)) * 31)) * 31) + this.o) * 31);
    }
}
