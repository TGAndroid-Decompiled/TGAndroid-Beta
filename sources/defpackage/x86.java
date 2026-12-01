package defpackage;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class x86 extends iv3 {
    public boolean F;
    public final z86 G;

    public x86(z86 z86Var, Context context, String str, ysb ysbVar) {
        super(context, str, false, false, -1, ysbVar);
        this.G = z86Var;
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
            z86 z86Var = this.G;
            TextView textView = z86Var.s;
            if (z86Var.getConnectionsManager().isTestBackend()) {
                i = 2131745871;
            } else {
                i = 2131745874;
            }
            ni0 h = ni0.h();
            i2 = ((e) this.G).currentAccount;
            textView.setText(ve6.a0(null, null, i, h.e((long) ((parseLong / 1000.0d) * fg7.s1(i2).l4.B3.i), "USD")));
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
