package defpackage;

import java.util.List;
public final class w80 {
    public String a;
    public String b;
    public String c;
    public long d;
    public Long e;
    public boolean f;
    public y80 g;
    public x90 h;
    public w90 i;
    public b90 j;
    public List k;
    public int l;
    public byte m;

    public final x80 a() {
        String str;
        String str2;
        y80 y80Var;
        if (this.m == 7 && (str = this.a) != null && (str2 = this.b) != null && (y80Var = this.g) != null) {
            return new x80(str, str2, this.c, this.d, this.e, this.f, y80Var, this.h, this.i, this.j, this.k, this.l);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" generator");
        }
        if (this.b == null) {
            sb.append(" identifier");
        }
        if ((this.m & 1) == 0) {
            sb.append(" startedAt");
        }
        if ((this.m & 2) == 0) {
            sb.append(" crashed");
        }
        if (this.g == null) {
            sb.append(" app");
        }
        if ((this.m & 4) == 0) {
            sb.append(" generatorType");
        }
        qmb.g(et2.n("Missing required properties:", sb));
        return null;
    }
}
