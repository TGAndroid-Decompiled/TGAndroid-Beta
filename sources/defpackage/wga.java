package defpackage;

import android.view.View;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class wga implements View.OnClickListener {
    public final nia a;
    public final TLRPC.TL_authorization b;
    public final SessionsActivity c;
    public final xga d;

    public wga(xga xgaVar, nia niaVar, TLRPC.TL_authorization tL_authorization, SessionsActivity sessionsActivity) {
        this.d = xgaVar;
        this.a = niaVar;
        this.b = tL_authorization;
        this.c = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.i1.getParentActivity());
        String M0 = jh6.M0(2131743776, null);
        ce ceVar = alertDialog$Builder.a;
        ceVar.U = M0;
        ceVar.S = jh6.M0(2131754058, null);
        alertDialog$Builder.j(jh6.M0(2131743781, null), new zb8(this, this.a, this.b, (byte) 12));
        alertDialog$Builder.g(jh6.M0(2131752564, null), null);
        this.c.showDialog(ceVar);
        TextView textView = (TextView) ceVar.d(-1);
        if (textView != null) {
            hxb.X(textView, jwb.q7, null);
        }
    }
}
