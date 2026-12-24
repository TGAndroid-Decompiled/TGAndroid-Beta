package org.telegram.ui;

import android.content.Intent;
import android.os.Bundle;
public class ChatsWidgetConfigActivity extends ExternalActionActivity {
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
            ho4.j(10, "onlySelect", "dialogsType", true).putBoolean("allowSwitchAccount", true);
            vx3 vx3Var = new vx3(0, this.F);
            vx3Var.E = new bf1(this, (byte) 28);
            if (bm.S1()) {
                if (this.d.getFragmentStack().isEmpty()) {
                    this.d.b(-1, vx3Var);
                }
            } else if (this.c.getFragmentStack().isEmpty()) {
                this.c.b(-1, vx3Var);
            }
            if (!bm.S1()) {
                this.e.setVisibility(8);
            }
            this.c.d0();
            if (bm.S1()) {
                this.d.d0();
            }
            intent.setAction(null);
            return;
        }
        finish();
    }
}
