package defpackage;
public final class yc1 extends ho {
    public final byte e0;
    public final zc1 f0;

    public yc1(zc1 zc1Var, byte b) {
        super(true, false, false);
        this.e0 = b;
        this.f0 = zc1Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        zc1 zc1Var = this.f0;
        switch (b) {
            case 0:
                zc1Var.invalidateSelf();
                return;
            default:
                zc1Var.invalidateSelf();
                return;
        }
    }
}
