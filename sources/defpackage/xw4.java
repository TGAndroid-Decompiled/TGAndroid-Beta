package defpackage;
public final class xw4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final hh2 e;

    public xw4(String str, String str2, String str3, String str4, hh2 hh2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = hh2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xw4) {
            xw4 xw4Var = (xw4) obj;
            if (this.a.equals(xw4Var.a) && this.b.equals(xw4Var.b) && this.c.equals(xw4Var.c) && this.d.equals(xw4Var.d) && this.e == xw4Var.e) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
