package defpackage;

import java.util.List;
public final class w90 extends j13 {
    public final String a;
    public final String b;
    public final List c;
    public final j13 d;
    public final int e;

    public w90(String str, String str2, List list, j13 j13Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = j13Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j13) {
            w90 w90Var = (w90) ((j13) obj);
            if (this.a.equals(w90Var.a)) {
                String str = w90Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(w90Var.c)) {
                        j13 j13Var = w90Var.d;
                        j13 j13Var2 = this.d;
                        if (j13Var2 != null ? j13Var2.equals(j13Var) : j13Var == null) {
                            if (this.e == w90Var.e) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.a.hashCode() ^ 1000003) * 1000003;
        int i = 0;
        String str = this.b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode3 = (((hashCode2 ^ hashCode) * 1000003) ^ this.c.hashCode()) * 1000003;
        j13 j13Var = this.d;
        if (j13Var != null) {
            i = j13Var.hashCode();
        }
        return ((hashCode3 ^ i) * 1000003) ^ this.e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Exception{type=");
        sb.append(this.a);
        sb.append(", reason=");
        sb.append(this.b);
        sb.append(", frames=");
        sb.append(this.c);
        sb.append(", causedBy=");
        sb.append(this.d);
        sb.append(", overflowCount=");
        return ep9.k(sb, this.e, "}");
    }
}
