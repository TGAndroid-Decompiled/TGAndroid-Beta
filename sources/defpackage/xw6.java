package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class xw6 {
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public final Uri a;
    public final String b;
    public final uw6 c;
    public final ow6 d;
    public final List e;
    public final String f;
    public final js5 g;
    public final long h;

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

    public xw6(Uri uri, String str, uw6 uw6Var, ow6 ow6Var, List list, String str2, js5 js5Var, long j2) {
        this.a = uri;
        this.b = jk7.n(str);
        this.c = uw6Var;
        this.d = ow6Var;
        this.e = list;
        this.f = str2;
        this.g = js5Var;
        gs5 p2 = js5.p();
        for (int i2 = 0; i2 < js5Var.size(); i2++) {
            bx6 bx6Var = (bx6) js5Var.get(i2);
            ?? obj = new Object();
            obj.a = bx6Var.a;
            obj.b = bx6Var.b;
            obj.c = bx6Var.c;
            obj.d = bx6Var.d;
            obj.e = bx6Var.e;
            obj.f = bx6Var.f;
            obj.g = bx6Var.g;
            p2.c(new bx6(obj));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof xw6) {
                xw6 xw6Var = (xw6) obj;
                if (this.a.equals(xw6Var.a) && Objects.equals(this.b, xw6Var.b) && Objects.equals(this.c, xw6Var.c) && Objects.equals(this.d, xw6Var.d) && this.e.equals(xw6Var.e) && Objects.equals(this.f, xw6Var.f) && this.g.equals(xw6Var.g) && this.h == xw6Var.h) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = this.a.hashCode() * 31;
        int i2 = 0;
        String str = this.b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i3 = (hashCode4 + hashCode) * 31;
        uw6 uw6Var = this.c;
        if (uw6Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = uw6Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        ow6 ow6Var = this.d;
        if (ow6Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = ow6Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
