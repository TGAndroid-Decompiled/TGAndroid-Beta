package defpackage;
public final class xhb implements a38 {
    public final boolean[] a;
    public final d01[] b;

    public xhb(boolean[] zArr, d01[] d01VarArr) {
        this.a = zArr;
        this.b = d01VarArr;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        d01 d01Var;
        if (i == e38.G3 && this.a[0] && (d01Var = this.b[0]) != null) {
            d01Var.dismiss();
        }
    }
}
