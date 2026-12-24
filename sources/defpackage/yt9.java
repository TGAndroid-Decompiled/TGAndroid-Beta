package defpackage;
public final class yt9 implements f38 {
    public final j38 a;
    public final int b;
    public final boolean c;
    public final kyc d;

    public yt9(j38 j38Var, int i, boolean z, kyc kycVar) {
        this.a = j38Var;
        this.b = i;
        this.c = z;
        this.d = kycVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, j38.L3);
        zu9 l0 = zu9.l0(this.b, this.c);
        if (l0 != null) {
            this.d.a(l0);
        }
    }
}
