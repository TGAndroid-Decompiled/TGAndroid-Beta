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
                eb2Var.b.dismiss();
                eb2Var.finishFragment();
                return;
            case 2:
                eb2Var.k0();
                return;
            case 3:
                eb2Var.e.setImageDrawable(eb2Var.r);
                eb2Var.d0.o(2131232061, wi6.M0(2131752168, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = eb2Var.E0;
                if (user != null) {
                    user.photo = null;
                    eb2Var.getMessagesController().l4(eb2Var.E0, true, false);
                }
                eb2Var.Q0 = true;
                if (eb2Var.T0 == null) {
                    eb2Var.T0 = new cd9(2131623965, bm.M(50.0f), bm.M(50.0f), false, null);
                }
                eb2Var.d0.e.setTranslationX(-bm.M(8.0f));
                eb2Var.d0.e.setAnimation(eb2Var.T0);
                return;
            default:
                eb2Var.O.setChecked(eb2Var.y0.autotranslation);
                return;
        }
    }
}
