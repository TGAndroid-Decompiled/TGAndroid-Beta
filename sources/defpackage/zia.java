package defpackage;
public final class zia extends kp {
    public final byte c;
    public final yja d;

    public zia(yja yjaVar, byte b) {
        this.c = b;
        this.d = yjaVar;
    }

    @Override
    public final int i(int i) {
        byte b = this.c;
        yja yjaVar = this.d;
        switch (b) {
            case 0:
                if (i != 0) {
                    return 1;
                }
                return yjaVar.y1.J;
            case 1:
                vja vjaVar = yjaVar.D1;
                if (i != vjaVar.x && i != vjaVar.y && i != vjaVar.E && i != vjaVar.G && vjaVar.d(i) != 0) {
                    return 1;
                }
                return 4;
            default:
                if (i != 0) {
                    return 1;
                }
                return yjaVar.z1.J;
        }
    }
}
