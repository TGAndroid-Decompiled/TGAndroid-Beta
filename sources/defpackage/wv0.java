package defpackage;

import org.json.JSONObject;
public final class wv0 implements yvc {
    public final byte a;
    public final nx0 b;
    public final kx0 c;

    public wv0(nx0 nx0Var, kx0 kx0Var, byte b) {
        this.a = b;
        this.b = nx0Var;
        this.c = kx0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kx0 kx0Var = this.c;
        nx0 nx0Var = this.b;
        switch (b) {
            case 0:
                nx0Var.u(kx0Var, "location_requested", (JSONObject) obj);
                return;
            case 1:
                nx0Var.u(kx0Var, "location_requested", (JSONObject) obj);
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    nx0Var.u(kx0Var, "home_screen_added", null);
                    return;
                } else {
                    nx0Var.u(kx0Var, "home_screen_failed", nx0.x("UNSUPPORTED", "error"));
                    return;
                }
        }
    }
}
