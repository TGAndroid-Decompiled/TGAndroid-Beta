package defpackage;
public final class zf7 implements Runnable {
    public final byte a;
    public final tv2 b;
    public final int c;

    public zf7(tv2 tv2Var, int i, byte b) {
        this.a = b;
        this.b = tv2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tv2 tv2Var = this.b;
        switch (b) {
            case 0:
                tv2Var.accept(Integer.valueOf(i));
                return;
            default:
                tv2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
