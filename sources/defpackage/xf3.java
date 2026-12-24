package defpackage;
public final class xf3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public xf3(is4 is4Var, int i) {
        this.a = (is4Var.e & 1) != 0;
        this.b = j47.c(i, false);
    }

    @Override
    public final int compareTo(Object obj) {
        xf3 xf3Var = (xf3) obj;
        return yr2.a.c(this.b, xf3Var.b).c(this.a, xf3Var.a).e();
    }
}
