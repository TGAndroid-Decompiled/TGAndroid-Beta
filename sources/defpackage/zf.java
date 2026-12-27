package defpackage;
public final class zf implements ve {
    public final byte a;
    public final qhe b;
    public final boolean[] c;

    public zf(byte b, qhe qheVar, boolean[] zArr) {
        this.a = b;
        this.b = qheVar;
        this.c = zArr;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        boolean[] zArr = this.c;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                qheVar.a(Boolean.valueOf(zArr[0]));
                return;
            default:
                qheVar.a(Boolean.TRUE);
                zArr[0] = true;
                dfVar.dismiss();
                return;
        }
    }
}
