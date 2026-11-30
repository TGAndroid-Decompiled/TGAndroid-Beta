package defpackage;
public final class zt3 extends gn {
    public final byte e0;
    public final hu3 f0;

    public zt3(hu3 hu3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = hu3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        hu3 hu3Var = this.f0;
        switch (b) {
            case 0:
                hu3Var.invalidate();
                return;
            default:
                hu3Var.invalidate();
                return;
        }
    }
}
