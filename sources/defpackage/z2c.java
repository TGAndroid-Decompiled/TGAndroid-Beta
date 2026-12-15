package defpackage;
public class z2c {
    public final String c;
    public int d;
    public final a3c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public z2c(a3c a3cVar, String str) {
        this.e = a3cVar;
        this.c = str;
        a3cVar.a++;
    }

    public String toString() {
        String p;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            p = "not done";
        } else {
            p = e37.p(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(p);
        return sb.toString();
    }
}
