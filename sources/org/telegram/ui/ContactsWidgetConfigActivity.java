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
            of4.l(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            rw3 rw3Var = new rw3(1, this.I);
            rw3Var.H = new mm2(this, (byte) 3);
            if (pm.S1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, rw3Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, rw3Var);
            }
            if (!pm.S1()) {
                this.e.setVisibility(8);
            }
            this.c.e0();
            if (pm.S1()) {
                this.d.e0();
            }
            intent.setAction(null);
            return;
        }
        finish();
    }
}
