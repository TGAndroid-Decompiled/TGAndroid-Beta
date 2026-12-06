package defpackage;
public final class zv5 extends gq5 {
    public final String b;
    public final String c;
    public final String d;

    public zv5(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && zv5.class == obj.getClass()) {
                zv5 zv5Var = (zv5) obj;
                if (this.c.equals(zv5Var.c) && this.b.equals(zv5Var.b) && this.d.equals(zv5Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode() + gu2.i(gu2.i(527, 31, this.b), 31, this.c);
    }

    @Override
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
