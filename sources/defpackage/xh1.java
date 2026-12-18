package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class xh1 implements en1 {
    public final zh1 a;

    public xh1(zh1 zh1Var) {
        this.a = zh1Var;
    }

    @Override
    public final e B() {
        return this.a.n;
    }

    @Override
    public final void C(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        Object obj;
        int i;
        ci1 ci1Var = this.a.n;
        if (ci1Var.F0) {
            return;
        }
        if (ci1Var.D0.containsKey(tL_chatInviteExported.link)) {
            obj = ci1Var.D0.get(tL_chatInviteExported.link);
        } else {
            obj = null;
        }
        if (obj == null) {
            TLRPC.TL_messages_getExportedChatInvite tL_messages_getExportedChatInvite = new TLRPC.TL_messages_getExportedChatInvite();
            tL_messages_getExportedChatInvite.peer = ci1Var.getMessagesController().j1(-ci1Var.f.id);
            tL_messages_getExportedChatInvite.link = tL_chatInviteExported.link;
            ci1Var.F0 = true;
            final boolean[] zArr = new boolean[1];
            ee eeVar = new ee(3, null, ci1Var.getParentActivity());
            eeVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    xh1.this.a.n.F0 = false;
                    zArr[0] = true;
                }
            });
            eeVar.r(300L);
            int sendRequest = ci1Var.getConnectionsManager().sendRequest(tL_messages_getExportedChatInvite, new xv0(this, tL_chatInviteExported, zArr, eeVar, (byte) 2));
            ConnectionsManager connectionsManager = ci1Var.getConnectionsManager();
            i = ((e) ci1Var).classGuid;
            connectionsManager.bindRequestToGuid(sendRequest, i);
        } else if (obj instanceof TLRPC.TL_messages_exportedChatInvite) {
            ci1Var.m1((TLRPC.TL_messages_exportedChatInvite) obj, ci1Var.E0);
        } else {
            xv2.v(null, 2131748595, d51.b0(ci1Var), 2131624097, 36);
        }
    }

    @Override
    public final void F0(hn1 hn1Var) {
        ci1 ci1Var = this.a.n;
        if (ci1Var.w != null) {
            ViewParent parent = hn1Var.getParent();
            ev evVar = ci1Var.w;
            if (parent == evVar) {
                evVar.getClass();
                int U = RecyclerView.U(hn1Var);
                if (U != -1) {
                    ci1Var.I.g(U);
                }
            }
        }
    }

    @Override
    public final long a() {
        return -this.a.n.f.id;
    }

    @Override
    public final long c() {
        return 0L;
    }

    @Override
    public final boolean e1(hn1 hn1Var, float f, float f2) {
        ci1 ci1Var = this.a.n;
        int i = ci1.U0;
        return ci1Var.U0(hn1Var, 0.0f, 0.0f);
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final void q(hn1 hn1Var) {
        ci1 ci1Var = this.a.n;
        ug7 messageObject = hn1Var.getMessageObject();
        if (messageObject.D == 22) {
            ck1 ck1Var = new ck1(a());
            ck1Var.p0 = ci1Var;
            ci1Var.presentFragment(ck1Var);
            return;
        }
        PhotoViewer.q0().T1(null, ci1Var, null);
        TLRPC.PhotoSize x = kj4.x(messageObject.p0, 640, false, null, false);
        if (x != null) {
            PhotoViewer.q0().k1(x.location, qy5.i(x, messageObject.k.action.photo), ci1Var.G0);
            return;
        }
        PhotoViewer.q0().l1(messageObject, null, 0L, 0L, 0L, ci1Var.G0);
    }

    @Override
    public final void r0(long j) {
        int i;
        int i2;
        ci1 ci1Var = this.a.n;
        if (j >= 0) {
            i = ((e) ci1Var).currentAccount;
            if (j != ztc.h(i).e()) {
                Bundle i3 = ny6.i(j, "user_id");
                ci1Var.R0(i3, j);
                ProfileActivity profileActivity = new ProfileActivity(i3, null);
                profileActivity.Q3(0);
                ci1Var.presentFragment(profileActivity);
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", -j);
        i2 = ((e) ci1Var).currentAccount;
        if (ep7.s1(i2).C(bundle, ci1Var, null, null)) {
            ci1Var.presentFragment(new zw1(bundle), true);
        }
    }

    @Override
    public final void N0(hn1 hn1Var) {
    }

    @Override
    public final void l(hn1 hn1Var) {
    }

    @Override
    public final void w0(hn1 hn1Var) {
    }

    @Override
    public final void L(hn1 hn1Var, int i) {
    }

    @Override
    public final void n(hn1 hn1Var, String str) {
    }

    @Override
    public final void V0(yc2 yc2Var, TLRPC.Document document, TLRPC.VideoSize videoSize) {
    }

    @Override
    public final void c1(hn1 hn1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void o(hn1 hn1Var, int i, int i2) {
    }

    @Override
    public final void F(hn1 hn1Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }
}
