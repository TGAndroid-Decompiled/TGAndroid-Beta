package defpackage;
public final class zo8 {
    public final String a;
    public final String b;
    public final int c;

    public zo8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zo8) {
            zo8 zo8Var = (zo8) obj;
            if (this.a.equals(zo8Var.a) && this.b.equals(zo8Var.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }
}
