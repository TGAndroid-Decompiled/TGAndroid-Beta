package defpackage;
public final class ye implements vd {
    public final byte a;
    public final xmc b;
    public final boolean[] c;

    public ye(byte b, xmc xmcVar, boolean[] zArr) {
        this.a = b;
        this.b = xmcVar;
        this.c = zArr;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        xmc xmcVar = this.b;
        switch (b) {
            case 0:
                xmcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                xmcVar.a(Boolean.TRUE);
                zArr[0] = true;
                deVar.dismiss();
                return;
        }
    }
}
