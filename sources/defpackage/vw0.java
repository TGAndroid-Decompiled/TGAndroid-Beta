package defpackage;

import org.json.JSONObject;
public final class vw0 implements kyc {
    public final byte a;
    public final my0 b;
    public final jy0 c;

    public vw0(my0 my0Var, jy0 jy0Var, byte b) {
        this.a = b;
        this.b = my0Var;
        this.c = jy0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jy0 jy0Var = this.c;
        my0 my0Var = this.b;
        switch (b) {
            case 0:
                my0Var.u(jy0Var, "location_requested", (JSONObject) obj);
                return;
            case 1:
                my0Var.u(jy0Var, "location_requested", (JSONObject) obj);
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    my0Var.u(jy0Var, "home_screen_added", null);
                    return;
                } else {
                    my0Var.u(jy0Var, "home_screen_failed", my0.x("UNSUPPORTED", "error"));
                    return;
                }
        }
    }
}
