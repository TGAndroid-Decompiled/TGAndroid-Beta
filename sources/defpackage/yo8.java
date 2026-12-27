package defpackage;
public final class yo8 extends rp {
    public final byte b;
    public final bp8 c;

    public yo8(bp8 bp8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = bp8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = bp8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        bp8 bp8Var = this.c;
        switch (b) {
            case 0:
                bp8Var.r = f;
                ((bp8) obj).invalidate();
                return;
            default:
                bp8Var.n = f;
                ((bp8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        bp8 bp8Var = this.c;
        switch (b) {
            case 0:
                bp8 bp8Var2 = (bp8) obj;
                return Float.valueOf(bp8Var.r);
            default:
                bp8 bp8Var3 = (bp8) obj;
                return Float.valueOf(bp8Var.n);
        }
    }
}
