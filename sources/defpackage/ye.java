package defpackage;
public final class ye implements vd {
    public final byte a;
    public final zmc b;
    public final boolean[] c;

    public ye(byte b, zmc zmcVar, boolean[] zArr) {
        this.a = b;
        this.b = zmcVar;
        this.c = zArr;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                zmcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                zmcVar.a(Boolean.TRUE);
                zArr[0] = true;
                deVar.dismiss();
                return;
        }
    }
}
