package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class wq2 extends xfc {
    static {
        xfc.h(new xfc());
    }

    public static yfc i(vg7 vg7Var, oh3 oh3Var) {
        long j;
        TLRPC.User user = vg7Var.c;
        if (user != null) {
            yfc L = yfc.L(wq2.class);
            long j2 = user.id;
            L.C = j2;
            L.d = (int) (j2 ^ (j2 >>> 32));
            L.H = user;
            L.I = oh3Var;
            return L;
        }
        TLRPC.Chat chat = vg7Var.b;
        yfc L2 = yfc.L(wq2.class);
        if (chat != null) {
            j = -chat.id;
        } else {
            j = 0;
        }
        L2.C = j;
        L2.d = (int) (j ^ (j >>> 32));
        L2.H = chat;
        L2.I = oh3Var;
        return L2;
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        sh3 sh3Var = (sh3) view;
        sh3Var.setDialogCellDelegate((oh3) yfcVar.I);
        Object obj = yfcVar.H;
        boolean z2 = true;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            sh3Var.Q0 = se2.e0(uic.t0, chat);
            TLRPC.Dialog S0 = qh7.s1(uic.t0).S0(-chat.id);
            if (S0 != null) {
                z2 = false;
            }
            sh3Var.P0 = z2;
            if (S0 != null) {
                sh3Var.setCustomMessageWithoutRebuild(null);
                sh3Var.f0(S0, 0, 0);
                return;
            }
            sh3Var.setCustomMessageWithoutRebuild(fg6.G(chat.participants_count, "Members", new Object[0]));
            sh3Var.e0(-chat.id, null, 0, false, false);
        } else if (obj instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) obj;
            sh3Var.Q0 = se2.f0(uic.t0, user);
            TLRPC.Dialog S02 = qh7.s1(uic.t0).S0(user.id);
            if (S02 != null) {
                z2 = false;
            }
            sh3Var.P0 = z2;
            if (S02 != null) {
                sh3Var.setCustomMessageWithoutRebuild(null);
                sh3Var.f0(S02, 0, 0);
                return;
            }
            sh3Var.setCustomMessageWithoutRebuild(fg6.M0(2131753142, null));
            sh3Var.e0(user.id, null, 0, false, false);
        }
    }

    @Override
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.d == yfcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        sh3 sh3Var = new sh3(null, context, false, i, nvbVar);
        sh3Var.O0 = true;
        return sh3Var;
    }

    @Override
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        if (yfcVar.d == yfcVar2.d) {
            return true;
        }
        return false;
    }
}
