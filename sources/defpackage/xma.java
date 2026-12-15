package defpackage;
public final class xma extends yp {
    public final byte c;
    public final wna d;

    public xma(wna wnaVar, byte b) {
        this.c = b;
        this.d = wnaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        wna wnaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return wnaVar.y1.J;
            case 1:
                tna tnaVar = wnaVar.D1;
                if (i != tnaVar.x && i != tnaVar.y && i != tnaVar.E && i != tnaVar.G && tnaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return wnaVar.z1.J;
        }
    }
}
