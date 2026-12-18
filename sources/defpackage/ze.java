package defpackage;
public final class ze implements wd {
    public final byte a;
    public final yvc b;
    public final boolean[] c;

    public ze(byte b, yvc yvcVar, boolean[] zArr) {
        this.a = b;
        this.b = yvcVar;
        this.c = zArr;
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                yvcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                yvcVar.a(Boolean.TRUE);
                zArr[0] = true;
                eeVar.dismiss();
                return;
        }
    }
}
