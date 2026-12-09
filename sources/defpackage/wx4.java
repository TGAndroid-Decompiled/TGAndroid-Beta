package defpackage;
public final class wx4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final xi2 e;

    public wx4(String str, String str2, String str3, String str4, xi2 xi2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = xi2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wx4) {
            wx4 wx4Var = (wx4) obj;
            if (this.a.equals(wx4Var.a) && this.b.equals(wx4Var.b) && this.c.equals(wx4Var.c) && this.d.equals(wx4Var.d) && this.e == wx4Var.e) {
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
