package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class xl3 implements dm3, ha9 {
    public final fm3 a;

    public xl3(fm3 fm3Var) {
        this.a = fm3Var;
    }

    @Override
    public final void a(ik6 ik6Var, ArrayList arrayList) {
        fm3 fm3Var = this.a;
        int i = fm3Var.t0;
        fm3Var.u0 = arrayList;
        fm3Var.y0 = ik6Var;
        for (int i2 = 0; i2 < fm3Var.u0.size(); i2++) {
            em3 em3Var = (em3) fm3Var.u0.get(i2);
            TLObject tLObject = em3Var.a;
            if (tLObject instanceof TLRPC.User) {
                ef7.s1(i).i4((TLRPC.User) em3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                ef7.s1(i).a4((TLRPC.Chat) em3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                ef7.s1(i).f4((TLRPC.EncryptedChat) em3Var.a, true);
            }
        }
        fm3Var.G(null);
        fm3Var.f();
    }

    @Override
    public final boolean d(int i, View view) {
        TLRPC.User X1;
        oj3 oj3Var = this.a.V;
        if (oj3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            gk3 gk3Var = oj3Var.a;
            if (gk3Var.getParentActivity() != null && (X1 = gk3Var.getMessagesController().X1(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gk3Var.getParentActivity());
                String M0 = xd6.M0(2131752191, null);
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = hl.T2(xd6.a0("ChatHintsDeleteAlert", null, 2131752192, wv2.m(0, X1.first_name, X1.last_name)));
                alertDialog$Builder.j(xd6.M0(2131744504, null), new l02(oj3Var, longValue, (byte) 2));
                alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                gk3Var.showDialog(idVar);
                TextView textView = (TextView) idVar.c(-1);
                if (textView != null) {
                    vsb.X(textView, xrb.q7, gk3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
