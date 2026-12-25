package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class y57 {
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
    public final v57 c;
    public final p57 d;
    public final List e;
    public final String f;
    public final x06 g;
    public final long h;

    static {
        String str = swc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public y57(Uri uri, String str, v57 v57Var, p57 p57Var, List list, String str2, x06 x06Var, long j2) {
        this.a = uri;
        this.b = lt7.n(str);
        this.c = v57Var;
        this.d = p57Var;
        this.e = list;
        this.f = str2;
        this.g = x06Var;
        v06 p2 = x06.p();
        for (int i2 = 0; i2 < x06Var.size(); i2++) {
            c67 c67Var = (c67) x06Var.get(i2);
            ?? obj = new Object();
            obj.a = c67Var.a;
            obj.b = c67Var.b;
            obj.c = c67Var.c;
            obj.d = c67Var.d;
            obj.e = c67Var.e;
            obj.f = c67Var.f;
            obj.g = c67Var.g;
            p2.c(new c67(obj));
        }
        p2.g();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof y57) {
                y57 y57Var = (y57) obj;
                if (this.a.equals(y57Var.a) && Objects.equals(this.b, y57Var.b) && Objects.equals(this.c, y57Var.c) && Objects.equals(this.d, y57Var.d) && this.e.equals(y57Var.e) && Objects.equals(this.f, y57Var.f) && this.g.equals(y57Var.g) && this.h == y57Var.h) {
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
        v57 v57Var = this.c;
        if (v57Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = v57Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        p57 p57Var = this.d;
        if (p57Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = p57Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
