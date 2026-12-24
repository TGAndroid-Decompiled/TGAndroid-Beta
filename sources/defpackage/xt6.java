package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class xt6 implements Runnable {
    public final byte a;
    public final bu6 b;

    public xt6(bu6 bu6Var, byte b) {
        this.a = b;
        this.b = bu6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bu6 bu6Var = this.b;
        switch (b) {
            case 0:
                bu6Var.b0();
                return;
            default:
                Activity parentActivity = bu6Var.getParentActivity();
                Activity parentActivity2 = bu6Var.getParentActivity();
                xr3 xr3Var = goa.m;
                boolean z = parentActivity2.getSharedPreferences("shapedetector_conf", 0).getBoolean("learning", false);
                SharedPreferences.Editor edit = parentActivity.getSharedPreferences("shapedetector_conf", 0).edit();
                if (z) {
                    edit.clear();
                } else {
                    edit.putBoolean("learning", true);
                }
                edit.apply();
                return;
        }
    }
}
