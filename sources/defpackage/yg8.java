package defpackage;
public final class yg8 extends so {
    public final byte b;
    public final bh8 c;

    public yg8(bh8 bh8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = bh8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = bh8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        bh8 bh8Var = this.c;
        switch (b) {
            case 0:
                bh8Var.r = f;
                ((bh8) obj).invalidate();
                return;
            default:
                bh8Var.n = f;
                ((bh8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        bh8 bh8Var = this.c;
        switch (b) {
            case 0:
                bh8 bh8Var2 = (bh8) obj;
                return Float.valueOf(bh8Var.r);
            default:
                bh8 bh8Var3 = (bh8) obj;
                return Float.valueOf(bh8Var.n);
        }
    }
}
