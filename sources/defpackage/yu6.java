package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class yu6 {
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
    public final vu6 c;
    public final pu6 d;
    public final List e;
    public final String f;
    public final kq5 g;
    public final long h;

    static {
        String str = ifc.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public yu6(Uri uri, String str, vu6 vu6Var, pu6 pu6Var, List list, String str2, kq5 kq5Var, long j2) {
        this.a = uri;
        this.b = hi7.n(str);
        this.c = vu6Var;
        this.d = pu6Var;
        this.e = list;
        this.f = str2;
        this.g = kq5Var;
        hq5 p2 = kq5.p();
        for (int i2 = 0; i2 < kq5Var.size(); i2++) {
            cv6 cv6Var = (cv6) kq5Var.get(i2);
            ?? obj = new Object();
            obj.a = cv6Var.a;
            obj.b = cv6Var.b;
            obj.c = cv6Var.c;
            obj.d = cv6Var.d;
            obj.e = cv6Var.e;
            obj.f = cv6Var.f;
            obj.g = cv6Var.g;
            p2.c(new cv6(obj));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yu6) {
                yu6 yu6Var = (yu6) obj;
                if (this.a.equals(yu6Var.a) && Objects.equals(this.b, yu6Var.b) && Objects.equals(this.c, yu6Var.c) && Objects.equals(this.d, yu6Var.d) && this.e.equals(yu6Var.e) && Objects.equals(this.f, yu6Var.f) && this.g.equals(yu6Var.g) && this.h == yu6Var.h) {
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
        vu6 vu6Var = this.c;
        if (vu6Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = vu6Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        pu6 pu6Var = this.d;
        if (pu6Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = pu6Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
