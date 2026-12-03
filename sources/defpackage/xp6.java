package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class xp6 implements Runnable {
    public final byte a;
    public final cq6 b;

    public xp6(cq6 cq6Var, byte b) {
        this.a = b;
        this.b = cq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cq6 cq6Var = this.b;
        switch (b) {
            case 0:
                cq6Var.b0();
                return;
            default:
                Activity parentActivity = cq6Var.getParentActivity();
                Activity parentActivity2 = cq6Var.getParentActivity();
                vq3 vq3Var = kia.m;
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
