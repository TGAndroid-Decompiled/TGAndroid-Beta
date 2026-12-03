package defpackage;

import org.json.JSONObject;
public final class xu0 implements pic {
    public final byte a;
    public final ow0 b;
    public final mw0 c;

    public xu0(ow0 ow0Var, mw0 mw0Var, byte b) {
        this.a = b;
        this.b = ow0Var;
        this.c = mw0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mw0 mw0Var = this.c;
        ow0 ow0Var = this.b;
        switch (b) {
            case 0:
                ow0Var.u(mw0Var, "location_requested", (JSONObject) obj);
                return;
            case 1:
                ow0Var.u(mw0Var, "location_requested", (JSONObject) obj);
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    ow0Var.u(mw0Var, "home_screen_added", null);
                    return;
                } else {
                    ow0Var.u(mw0Var, "home_screen_failed", ow0.x("UNSUPPORTED", "error"));
                    return;
                }
        }
    }
}
