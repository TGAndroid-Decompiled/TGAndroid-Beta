package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class w66 extends ju3 {
    public boolean F;
    public final y66 G;

    public w66(y66 y66Var, Context context, String str, kqb kqbVar) {
        super(context, str, false, false, -1, kqbVar);
        this.G = y66Var;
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
            if (parseLong > this.G.getMessagesController().l4.H2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().l4.H2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            y66 y66Var = this.G;
            TextView textView = y66Var.s;
            if (y66Var.getConnectionsManager().isTestBackend()) {
                i = 2131745871;
            } else {
                i = 2131745874;
            }
            di0 h = di0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(sc6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * ce7.s1(i2).l4.A3.i), "USD")));
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
