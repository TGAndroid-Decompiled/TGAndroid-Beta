package defpackage;

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;
public final class ww0 implements Runnable {
    public final byte a;
    public final ly0 b;

    public ww0(ly0 ly0Var, byte b) {
        this.a = b;
        this.b = ly0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        ly0 ly0Var = this.b;
        switch (b) {
            case 0:
                ox0 ox0Var = ly0Var.c;
                if (ox0Var != null) {
                    ox0Var.b();
                }
                LaunchActivity.L();
                return;
            case 1:
                if (ly0Var.W) {
                    ly0Var.W = false;
                    ox0 ox0Var2 = ly0Var.c;
                    if (ox0Var2 != null) {
                        ox0Var2.t(false);
                    }
                }
                ly0Var.a();
                ly0Var.R = false;
                ly0Var.T = 0L;
                ly0Var.a0 = false;
                gy0 gy0Var = ly0Var.a;
                if (gy0Var != null) {
                    gy0Var.onResume();
                    ly0Var.a.reload();
                    return;
                }
                return;
            default:
                iy0 iy0Var = ly0Var.N0;
                rt0 rt0Var = ly0Var.o0;
                rt0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", rt0Var.c());
                    if (rt0Var.c()) {
                        jSONObject.put("access_requested", rt0Var.d);
                        if (rt0Var.d) {
                            if (rt0Var.e && rt0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                ly0Var.u(iy0Var, "location_checked", jSONObject);
                return;
        }
    }
}
