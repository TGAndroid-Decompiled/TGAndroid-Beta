package defpackage;
public class wqe {
    public final String c;
    public int d;
    public final xqe e;
    public long b = -1;
    public final long a = System.currentTimeMillis();

    public wqe(xqe xqeVar, String str) {
        this.e = xqeVar;
        this.c = str;
        xqeVar.a++;
    }

    public String toString() {
        String r;
        StringBuilder sb = new StringBuilder(this.c);
        sb.append(": ");
        if (this.b < 0) {
            r = "not done";
        } else {
            r = zt6.r(new StringBuilder(), this.b - this.a, "ms");
        }
        sb.append(r);
        return sb.toString();
    }
}
