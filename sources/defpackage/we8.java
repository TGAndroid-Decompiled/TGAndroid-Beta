package defpackage;
public final class we8 extends ko {
    public final byte b;
    public final ze8 c;

    public we8(ze8 ze8Var, byte b) {
        super("thumbAnimationProgress", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ze8Var;
                super("thumbImageVisibleProgress", (byte) 0);
                return;
            default:
                this.c = ze8Var;
                return;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        byte b = this.b;
        ze8 ze8Var = this.c;
        switch (b) {
            case 0:
                ze8Var.r = f;
                ((ze8) obj).invalidate();
                return;
            default:
                ze8Var.n = f;
                ((ze8) obj).invalidate();
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        byte b = this.b;
        ze8 ze8Var = this.c;
        switch (b) {
            case 0:
                ze8 ze8Var2 = (ze8) obj;
                return Float.valueOf(ze8Var.r);
            default:
                ze8 ze8Var3 = (ze8) obj;
                return Float.valueOf(ze8Var.n);
        }
    }
}
