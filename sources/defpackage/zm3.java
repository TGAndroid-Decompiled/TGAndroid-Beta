package defpackage;

import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zm3 implements gn3, hb9 {
    public final in3 a;

    public zm3(in3 in3Var) {
        this.a = in3Var;
    }

    @Override
    public final void a(bm6 bm6Var, ArrayList arrayList) {
        in3 in3Var = this.a;
        int i = in3Var.w0;
        in3Var.x0 = arrayList;
        in3Var.B0 = bm6Var;
        for (int i2 = 0; i2 < in3Var.x0.size(); i2++) {
            hn3 hn3Var = (hn3) in3Var.x0.get(i2);
            TLObject tLObject = hn3Var.a;
            if (tLObject instanceof s8d) {
                gg7.w1(i).n4((s8d) hn3Var.a, true, false);
            } else if (tLObject instanceof iqb) {
                gg7.w1(i).f4(true, (iqb) hn3Var.a);
            } else if (tLObject instanceof TLRPC.EncryptedChat) {
                gg7.w1(i).k4((TLRPC.EncryptedChat) hn3Var.a, true);
            }
        }
        in3Var.G(null);
        in3Var.f();
    }

    @Override
    public final boolean f(int i, View view) {
        s8d b2;
        nj3 nj3Var = this.a.Y;
        if (nj3Var != null) {
            Long l = (Long) view.getTag();
            long longValue = l.longValue();
            jl3 jl3Var = nj3Var.a;
            if (jl3Var.getParentActivity() != null && (b2 = jl3Var.getMessagesController().b2(l)) != null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jl3Var.getParentActivity());
                String M0 = rf6.M0(2131752158, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                bfVar.X = pm.X2(rf6.a0("ChatHintsDeleteAlert", null, 2131752159, uv2.m(0, b2.first_name, b2.last_name)));
                alertDialog$Builder.j(rf6.M0(2131744273, null), new g02(nj3Var, longValue, (byte) 2));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                jl3Var.showDialog(bfVar);
                TextView textView = (TextView) bfVar.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, jl3Var.getResourceProvider());
                }
            }
        }
        return true;
    }
}
