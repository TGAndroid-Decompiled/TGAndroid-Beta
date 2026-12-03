package defpackage;
public final class xa2 implements Runnable {
    public final byte a;
    public final kb2 b;

    public xa2(kb2 kb2Var, byte b) {
        this.a = b;
        this.b = kb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kb2 kb2Var = this.b;
        switch (b) {
            case 0:
                kb2Var.d0 = true;
                kb2Var.h0();
                return;
            case 1:
                kb2Var.Y = kb2Var.getMessagesController().M0(Long.valueOf(kb2Var.a0));
                kb2Var.e0();
                return;
            case 2:
                kb2Var.g0(false);
                return;
            case 3:
                kb2Var.d0 = true;
                if (kb2Var.b.length() > 0) {
                    kb2Var.c0(kb2Var.b.getText().toString());
                }
                kb2Var.h0();
                return;
            case 4:
                kb2Var.e0();
                return;
            default:
                kb2Var.g0(true);
                return;
        }
    }
}
