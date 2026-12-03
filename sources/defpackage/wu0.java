package defpackage;

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
public final class wu0 implements iic {
    public final byte a;
    public final ow0 b;
    public final mw0 c;

    public wu0(ow0 ow0Var, mw0 mw0Var, byte b) {
        this.a = b;
        this.b = ow0Var;
        this.c = mw0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        sv0 sv0Var;
        String str;
        byte b = this.a;
        mw0 mw0Var = this.c;
        ow0 ow0Var = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                ow0Var.u(mw0Var, "emoji_status_access_requested", ow0.x(str2, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str2) && (sv0Var = ow0Var.c) != null) {
                    sv0Var.a();
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (ow0Var.c != null && bool.booleanValue()) {
                    ow0Var.c.w(bool2.booleanValue());
                }
                ow0Var.l0.i(new xu0(ow0Var, mw0Var, (byte) 1));
                return;
            case 2:
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    rp0 rp0Var = ow0Var.k0;
                    rp0Var.e = true;
                    rp0Var.i();
                }
                ow0Var.s(mw0Var);
                return;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str4 = (String) obj2;
                if (bool3.booleanValue()) {
                    ow0Var.k0.e = true;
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
                    ow0Var.u(mw0Var, "biometry_auth_requested", jSONObject);
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            default:
                String str5 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str5 == null) {
                    ow0Var.u(mw0Var, "emoji_status_set", null);
                    sv0 sv0Var2 = ow0Var.c;
                    if (sv0Var2 != null) {
                        sv0Var2.d(document);
                        return;
                    }
                    return;
                }
                ow0Var.u(mw0Var, "emoji_status_failed", ow0.x(str5, "error"));
                return;
        }
    }
}
