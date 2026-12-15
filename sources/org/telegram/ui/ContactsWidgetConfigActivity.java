package org.telegram.ui;

import android.content.Intent;
import android.os.Bundle;
public class ContactsWidgetConfigActivity extends ExternalActionActivity {
    public static final int G = 0;
    public int F = 0;

    @Override
    public final void d(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (!c(intent, z, z2, z3, i, i2)) {
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.F = extras.getInt("appWidgetId", 0);
        }
        if (this.F != 0) {
            go4.j(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            rx3 rx3Var = new rx3(1, this.F);
            rx3Var.E = new ow2(this, (byte) 1);
            if (bm.R1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, rx3Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, rx3Var);
            }
            if (!bm.R1()) {
                this.e.setVisibility(8);
            }
            this.c.d0();
            if (bm.R1()) {
                this.d.d0();
            }
            intent.setAction(null);
            return;
        }
        finish();
    }
}
