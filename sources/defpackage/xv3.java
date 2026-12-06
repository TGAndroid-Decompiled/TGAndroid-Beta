package defpackage;
public final class xv3 extends zn {
    public final byte e0;
    public final fw3 f0;

    public xv3(fw3 fw3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = fw3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        fw3 fw3Var = this.f0;
        switch (b) {
            case 0:
                fw3Var.invalidate();
                return;
            default:
                fw3Var.invalidate();
                return;
        }
    }
}
