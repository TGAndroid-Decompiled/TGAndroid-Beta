package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class yfa implements View.OnClickListener {
    public final oha a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final zfa d;

    public yfa(zfa zfaVar, oha ohaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = zfaVar;
        this.a = ohaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = ag6.M0(2131743798, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.U = M0;
        qdVar.S = ag6.M0(2131754058, null);
        alertDialog$Builder.j(ag6.M0(2131743803, null), new wa8(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(ag6.M0(2131752562, null), null);
        this.c.showDialog(qdVar);
        TextView textView = (TextView) qdVar.c(-1);
        if (textView != null) {
            jwb.X(textView, lvb.q7, null);
        }
    }
}
