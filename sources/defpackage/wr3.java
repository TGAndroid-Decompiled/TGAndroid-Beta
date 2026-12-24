package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class wr3 implements cs3, ko9 {
    public final es3 a;

    public wr3(es3 es3Var) {
        this.a = es3Var;
    }

    @Override
    public final void a(mv6 mv6Var, ArrayList arrayList) {
        es3 es3Var = this.a;
        int i = es3Var.w0;
        es3Var.x0 = arrayList;
        es3Var.B0 = mv6Var;
        for (int i2 = 0; i2 < es3Var.x0.size(); i2++) {
            ds3 ds3Var = (ds3) es3Var.x0.get(i2);
            TLObject tLObject = ds3Var.a;
            if (tLObject instanceof TLRPC.User) {
                pq7.v1(i).n4((TLRPC.User) ds3Var.a, true, false);
            } else if (tLObject instanceof TLRPC.Chat) {
                pq7.v1(i).f4((TLRPC.Chat) ds3Var.a, true);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                pq7.v1(i).k4((TLRPC.EncryptedChat) ds3Var.a, true);
            }
        }
        es3Var.G(null);
        es3Var.f();
    }

    @Override
    public final boolean d(int i, View view) {
        TLRPC.User a2;
        pp3 pp3Var = this.a.Y;
        if (pp3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            gq3 gq3Var = pp3Var.a;
            if (gq3Var.getParentActivity() != null && (a2 = gq3Var.getMessagesController().a2(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gq3Var.getParentActivity());
                String M0 = xo6.M0(2131752158, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = cn.W2(xo6.a0("ChatHintsDeleteAlert", null, 2131752159, j03.m(0, a2.first_name, a2.last_name)));
                alertDialog$Builder.j(xo6.M0(2131744305, null), new l32(pp3Var, longValue, (byte) 2));
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                gq3Var.showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    n9c.X(textView, l8c.k7, gq3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
