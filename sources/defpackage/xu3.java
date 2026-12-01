package defpackage;
public final class xu3 extends gn {
    public final byte e0;
    public final fv3 f0;

    public xu3(fv3 fv3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = fv3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        fv3 fv3Var = this.f0;
        switch (b) {
            case 0:
                fv3Var.invalidate();
                return;
            default:
                fv3Var.invalidate();
                return;
        }
    }
}
