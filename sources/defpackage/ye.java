package defpackage;
public final class ye implements vd {
    public final byte a;
    public final cnc b;
    public final boolean[] c;

    public ye(byte b, cnc cncVar, boolean[] zArr) {
        this.a = b;
        this.b = cncVar;
        this.c = zArr;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                cncVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                cncVar.a(Boolean.TRUE);
                zArr[0] = true;
                deVar.dismiss();
                return;
        }
    }
}
