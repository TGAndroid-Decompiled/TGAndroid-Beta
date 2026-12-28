package defpackage;
public final class yt0 implements uv7 {
    public final long a;
    public final uv7[] b;
    public final int c;
    public final ut0 d;

    public yt0(long j, uv7[] uv7VarArr, int i, ut0 ut0Var) {
        this.a = j;
        this.b = uv7VarArr;
        this.c = i;
        this.d = ut0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        xo6 xo6Var;
        int i3 = yv7.y0;
        if (i == i3 && (xo6Var = (xo6) objArr[0]) != null) {
            long j = this.a;
            if (xo6Var.d(j)) {
                j2d j2dVar = (j2d) xo6Var.f(j);
                uv7[] uv7VarArr = this.b;
                if (uv7VarArr[0] != null) {
                    yv7.f(this.c).n(uv7VarArr[0], i3);
                    uv7VarArr[0] = null;
                }
                if (!(j2dVar instanceof k2d)) {
                    j2dVar = null;
                }
                this.d.a(j2dVar);
            }
        }
    }
}
