package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class w86 extends hv3 {
    public boolean F;
    public final y86 G;

    public w86(y86 y86Var, Context context, String str, vsb vsbVar) {
        super(context, str, false, false, -1, vsbVar);
        this.G = y86Var;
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
            if (parseLong > this.G.getMessagesController().l4.I2.f()) {
                this.F = true;
                parseLong = this.G.getMessagesController().l4.I2.f();
                setText(Long.toString(parseLong));
                this.F = false;
            }
            y86 y86Var = this.G;
            TextView textView = y86Var.s;
            if (y86Var.getConnectionsManager().isTestBackend()) {
                i = 2131745871;
            } else {
                i = 2131745874;
            }
            ni0 h = ni0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(ue6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * fg7.s1(i2).l4.B3.i), "USD")));
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
