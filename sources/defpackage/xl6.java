package defpackage;
public final class xl6 implements Runnable {
    public final byte a;
    public final hm6 b;

    public xl6(hm6 hm6Var, byte b) {
        this.a = b;
        this.b = hm6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hm6 hm6Var = this.b;
        switch (b) {
            case 0:
                em6 em6Var = hm6Var.a;
                im6 im6Var = hm6Var.h0;
                em6 em6Var2 = hm6Var.b;
                if (em6Var2 != null) {
                    if (im6Var.d0) {
                        em6Var.clearFocus();
                        em6Var2.clearFocus();
                    } else if (em6Var.length() != 0) {
                        em6Var2.requestFocus();
                        if (!hm6Var.U) {
                            em6Var2.setSelection(em6Var2.length());
                        }
                        im6Var.M1(em6Var2);
                    } else {
                        em6Var.requestFocus();
                        im6Var.M1(em6Var);
                    }
                }
                if (im6Var.G == 0) {
                    hm6Var.s();
                    return;
                }
                return;
            case 1:
                hm6Var.postDelayed(new xl6(hm6Var, (byte) 2), 200L);
                return;
            case 2:
                hm6Var.h(null);
                return;
            case 3:
                hm6Var.t(true);
                return;
            default:
                hm6Var.h0.M1(hm6Var.b);
                return;
        }
    }
}
