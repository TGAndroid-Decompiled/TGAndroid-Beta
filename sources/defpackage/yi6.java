package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class yi6 extends t04 {
    public boolean I;
    public final aj6 J;

    public yi6(aj6 aj6Var, Context context, String str, z6c z6cVar) {
        super(context, str, false, false, -1, z6cVar);
        this.J = aj6Var;
    }

    @Override
    public final void b(Editable editable) {
        int i;
        int i2;
        if (this.I) {
            return;
        }
        if (TextUtils.isEmpty(editable)) {
            this.J.s.setText("");
            return;
        }
        try {
            long parseLong = Long.parseLong(editable.toString());
            if (parseLong > this.J.getMessagesController().r4.O2.f()) {
                this.I = true;
                parseLong = this.J.getMessagesController().r4.O2.f();
                setText(Long.toString(parseLong));
                this.I = false;
            }
            aj6 aj6Var = this.J;
            TextView textView = aj6Var.s;
            if (aj6Var.getConnectionsManager().isTestBackend()) {
                i = 2131745714;
            } else {
                i = 2131745717;
            }
            yk0 h = yk0.h();
            i2 = ((e) this.J).currentAccount;
            textView.setText(uo6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * cq7.w1(i2).r4.H3.i), "USD")));
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
