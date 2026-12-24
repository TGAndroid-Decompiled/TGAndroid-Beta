package defpackage;
public final class ye implements vd {
    public final byte a;
    public final cqc b;
    public final boolean[] c;

    public ye(byte b, cqc cqcVar, boolean[] zArr) {
        this.a = b;
        this.b = cqcVar;
        this.c = zArr;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                cqcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                cqcVar.a(Boolean.TRUE);
                zArr[0] = true;
                deVar.dismiss();
                return;
        }
    }
}
