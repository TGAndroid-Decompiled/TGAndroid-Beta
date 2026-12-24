package defpackage;
public final class wf3 extends cg3 implements Comparable {
    public final int e;
    public final int f;

    public wf3(int i, sec secVar, int i2, zf3 zf3Var, int i3) {
        super(i, secVar, i2);
        int i4;
        this.e = j47.c(i3, zf3Var.B0) ? 1 : 0;
        is4 is4Var = this.d;
        int i5 = is4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = is4Var.B) != -1) {
            i6 = i5 * i4;
        }
        this.f = i6;
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((wf3) obj).f);
    }
}
