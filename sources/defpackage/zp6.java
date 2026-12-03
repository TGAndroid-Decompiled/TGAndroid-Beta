package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class zp6 implements Runnable {
    public final byte a;
    public final eq6 b;

    public zp6(eq6 eq6Var, byte b) {
        this.a = b;
        this.b = eq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eq6 eq6Var = this.b;
        switch (b) {
            case 0:
                eq6Var.b0();
                return;
            default:
                Activity parentActivity = eq6Var.getParentActivity();
                Activity parentActivity2 = eq6Var.getParentActivity();
                wq3 wq3Var = lia.m;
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
