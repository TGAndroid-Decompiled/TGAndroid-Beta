package defpackage;
public final class vua extends zp {
    public final byte c;
    public final tva d;

    public vua(tva tvaVar, byte b) {
        this.c = b;
        this.d = tvaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        tva tvaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return tvaVar.B1.J;
            case 1:
                qva qvaVar = tvaVar.G1;
                if (i != qvaVar.x && i != qvaVar.y && i != qvaVar.H && i != qvaVar.J && qvaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return tvaVar.C1.J;
        }
    }
}
