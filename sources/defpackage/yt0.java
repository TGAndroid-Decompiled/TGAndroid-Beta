package defpackage;
public final class yt0 implements ax7 {
    public final long a;
    public final ax7[] b;
    public final int c;
    public final ut0 d;

    public yt0(long j, ax7[] ax7VarArr, int i, ut0 ut0Var) {
        this.a = j;
        this.b = ax7VarArr;
        this.c = i;
        this.d = ut0Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sp6 sp6Var;
        int i3 = ex7.y0;
        if (i == i3 && (sp6Var = (sp6) objArr[0]) != null) {
            long j = this.a;
            if (sp6Var.d(j)) {
                d5d d5dVar = (d5d) sp6Var.f(j);
                ax7[] ax7VarArr = this.b;
                if (ax7VarArr[0] != null) {
                    ex7.f(this.c).n(ax7VarArr[0], i3);
                    ax7VarArr[0] = null;
                }
                if (!(d5dVar instanceof e5d)) {
                    d5dVar = null;
                }
                this.d.a(d5dVar);
            }
        }
    }
}
