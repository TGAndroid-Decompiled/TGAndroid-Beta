package defpackage;

import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
public final class vv0 implements rvc {
    public final byte a;
    public final nx0 b;
    public final kx0 c;

    public vv0(nx0 nx0Var, kx0 kx0Var, byte b) {
        this.a = b;
        this.b = nx0Var;
        this.c = kx0Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        qw0 qw0Var;
        String str;
        byte b = this.a;
        kx0 kx0Var = this.c;
        nx0 nx0Var = this.b;
        switch (b) {
            case 0:
                String str2 = (String) obj2;
                nx0Var.u(kx0Var, "emoji_status_access_requested", nx0.x(str2, "status"));
                if (((Boolean) obj).booleanValue() && "allowed".equalsIgnoreCase(str2) && (qw0Var = nx0Var.c) != null) {
                    qw0Var.a();
                    return;
                }
                return;
            case 1:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                if (nx0Var.c != null && bool.booleanValue()) {
                    nx0Var.c.w(bool2.booleanValue());
                }
                nx0Var.o0.i(new wv0(nx0Var, kx0Var, (byte) 1));
                return;
            case 2:
                String str3 = (String) obj2;
                if (((Boolean) obj).booleanValue()) {
                    tq0 tq0Var = nx0Var.n0;
                    tq0Var.e = true;
                    tq0Var.i();
                }
                nx0Var.s(kx0Var);
                return;
            case 3:
                Boolean bool3 = (Boolean) obj;
                String str4 = (String) obj2;
                if (bool3.booleanValue()) {
                    nx0Var.n0.e = true;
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
                    nx0Var.u(kx0Var, "biometry_auth_requested", jSONObject);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            default:
                String str5 = (String) obj;
                TLRPC.Document document = (TLRPC.Document) obj2;
                if (str5 == null) {
                    nx0Var.u(kx0Var, "emoji_status_set", null);
                    qw0 qw0Var2 = nx0Var.c;
                    if (qw0Var2 != null) {
                        qw0Var2.d(document);
                        return;
                    }
                    return;
                }
                nx0Var.u(kx0Var, "emoji_status_failed", nx0.x(str5, "error"));
                return;
        }
    }
}
