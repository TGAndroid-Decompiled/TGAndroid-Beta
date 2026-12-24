package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
public final class wh2 implements Runnable {
    public final byte a;
    public final di2 b;

    public wh2(di2 di2Var, byte b) {
        this.a = b;
        this.b = di2Var;
    }

    @Override
    public final void run() {
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        byte b = this.a;
        di2 di2Var = this.b;
        int i = 1;
        switch (b) {
            case 0:
                TLRPC.User user = di2Var.w;
                ai2 ai2Var = di2Var.b1;
                if (ai2Var != null) {
                    if (di2Var.O) {
                        tL_chatAdminRights = di2Var.Q;
                    } else {
                        tL_chatAdminRights = null;
                    }
                    ai2Var.b(0, tL_chatAdminRights, null, di2Var.W);
                }
                Bundle m = ax2.m("scrollToTopOnResume", true);
                m.putLong("chat_id", di2Var.x.id);
                if (!di2Var.getMessagesController().C(m, di2Var, null, null)) {
                    di2Var.y0(false);
                    return;
                }
                yx1 yx1Var = new yx1(m);
                di2Var.presentFragment(yx1Var, true);
                if (d61.a(yx1Var)) {
                    if (di2Var.d1) {
                        if (di2Var.O) {
                            String str = user.first_name;
                            d51 d51Var = new d51(yx1Var.getParentActivity(), yx1Var.Ma);
                            d51Var.h(2131624065, "Shield");
                            dg9.r("UserAddedAsAdminHint", null, 2131743214, new Object[]{str}, d51Var.b);
                            w51.g(yx1Var, d51Var, 1500).j();
                            return;
                        }
                        return;
                    } else if (!di2Var.P && di2Var.O) {
                        d61.C(user.first_name, yx1Var).j();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 1:
                di2Var.w0(false);
                return;
            default:
                if (di2Var.r) {
                    long j = di2Var.n;
                    ef[] efVarArr = {new ef(3, null, di2Var.getParentActivity())};
                    di2Var.getMessagesController().v5(di2Var.s, j, true, false, true, new sk0(efVarArr, (byte) 4), new sk0(efVarArr, (byte) 5));
                    efVarArr[0].r(300L);
                }
                ai2 ai2Var2 = di2Var.b1;
                if (ai2Var2 != null) {
                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = di2Var.Q;
                    if (!tL_chatAdminRights2.change_info && !tL_chatAdminRights2.post_messages && !tL_chatAdminRights2.manage_direct_messages && !tL_chatAdminRights2.manage_welcome_messages && !tL_chatAdminRights2.edit_messages && !tL_chatAdminRights2.delete_messages && !tL_chatAdminRights2.ban_users && !tL_chatAdminRights2.invite_users && ((!di2Var.K || !tL_chatAdminRights2.manage_topics) && !tL_chatAdminRights2.pin_messages && !tL_chatAdminRights2.manage_ranks && !tL_chatAdminRights2.add_admins && !tL_chatAdminRights2.anonymous && !tL_chatAdminRights2.manage_call && ((!di2Var.I || (!tL_chatAdminRights2.post_stories && !tL_chatAdminRights2.edit_stories && !tL_chatAdminRights2.delete_stories)) && !tL_chatAdminRights2.other))) {
                        i = 0;
                    }
                    ai2Var2.b(i, tL_chatAdminRights2, di2Var.S, di2Var.W);
                    di2Var.finishFragment();
                    return;
                }
                return;
        }
    }
}
