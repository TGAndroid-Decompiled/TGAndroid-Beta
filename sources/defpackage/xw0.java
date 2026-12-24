package defpackage;

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;
public final class xw0 implements Runnable {
    public final byte a;
    public final my0 b;

    public xw0(my0 my0Var, byte b) {
        this.a = b;
        this.b = my0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        my0 my0Var = this.b;
        switch (b) {
            case 0:
                px0 px0Var = my0Var.c;
                if (px0Var != null) {
                    px0Var.b();
                }
                LaunchActivity.L();
                return;
            case 1:
                if (my0Var.W) {
                    my0Var.W = false;
                    px0 px0Var2 = my0Var.c;
                    if (px0Var2 != null) {
                        px0Var2.t(false);
                    }
                }
                my0Var.a();
                my0Var.R = false;
                my0Var.T = 0L;
                my0Var.a0 = false;
                hy0 hy0Var = my0Var.a;
                if (hy0Var != null) {
                    hy0Var.onResume();
                    my0Var.a.reload();
                    return;
                }
                return;
            default:
                jy0 jy0Var = my0Var.N0;
                st0 st0Var = my0Var.o0;
                st0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", st0Var.c());
                    if (st0Var.c()) {
                        jSONObject.put("access_requested", st0Var.d);
                        if (st0Var.d) {
                            if (st0Var.e && st0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                my0Var.u(jy0Var, "location_checked", jSONObject);
                return;
        }
    }
}
