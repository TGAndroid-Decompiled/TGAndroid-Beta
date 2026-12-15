package defpackage;
public class x2c {
    public final String c;
    public int d;
    public final y2c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public x2c(y2c y2cVar, String str) {
        this.e = y2cVar;
        this.c = str;
        y2cVar.a++;
    }

    public String toString() {
        String p;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            p = "not done";
        } else {
            p = d37.p(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(p);
        return sb.toString();
    }
}
