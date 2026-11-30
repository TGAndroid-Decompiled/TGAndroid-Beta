package defpackage;
public final class zfa extends yo {
    public final byte c;
    public final xga d;

    public zfa(xga xgaVar, byte b) {
        this.c = b;
        this.d = xgaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        xga xgaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return xgaVar.C1.J;
            case 1:
                uga ugaVar = xgaVar.H1;
                if (i != ugaVar.x && i != ugaVar.y && i != ugaVar.E && i != ugaVar.G && ugaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return xgaVar.D1.J;
        }
    }
}
