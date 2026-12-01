package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.ArrayList;
public final class zj5 {
    public final String a;
    public final Uri b;
    public final Uri c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final ArrayList h;
    public final boolean i;
    public final long j;
    public final long k;
    public final or5 l;
    public final or5 m;
    public final zd9 n;
    public final boolean o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final String t;

    public zj5(String str, Uri uri, Uri uri2, long j, long j2, long j3, long j4, ArrayList arrayList, boolean z, long j5, long j6, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z2, String str2, String str3, long j7, long j8, String str4) {
        u1f.f(uri == null ? uri2 != null : uri2 == null);
        this.a = str;
        this.b = uri;
        this.c = uri2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = arrayList;
        this.i = z;
        this.j = j5;
        this.k = j6;
        this.l = or5.q(arrayList2);
        this.m = or5.q(arrayList3);
        this.n = or5.w(new i13((byte) 25), arrayList4);
        this.o = z2;
        this.p = str2;
        this.q = str3;
        this.r = j7;
        this.s = j8;
        this.t = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof zj5) {
                zj5 zj5Var = (zj5) obj;
                if (this.d == zj5Var.d && this.e == zj5Var.e && this.f == zj5Var.f && this.g == zj5Var.g && this.i == zj5Var.i && this.j == zj5Var.j && this.k == zj5Var.k && this.o == zj5Var.o && this.r == zj5Var.r && this.s == zj5Var.s && this.a.equals(zj5Var.a) && Objects.equals(this.b, zj5Var.b) && Objects.equals(this.c, zj5Var.c) && this.h.equals(zj5Var.h) && Objects.equals(this.l, zj5Var.l) && Objects.equals(this.m, zj5Var.m) && Objects.equals(this.n, zj5Var.n) && Objects.equals(this.p, zj5Var.p) && Objects.equals(this.q, zj5Var.q) && Objects.equals(this.t, zj5Var.t)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), this.h, Boolean.valueOf(this.i), Long.valueOf(this.j), Long.valueOf(this.k), this.l, this.m, this.n, Boolean.valueOf(this.o), this.p, this.q, Long.valueOf(this.r), Long.valueOf(this.s), this.t);
    }
}
