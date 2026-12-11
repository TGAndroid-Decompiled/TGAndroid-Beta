package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wa2 implements Runnable {
    public final byte a;
    public final cb2 b;

    public wa2(cb2 cb2Var, byte b) {
        this.a = b;
        this.b = cb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cb2 cb2Var = this.b;
        switch (b) {
            case 0:
                cb2Var.m0();
                return;
            case 1:
                cb2Var.l0();
                return;
            case 2:
                cb2Var.b.dismiss();
                cb2Var.finishFragment();
                return;
            case 3:
                cb2Var.N.setChecked(cb2Var.x0.autotranslation);
                return;
            default:
                cb2Var.e.setImageDrawable(cb2Var.r);
                cb2Var.c0.o(2131232057, jh6.M0(2131752171, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = cb2Var.D0;
                if (user != null) {
                    user.photo = null;
                    cb2Var.getMessagesController().j4(cb2Var.D0, true, false);
                }
                cb2Var.P0 = true;
                if (cb2Var.S0 == null) {
                    cb2Var.S0 = new z99(2131623965, am.M(50.0f), am.M(50.0f), false, null);
                }
                cb2Var.c0.e.setTranslationX(-am.M(8.0f));
                cb2Var.c0.e.setAnimation(cb2Var.S0);
                return;
        }
    }
}
