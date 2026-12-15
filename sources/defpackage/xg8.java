package defpackage;
public final class xg8 extends so {
    public final byte b;
    public final ah8 c;

    public xg8(ah8 ah8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ah8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = ah8Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        ah8 ah8Var = this.c;
        switch (b) {
            case 0:
                ah8Var.r = f;
                ((ah8) obj).invalidate();
                return;
            default:
                ah8Var.n = f;
                ((ah8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        ah8 ah8Var = this.c;
        switch (b) {
            case 0:
                ah8 ah8Var2 = (ah8) obj;
                return Float.valueOf(ah8Var.r);
            default:
                ah8 ah8Var3 = (ah8) obj;
                return Float.valueOf(ah8Var.n);
        }
    }
}
