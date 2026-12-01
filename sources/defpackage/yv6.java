package defpackage;
public class yv6 {
    public static final yv6 i = new yv6(new xv6());
    public static final String j = "0";
    public static final String k = "1";
    public static final String l = "2";
    public static final String m = "3";
    public static final String n = "4";
    public static final String o = "5";
    public static final String p = "6";
    public static final String q = "7";
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public yv6(xv6 xv6Var) {
        this.a = jhc.i0(xv6Var.a);
        this.c = jhc.i0(xv6Var.b);
        this.b = xv6Var.a;
        this.d = xv6Var.b;
        this.e = xv6Var.c;
        this.f = xv6Var.d;
        this.g = xv6Var.e;
        this.h = xv6Var.f;
    }

    public final xv6 a() {
        ?? obj = new Object();
        obj.a = this.b;
        obj.b = this.d;
        obj.c = this.e;
        obj.d = this.f;
        obj.e = this.g;
        obj.f = this.h;
        return obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yv6)) {
            return false;
        }
        yv6 yv6Var = (yv6) obj;
        if (this.b == yv6Var.b && this.d == yv6Var.d && this.e == yv6Var.e && this.f == yv6Var.f && this.g == yv6Var.g && this.h == yv6Var.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j2 = this.b;
        long j3 = this.d;
        return (((((((((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0);
    }
}
