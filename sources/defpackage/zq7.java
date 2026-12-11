package defpackage;
public final class zq7 implements Runnable {
    public final byte a;
    public final fr7 b;

    public zq7(fr7 fr7Var, byte b) {
        this.a = b;
        this.b = fr7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fr7 fr7Var = this.b;
        switch (b) {
            case 0:
                am.w1(fr7Var.h1);
                return;
            default:
                am.H3(fr7Var.i1.getEditText());
                return;
        }
    }
}
