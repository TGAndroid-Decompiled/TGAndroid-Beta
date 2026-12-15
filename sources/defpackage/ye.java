package defpackage;
public final class ye implements vd {
    public final byte a;
    public final qmc b;
    public final boolean[] c;

    public ye(byte b, qmc qmcVar, boolean[] zArr) {
        this.a = b;
        this.b = qmcVar;
        this.c = zArr;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                qmcVar.a(Boolean.TRUE);
                zArr[0] = true;
                deVar.dismiss();
                return;
        }
    }
}
