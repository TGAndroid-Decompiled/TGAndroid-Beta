package defpackage;
public final class zl2 {
    public final String a;
    public final String b;

    public zl2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zl2) {
            zl2 zl2Var = (zl2) obj;
            if (this.a.equals(zl2Var.a) && this.b.equals(zl2Var.b)) {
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
