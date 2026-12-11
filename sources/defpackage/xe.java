package defpackage;
public final class xe implements ud {
    public final byte a;
    public final xkc b;
    public final boolean[] c;

    public xe(byte b, xkc xkcVar, boolean[] zArr) {
        this.a = b;
        this.b = xkcVar;
        this.c = zArr;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                xkcVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                xkcVar.a(Boolean.TRUE);
                zArr[0] = true;
                ceVar.dismiss();
                return;
        }
    }
}
