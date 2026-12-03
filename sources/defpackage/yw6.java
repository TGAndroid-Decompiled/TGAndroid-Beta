package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class yw6 {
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
    public final vw6 c;
    public final pw6 d;
    public final List e;
    public final String f;
    public final ks5 g;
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

    public yw6(Uri uri, String str, vw6 vw6Var, pw6 pw6Var, List list, String str2, ks5 ks5Var, long j2) {
        this.a = uri;
        this.b = jk7.n(str);
        this.c = vw6Var;
        this.d = pw6Var;
        this.e = list;
        this.f = str2;
        this.g = ks5Var;
        hs5 p2 = ks5.p();
        for (int i2 = 0; i2 < ks5Var.size(); i2++) {
            cx6 cx6Var = (cx6) ks5Var.get(i2);
            ?? obj = new Object();
            obj.a = cx6Var.a;
            obj.b = cx6Var.b;
            obj.c = cx6Var.c;
            obj.d = cx6Var.d;
            obj.e = cx6Var.e;
            obj.f = cx6Var.f;
            obj.g = cx6Var.g;
            p2.c(new cx6(obj));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yw6) {
                yw6 yw6Var = (yw6) obj;
                if (this.a.equals(yw6Var.a) && Objects.equals(this.b, yw6Var.b) && Objects.equals(this.c, yw6Var.c) && Objects.equals(this.d, yw6Var.d) && this.e.equals(yw6Var.e) && Objects.equals(this.f, yw6Var.f) && this.g.equals(yw6Var.g) && this.h == yw6Var.h) {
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
        vw6 vw6Var = this.c;
        if (vw6Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = vw6Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        pw6 pw6Var = this.d;
        if (pw6Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = pw6Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
