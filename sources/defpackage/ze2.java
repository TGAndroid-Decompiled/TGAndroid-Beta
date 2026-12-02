package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class ze2 implements Runnable {
    public final byte a;
    public final gf2 b;

    public ze2(gf2 gf2Var, byte b) {
        this.a = b;
        this.b = gf2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        gf2 gf2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = gf2Var.w;
                df2 df2Var = gf2Var.Y0;
                if (df2Var != null) {
                    if (gf2Var.L) {
                        tL_chatAdminRights = gf2Var.N;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    df2Var.b(0, tL_chatAdminRights, null, gf2Var.T);
                }
                Bundle l = wt2.l("scrollToTopOnResume", true);
                l.putLong("chat_id", gf2Var.x.id);
                if (!gf2Var.getMessagesController().C(l, gf2Var, null, null)) {
                    gf2Var.q0(false);
                    return;
                }
                bw1 bw1Var = new bw1(l);
                gf2Var.presentFragment(bw1Var, true);
                if (b41.a(bw1Var)) {
                    if (gf2Var.a1) {
                        if (gf2Var.L) {
                            String str = user.first_name;
                            a31 a31Var = new a31(bw1Var.getParentActivity(), bw1Var.Da);
                            a31Var.h(2131624049, "Shield");
                            dn9.r("UserAddedAsAdminHint", null, 2131743409, new Object[]{str}, a31Var.b);
                            t31.g(bw1Var, a31Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!gf2Var.M && gf2Var.L) {
                        b41.C(user.first_name, bw1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                gf2Var.o0(false);
                return;
            default:
                if (gf2Var.r) {
                    long j = gf2Var.n;
                    pd[] pdVarArr = {new pd(3, null, gf2Var.getParentActivity())};
                    gf2Var.getMessagesController().p5(gf2Var.s, j, true, false, true, new ui0(pdVarArr, (byte) 4), new ui0(pdVarArr, (byte) 5));
                    pdVarArr[0].q(300L);
                }
                df2 df2Var2 = gf2Var.Y0;
                if (df2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = gf2Var.N;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!gf2Var.H || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!gf2Var.F || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    df2Var2.b(i, tL_chatAdminRights2, gf2Var.P, gf2Var.T);
                    gf2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
