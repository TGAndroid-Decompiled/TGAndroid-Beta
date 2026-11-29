package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class xba implements View.OnClickListener {
    public final nda a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final yba d;

    public xba(yba ybaVar, nda ndaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = ybaVar;
        this.a = ndaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.m1.getParentActivity());
        String M0 = nd6.M0(2131743825, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.U = M0;
        ieVar.S = nd6.M0(2131754034, null);
        alertDialog$Builder.j(nd6.M0(2131743830, null), new w68(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        this.c.showDialog(ieVar);
        TextView textView = (TextView) ieVar.c(-1);
        if (textView != null) {
            asb.X(textView, brb.q7, null);
        }
    }
}
