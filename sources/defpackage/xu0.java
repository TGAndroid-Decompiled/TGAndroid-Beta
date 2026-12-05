package defpackage;

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
public final class xu0 implements yjc {
    public final byte a;
    public final pw0 b;
    public final nw0 c;

    public xu0(pw0 pw0Var, nw0 nw0Var, byte b) {
        this.a = b;
        this.b = pw0Var;
        this.c = nw0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        tv0 tv0Var;
        String str;
        byte b = this.a;
        nw0 nw0Var = this.c;
        pw0 pw0Var = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                pw0Var.u(nw0Var, "emoji_status_access_requested", pw0.x(str2, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str2) && (tv0Var = pw0Var.c) != null) {
                    tv0Var.a();
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (pw0Var.c != null && bool.booleanValue()) {
                    pw0Var.c.w(bool2.booleanValue());
                }
                pw0Var.l0.i(new yu0(pw0Var, nw0Var, (byte) 1));
                return;
            case 2:
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    sp0 sp0Var = pw0Var.k0;
                    sp0Var.e = true;
                    sp0Var.i();
                }
                pw0Var.s(nw0Var);
                return;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str4 = (String) obj2;
                if (bool3.booleanValue()) {
                    pw0Var.k0.e = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (bool3.booleanValue()) {
                        str = "authorized";
                    } else {
                        str = "failed";
                    }
                    jSONObject.put("status", str);
                    jSONObject.put("token", str4);
                    pw0Var.u(nw0Var, "biometry_auth_requested", jSONObject);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            default:
                String str5 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str5 == null) {
                    pw0Var.u(nw0Var, "emoji_status_set", null);
                    tv0 tv0Var2 = pw0Var.c;
                    if (tv0Var2 != null) {
                        tv0Var2.d(document);
                        return;
                    }
                    return;
                }
                pw0Var.u(nw0Var, "emoji_status_failed", pw0.x(str5, "error"));
                return;
        }
    }
}
