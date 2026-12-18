package org.telegram.ui;

import android.content.Intent;
import android.os.Bundle;
public class ContactsWidgetConfigActivity extends ExternalActionActivity {
    public static final int J = 0;
    public int I = 0;

    @Override
    public final void d(Intent intent, boolean z, boolean z2, boolean z3, int i, int i2) {
        if (!c(intent, z, z2, z3, i, i2)) {
            return;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.I = extras.getInt("appWidgetId", 0);
        }
        if (this.I != 0) {
            nk4.k(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            h04 h04Var = new h04(1, this.I);
            h04Var.H = new lz2(this, (byte) 0);
            if (cm.R1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, h04Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, h04Var);
            }
            if (!cm.R1()) {
                this.e.setVisibility(8);
            }
            this.c.d0();
            if (cm.R1()) {
                this.d.d0();
            }
            intent.setAction(null);
            return;
        }
        finish();
    }
}
