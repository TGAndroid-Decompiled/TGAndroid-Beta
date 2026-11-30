package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class y92 extends ry5 {
    public final Context x;
    public final ca2 y;

    public y92(ca2 ca2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = ca2Var;
        this.x = context2;
    }

    @Override
    public final boolean a(final boolean z, py5 py5Var) {
        TLRPC.ChatFull chatFull;
        int i;
        String str;
        trb trbVar;
        ca2 ca2Var = this.y;
        if (!ca2Var.W || (chatFull = ca2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        if (ca2Var.b0) {
            if (z) {
                str = "ApproveNewMembersEnableForLinksChannel";
            } else {
                str = "ApproveNewMembersDisableForLinksChannel";
            }
        } else if (z) {
            str = "ApproveNewMembersEnableForLinks";
        } else {
            str = "ApproveNewMembersDisableForLinks";
        }
        Context context = this.x;
        trbVar = ((e) ca2Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, context);
        String M0 = xd6.M0(2131754189, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = hl.T2(xd6.G(i, str, new Object[0]));
        alertDialog$Builder.j(xd6.M0(2131754191, null), new fd(this) {
            public final y92 b;

            {
                this.b = this;
            }

            @Override
            public final void u(id idVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                y92 y92Var = this.b;
                switch (b) {
                    case 0:
                        y92Var.setJoinRequest(z2);
                        y92Var.y.X = true;
                        return;
                    default:
                        y92Var.setJoinRequest(z2);
                        y92Var.y.X = false;
                        return;
                }
            }
        });
        alertDialog$Builder.g(xd6.M0(2131754190, null), new fd(this) {
            public final y92 b;

            {
                this.b = this;
            }

            @Override
            public final void u(id idVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                y92 y92Var = this.b;
                switch (b) {
                    case 0:
                        y92Var.setJoinRequest(z2);
                        y92Var.y.X = true;
                        return;
                    default:
                        y92Var.setJoinRequest(z2);
                        y92Var.y.X = false;
                        return;
                }
            }
        });
        ca2Var.showDialog(idVar);
        return false;
    }
}
