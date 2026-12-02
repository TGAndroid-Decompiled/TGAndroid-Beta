package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class xe2 implements md, lg7, jj7 {
    public final byte a;
    public final gf2 b;

    public xe2(gf2 gf2Var, byte b) {
        this.a = b;
        this.b = gf2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        gf2 gf2Var = this.b;
        switch (b) {
            case 2:
                gf2Var.q0(false);
                return true;
            case 3:
                gf2Var.q0(false);
                return true;
            default:
                return gf2Var.n0(tL_error);
        }
    }

    @Override
    public final void n(pd pdVar, int i) {
        TLRPC.TL_chatAdminRights e0;
        byte b = this.a;
        gf2 gf2Var = this.b;
        switch (b) {
            case 0:
                gf2Var.o0(true);
                return;
            case 1:
                gf2 gf2Var2 = this.b;
                gf2Var2.q0(true);
                ze2 ze2Var = new ze2(gf2Var2, (byte) 0);
                if (!gf2Var2.L && !gf2Var2.M) {
                    gf2Var2.getMessagesController().k(gf2Var2.x.id, gf2Var2.w, gf2Var2.Z0, gf2Var2, true, ze2Var, new xe2(gf2Var2, (byte) 3));
                    return;
                }
                zg7 messagesController = gf2Var2.getMessagesController();
                long j = gf2Var2.x.id;
                TLRPC.User user = gf2Var2.w;
                if (gf2Var2.L) {
                    e0 = gf2Var2.N;
                } else {
                    e0 = gf2.e0(false);
                }
                messagesController.c5(j, user, e0, gf2Var2.T, false, gf2Var2, gf2Var2.a1, gf2Var2.L, gf2Var2.Z0, ze2Var, new xe2(gf2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                gf2Var.getClass();
                gf2Var.presentFragment(new pdc(6, null));
                return;
            case 4:
                gf2Var.finishFragment();
                return;
            case 5:
                gf2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                e92 e92Var = new e92(gf2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = e92Var;
                gf2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.m0(j);
    }
}
