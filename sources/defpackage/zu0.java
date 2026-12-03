package defpackage;

import org.json.JSONObject;
import org.telegram.ui.LaunchActivity;
public final class zu0 implements Runnable {
    public final byte a;
    public final ow0 b;

    public zu0(ow0 ow0Var, byte b) {
        this.a = b;
        this.b = ow0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = false;
        ow0 ow0Var = this.b;
        switch (b) {
            case 0:
                sv0 sv0Var = ow0Var.c;
                if (sv0Var != null) {
                    sv0Var.b();
                }
                LaunchActivity.K();
                return;
            case 1:
                if (ow0Var.T) {
                    ow0Var.T = false;
                    sv0 sv0Var2 = ow0Var.c;
                    if (sv0Var2 != null) {
                        sv0Var2.t(false);
                    }
                }
                ow0Var.a();
                ow0Var.O = false;
                ow0Var.Q = 0L;
                ow0Var.U = false;
                kw0 kw0Var = ow0Var.a;
                if (kw0Var != null) {
                    kw0Var.onResume();
                    ow0Var.a.reload();
                    return;
                }
                return;
            default:
                mw0 mw0Var = ow0Var.K0;
                qr0 qr0Var = ow0Var.l0;
                qr0Var.getClass();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("available", qr0Var.c());
                    if (qr0Var.c()) {
                        jSONObject.put("access_requested", qr0Var.d);
                        if (qr0Var.d) {
                            if (qr0Var.e && qr0Var.a()) {
                                z = true;
                            }
                            jSONObject.put("access_granted", z);
                        }
                    }
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                ow0Var.u(mw0Var, "location_checked", jSONObject);
                return;
        }
    }
}
