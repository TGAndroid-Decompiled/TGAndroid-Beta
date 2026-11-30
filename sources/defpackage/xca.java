package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class xca implements View.OnClickListener {
    public final nea a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final yca d;

    public xca(yca ycaVar, nea neaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = ycaVar;
        this.a = neaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.m1.getParentActivity());
        String M0 = xd6.M0(2131743849, null);
        id idVar = alertDialog$Builder.a;
        idVar.U = M0;
        idVar.S = xd6.M0(2131754058, null);
        alertDialog$Builder.j(xd6.M0(2131743854, null), new u78(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(xd6.M0(2131752562, null), null);
        this.c.showDialog(idVar);
        TextView textView = (TextView) idVar.c(-1);
        if (textView != null) {
            vsb.X(textView, xrb.q7, null);
        }
    }
}
