package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.List;
public final class ww6 {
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
    public final tw6 c;
    public final nw6 d;
    public final List e;
    public final String f;
    public final is5 g;
    public final long h;

    static {
        String str = gic.a;
        i = "0";
        j = "1";
        k = "2";
        l = "3";
        m = "4";
        n = "5";
        o = "6";
        p = "7";
    }

    public ww6(Uri uri, String str, tw6 tw6Var, nw6 nw6Var, List list, String str2, is5 is5Var, long j2) {
        this.a = uri;
        this.b = ik7.n(str);
        this.c = tw6Var;
        this.d = nw6Var;
        this.e = list;
        this.f = str2;
        this.g = is5Var;
        fs5 p2 = is5.p();
        for (int i2 = 0; i2 < is5Var.size(); i2++) {
            ax6 ax6Var = (ax6) is5Var.get(i2);
            ?? obj = new Object();
            obj.a = ax6Var.a;
            obj.b = ax6Var.b;
            obj.c = ax6Var.c;
            obj.d = ax6Var.d;
            obj.e = ax6Var.e;
            obj.f = ax6Var.f;
            obj.g = ax6Var.g;
            p2.c(new ax6(obj));
        }
        p2.f();
        this.h = j2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ww6) {
                ww6 ww6Var = (ww6) obj;
                if (this.a.equals(ww6Var.a) && Objects.equals(this.b, ww6Var.b) && Objects.equals(this.c, ww6Var.c) && Objects.equals(this.d, ww6Var.d) && this.e.equals(ww6Var.e) && Objects.equals(this.f, ww6Var.f) && this.g.equals(ww6Var.g) && this.h == ww6Var.h) {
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
        tw6 tw6Var = this.c;
        if (tw6Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = tw6Var.hashCode();
        }
        int i4 = (i3 + hashCode2) * 31;
        nw6 nw6Var = this.d;
        if (nw6Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = nw6Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((i4 + hashCode3) * 31)) * 31;
        String str2 = this.f;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return (int) (((this.g.hashCode() + ((hashCode5 + i2) * 31)) * 31 * 31) + this.h);
    }
}
