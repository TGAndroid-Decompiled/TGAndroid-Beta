package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ye2 implements nd, mg7, jj7 {
    public final byte a;
    public final hf2 b;

    public ye2(hf2 hf2Var, byte b) {
        this.a = b;
        this.b = hf2Var;
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        byte b = this.a;
        hf2 hf2Var = this.b;
        switch (b) {
            case 2:
                hf2Var.q0(false);
                return true;
            case 3:
                hf2Var.q0(false);
                return true;
            default:
                return hf2Var.n0(tL_error);
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        TLRPC.TL_chatAdminRights e0;
        byte b = this.a;
        hf2 hf2Var = this.b;
        switch (b) {
            case 0:
                hf2Var.o0(true);
                return;
            case 1:
                hf2 hf2Var2 = this.b;
                hf2Var2.q0(true);
                af2 af2Var = new af2(hf2Var2, (byte) 0);
                if (!hf2Var2.L && !hf2Var2.M) {
                    hf2Var2.getMessagesController().k(hf2Var2.x.id, hf2Var2.w, hf2Var2.Z0, hf2Var2, true, af2Var, new ye2(hf2Var2, (byte) 3));
                    return;
                }
                ah7 messagesController = hf2Var2.getMessagesController();
                long j = hf2Var2.x.id;
                TLRPC.User user = hf2Var2.w;
                if (hf2Var2.L) {
                    e0 = hf2Var2.N;
                } else {
                    e0 = hf2.e0(false);
                }
                messagesController.e5(j, user, e0, hf2Var2.T, false, hf2Var2, hf2Var2.a1, hf2Var2.L, hf2Var2.Z0, af2Var, new ye2(hf2Var2, (byte) 2));
                return;
            case 2:
            case 3:
            default:
                hf2Var.getClass();
                hf2Var.presentFragment(new pdc(6, null));
                return;
            case 4:
                hf2Var.finishFragment();
                return;
            case 5:
                hf2Var.getClass();
                TwoStepVerificationActivity twoStepVerificationActivity = new TwoStepVerificationActivity();
                f92 f92Var = new f92(hf2Var, twoStepVerificationActivity, (byte) 5);
                twoStepVerificationActivity.a0 = (byte) 0;
                twoStepVerificationActivity.c0 = f92Var;
                hf2Var.presentFragment(twoStepVerificationActivity);
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.m0(j);
    }
}
