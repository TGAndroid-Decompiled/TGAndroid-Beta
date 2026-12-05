package defpackage;
public final class wa2 implements Runnable {
    public final byte a;
    public final jb2 b;

    public wa2(jb2 jb2Var, byte b) {
        this.a = b;
        this.b = jb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jb2 jb2Var = this.b;
        switch (b) {
            case 0:
                jb2Var.d0 = true;
                jb2Var.h0();
                return;
            case 1:
                jb2Var.Y = jb2Var.getMessagesController().M0(Long.valueOf(jb2Var.a0));
                jb2Var.e0();
                return;
            case 2:
                jb2Var.g0(false);
                return;
            case 3:
                jb2Var.d0 = true;
                if (jb2Var.b.length() > 0) {
                    jb2Var.c0(jb2Var.b.getText().toString());
                }
                jb2Var.h0();
                return;
            case 4:
                jb2Var.e0();
                return;
            default:
                jb2Var.g0(true);
                return;
        }
    }
}
