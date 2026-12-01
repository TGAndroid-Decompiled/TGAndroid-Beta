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
            nf4.j(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            bw3 bw3Var = new bw3(1, this.F);
            bw3Var.E = new ku2(this, (byte) 2);
            if (gl.P1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, bw3Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, bw3Var);
            }
            if (!gl.P1()) {
                this.e.setVisibility(8);
            }
            this.c.e0();
            if (gl.P1()) {
                this.d.e0();
            }
            intent.setAction(null);
            return;
        }
        finish();
    }
}
