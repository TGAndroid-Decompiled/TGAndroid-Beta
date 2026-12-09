package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
public final class wr6 implements Runnable {
    public final byte a;
    public final as6 b;

    public wr6(as6 as6Var, byte b) {
        this.a = b;
        this.b = as6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        as6 as6Var = this.b;
        switch (b) {
            case 0:
                as6Var.b0();
                return;
            default:
                Activity parentActivity = as6Var.getParentActivity();
                Activity parentActivity2 = as6Var.getParentActivity();
                er3 er3Var = zka.m;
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
