package defpackage;
public class y0c {
    public final String c;
    public int d;
    public final z0c e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public y0c(z0c z0cVar, String str) {
        this.e = z0cVar;
        this.c = str;
        z0cVar.a++;
    }

    public String toString() {
        String p;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            p = "not done";
        } else {
            p = xz6.p(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(p);
        return sb.toString();
    }
}
