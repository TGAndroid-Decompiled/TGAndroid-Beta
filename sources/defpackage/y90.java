package defpackage;
public final class y90 {
    public long a;
    public String b;
    public String c;
    public long d;
    public int e;
    public byte f;

    public final z90 a() {
        String str;
        if (this.f == 7 && (str = this.b) != null) {
            return new z90(str, this.e, this.c, this.a, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f & 1) == 0) {
            sb.append(" pc");
        }
        if (this.b == null) {
            sb.append(" symbol");
        }
        if ((this.f & 2) == 0) {
            sb.append(" offset");
        }
        if ((this.f & 4) == 0) {
            sb.append(" importance");
        }
        knb.g(wt2.o("Missing required properties:", sb));
        return null;
    }
}
