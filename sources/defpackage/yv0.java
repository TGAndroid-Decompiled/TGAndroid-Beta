package defpackage;

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;
public final class yv0 implements Runnable {
    public final byte a;
    public final nx0 b;

    public yv0(nx0 nx0Var, byte b) {
        this.a = b;
        this.b = nx0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        nx0 nx0Var = this.b;
        switch (b) {
            case 0:
                qw0 qw0Var = nx0Var.c;
                if (qw0Var != null) {
                    qw0Var.b();
                }
                LaunchActivity.K();
                return;
            case 1:
                if (nx0Var.W) {
                    nx0Var.W = false;
                    qw0 qw0Var2 = nx0Var.c;
                    if (qw0Var2 != null) {
                        qw0Var2.t(false);
                    }
                }
                nx0Var.a();
                nx0Var.R = false;
                nx0Var.T = 0L;
                nx0Var.a0 = false;
                ix0 ix0Var = nx0Var.a;
                if (ix0Var != null) {
                    ix0Var.onResume();
                    nx0Var.a.reload();
                    return;
                }
                return;
            default:
                kx0 kx0Var = nx0Var.N0;
                ss0 ss0Var = nx0Var.o0;
                ss0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", ss0Var.c());
                    if (ss0Var.c()) {
                        jSONObject.put("access_requested", ss0Var.d);
                        if (ss0Var.d) {
                            if (ss0Var.e && ss0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
                nx0Var.u(kx0Var, "location_checked", jSONObject);
                return;
        }
    }
}
