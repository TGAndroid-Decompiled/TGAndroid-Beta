package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ya2 implements Runnable {
    public final byte a;
    public final eb2 b;

    public ya2(eb2 eb2Var, byte b) {
        this.a = b;
        this.b = eb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eb2 eb2Var = this.b;
        switch (b) {
            case 0:
                eb2Var.l0();
                return;
            case 1:
                eb2Var.k0();
                return;
            case 2:
                eb2Var.b.dismiss();
                eb2Var.finishFragment();
                return;
            case 3:
                eb2Var.N.setChecked(eb2Var.x0.autotranslation);
                return;
            default:
                eb2Var.e.setImageDrawable(eb2Var.r);
                eb2Var.c0.o(2131232057, kh6.M0(2131752170, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = eb2Var.D0;
                if (user != null) {
                    user.photo = null;
                    eb2Var.getMessagesController().j4(eb2Var.D0, true, false);
                }
                eb2Var.P0 = true;
                if (eb2Var.S0 == null) {
                    eb2Var.S0 = new ia9(2131623965, bm.M(50.0f), bm.M(50.0f), false, null);
                }
                eb2Var.c0.e.setTranslationX(-bm.M(8.0f));
                eb2Var.c0.e.setAnimation(eb2Var.S0);
                return;
        }
    }
}
