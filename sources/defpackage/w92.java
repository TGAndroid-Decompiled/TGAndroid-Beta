package defpackage;
public final class w92 implements Runnable {
    public final byte a;
    public final ga2 b;

    public w92(ga2 ga2Var, byte b) {
        this.a = b;
        this.b = ga2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ga2 ga2Var = this.b;
        switch (b) {
            case 0:
                ga2Var.g0 = true;
                ga2Var.p0();
                return;
            case 1:
                ga2Var.b0 = ga2Var.getMessagesController().O0(Long.valueOf(ga2Var.d0));
                ga2Var.m0();
                return;
            case 2:
                ga2Var.o0(false);
                return;
            case 3:
                ga2Var.g0 = true;
                if (ga2Var.b.length() > 0) {
                    ga2Var.j0(ga2Var.b.getText().toString());
                }
                ga2Var.p0();
                return;
            case 4:
                ga2Var.m0();
                return;
            default:
                ga2Var.o0(true);
                return;
        }
    }
}
