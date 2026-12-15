package defpackage;
public class zy6 {
    public static final zy6 i = new zy6(new yy6());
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

    public zy6(yy6 yy6Var) {
        this.a = nmc.i0(yy6Var.a);
        this.c = nmc.i0(yy6Var.b);
        this.b = yy6Var.a;
        this.d = yy6Var.b;
        this.e = yy6Var.c;
        this.f = yy6Var.d;
        this.g = yy6Var.e;
        this.h = yy6Var.f;
    }

    public final yy6 a() {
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
        if (!(obj instanceof zy6)) {
            return false;
        }
        zy6 zy6Var = (zy6) obj;
        if (this.b == zy6Var.b && this.d == zy6Var.d && this.e == zy6Var.e && this.f == zy6Var.f && this.g == zy6Var.g && this.h == zy6Var.h) {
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
