package defpackage;
public final class xd7 implements Runnable {
    public final byte a;
    public final au2 b;
    public final int c;

    public xd7(au2 au2Var, int i, byte b) {
        this.a = b;
        this.b = au2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        au2 au2Var = this.b;
        switch (b) {
            case 0:
                au2Var.accept(Integer.valueOf(i));
                return;
            default:
                au2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
