package defpackage;

import org.json.JSONObject;
public final class yu0 implements fkc {
    public final byte a;
    public final pw0 b;
    public final nw0 c;

    public yu0(pw0 pw0Var, nw0 nw0Var, byte b) {
        this.a = b;
        this.b = pw0Var;
        this.c = nw0Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        nw0 nw0Var = this.c;
        pw0 pw0Var = this.b;
        switch (b) {
            case 0:
                pw0Var.u(nw0Var, "location_requested", (JSONObject) obj);
                return;
            case 1:
                pw0Var.u(nw0Var, "location_requested", (JSONObject) obj);
                return;
            default:
                if (((Boolean) obj).booleanValue()) {
                    pw0Var.u(nw0Var, "home_screen_added", null);
                    return;
                } else {
                    pw0Var.u(nw0Var, "home_screen_failed", pw0.x("UNSUPPORTED", "error"));
                    return;
                }
        }
    }
}
