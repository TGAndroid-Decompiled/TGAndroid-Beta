package defpackage;
public final class xd8 implements Runnable {
    public final byte a;
    public final he8 b;

    public xd8(he8 he8Var, byte b) {
        this.a = b;
        this.b = he8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        he8 he8Var = this.b;
        switch (b) {
            case 0:
                if (he8Var.H) {
                    he8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                he8Var.h();
                return;
            default:
                int i = he8.r0;
                he8Var.h();
                return;
        }
    }
}
