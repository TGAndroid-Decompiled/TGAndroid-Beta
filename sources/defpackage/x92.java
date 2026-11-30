package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class x92 extends ox5 {
    public final Context x;
    public final ba2 y;

    public x92(ba2 ba2Var, Context context, TLRPC.Chat chat, Context context2) {
        super(context, chat);
        this.y = ba2Var;
        this.x = context2;
    }

    @Override
    public final boolean a(final boolean z, mx5 mx5Var) {
        TLRPC.ChatFull chatFull;
        int i;
        String str;
        kqb kqbVar;
        ba2 ba2Var = this.y;
        if (!ba2Var.W || (chatFull = ba2Var.Z) == null || (i = chatFull.invitesCount) == 0) {
            return true;
        }
        if (ba2Var.b0) {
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
        kqbVar = ((e) ba2Var).resourceProvider;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, context);
        String M0 = sc6.M0(2131754189, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = gl.T2(sc6.G(i, str, new Object[0]));
        alertDialog$Builder.j(sc6.M0(2131754191, null), new ed(this) {
            public final x92 b;

            {
                this.b = this;
            }

            @Override
            public final void w(hd hdVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                x92 x92Var = this.b;
                switch (b) {
                    case 0:
                        x92Var.setJoinRequest(z2);
                        x92Var.y.X = true;
                        return;
                    default:
                        x92Var.setJoinRequest(z2);
                        x92Var.y.X = false;
                        return;
                }
            }
        });
        alertDialog$Builder.g(sc6.M0(2131754190, null), new ed(this) {
            public final x92 b;

            {
                this.b = this;
            }

            @Override
            public final void w(hd hdVar2, int i2) {
                byte b = r3;
                boolean z2 = z;
                x92 x92Var = this.b;
                switch (b) {
                    case 0:
                        x92Var.setJoinRequest(z2);
                        x92Var.y.X = true;
                        return;
                    default:
                        x92Var.setJoinRequest(z2);
                        x92Var.y.X = false;
                        return;
                }
            }
        });
        ba2Var.showDialog(hdVar);
        return false;
    }
}
