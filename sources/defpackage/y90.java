package defpackage;

import java.util.List;
public final class y90 extends r03 {
    public final String a;
    public final String b;
    public final List c;
    public final r03 d;
    public final int e;

    public y90(String str, String str2, List list, r03 r03Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = r03Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof r03) {
            y90 y90Var = (y90) ((r03) obj);
            if (this.a.equals(y90Var.a)) {
                String str = y90Var.b;
                String str2 = this.b;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.c.equals(y90Var.c)) {
                        r03 r03Var = y90Var.d;
                        r03 r03Var2 = this.d;
                        if (r03Var2 != null ? r03Var2.equals(r03Var) : r03Var == null) {
                            if (this.e == y90Var.e) {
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
        r03 r03Var = this.d;
        if (r03Var != null) {
            i = r03Var.hashCode();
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
        return mk9.l(sb, this.e, "}");
    }
}
