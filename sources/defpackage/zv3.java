package defpackage;
public final class zv3 extends ho {
    public final byte e0;
    public final hw3 f0;

    public zv3(hw3 hw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = hw3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        hw3 hw3Var = this.f0;
        switch (b) {
            case 0:
                hw3Var.invalidate();
                return;
            default:
                hw3Var.invalidate();
                return;
        }
    }
}
