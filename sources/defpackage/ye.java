package defpackage;
public final class ye implements vd {
    public final byte a;
    public final glc b;
    public final boolean[] c;

    public ye(byte b, glc glcVar, boolean[] zArr) {
        this.a = b;
        this.b = glcVar;
        this.c = zArr;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        glc glcVar = this.b;
        switch (b) {
            case 0:
                glcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                glcVar.a(Boolean.TRUE);
                zArr[0] = true;
                deVar.dismiss();
                return;
        }
    }
}
