package defpackage;

import j$.util.Objects;
public final class wr2 extends iy5 {
    public final String b;
    public final String c;
    public final String d;

    public wr2(String str, String str2, String str3) {
        super("COMM");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && wr2.class == obj.getClass()) {
                wr2 wr2Var = (wr2) obj;
                if (this.c.equals(wr2Var.c) && this.b.equals(wr2Var.b) && Objects.equals(this.d, wr2Var.d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int k = ax2.k(ax2.k(527, 31, this.b), 31, this.c);
        String str = this.d;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return k + i;
    }

    @Override
    public final String toString() {
        return this.a + ": language=" + this.b + ", description=" + this.c + ", text=" + this.d;
    }
}
