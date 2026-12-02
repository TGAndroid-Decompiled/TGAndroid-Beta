package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class yp6 implements Runnable {
    public final byte a;
    public final dq6 b;

    public yp6(dq6 dq6Var, byte b) {
        this.a = b;
        this.b = dq6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dq6 dq6Var = this.b;
        switch (b) {
            case 0:
                dq6Var.b0();
                return;
            default:
                Activity parentActivity = dq6Var.getParentActivity();
                Activity parentActivity2 = dq6Var.getParentActivity();
                vq3 vq3Var = lia.m;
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
