package defpackage;
public final class yu3 extends io {
    public final byte e0;
    public final gv3 f0;

    public yu3(gv3 gv3Var, byte b) {
        super(false, false, false);
        this.e0 = b;
        this.f0 = gv3Var;
    }

    @Override
    public final void invalidateSelf() {
        byte b = this.e0;
        gv3 gv3Var = this.f0;
        switch (b) {
            case 0:
                gv3Var.invalidate();
                return;
            default:
                gv3Var.invalidate();
                return;
        }
    }
}
