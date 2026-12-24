package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class zc6 extends bx3 {
    public boolean F;
    public final bd6 G;

    public zc6(bd6 bd6Var, Context context, String str, k0c k0cVar) {
        super(context, str, false, false, -1, k0cVar);
        this.G = bd6Var;
    }

    @Override
    public final void b(Editable editable) {
        int i;
        int i2;
        if (this.F) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            this.G.s.setText("");
            return;
        }
        try {
            long parseLong = Long.parseLong(editable.toString());
            if (parseLong > this.G.getMessagesController().n4.O2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().n4.O2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            bd6 bd6Var = this.G;
            TextView textView = bd6Var.s;
            if (bd6Var.getConnectionsManager().isTestBackend()) {
                i = 2131745742;
            } else {
                i = 2131745745;
            }
            mj0 h = mj0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(wi6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * pk7.u1(i2).n4.H3.i), "USD")));
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
