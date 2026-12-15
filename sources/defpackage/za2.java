package defpackage;

import org.telegram.tgnet.TLRPC;
public final class za2 implements Runnable {
    public final byte a;
    public final fb2 b;

    public za2(fb2 fb2Var, byte b) {
        this.a = b;
        this.b = fb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fb2 fb2Var = this.b;
        switch (b) {
            case 0:
                fb2Var.m0();
                return;
            case 1:
                fb2Var.l0();
                return;
            case 2:
                fb2Var.b.dismiss();
                fb2Var.finishFragment();
                return;
            case 3:
                fb2Var.N.setChecked(fb2Var.x0.autotranslation);
                return;
            default:
                fb2Var.e.setImageDrawable(fb2Var.r);
                fb2Var.c0.o(2131232057, ii6.M0(2131752171, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = fb2Var.D0;
                if (user != null) {
                    user.photo = null;
                    fb2Var.getMessagesController().j4(fb2Var.D0, true, false);
                }
                fb2Var.P0 = true;
                if (fb2Var.S0 == null) {
                    fb2Var.S0 = new eb9(2131623965, bm.M(50.0f), bm.M(50.0f), false, null);
                }
                fb2Var.c0.e.setTranslationX(-bm.M(8.0f));
                fb2Var.c0.e.setAnimation(fb2Var.S0);
                return;
        }
    }
}
