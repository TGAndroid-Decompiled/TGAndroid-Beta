package defpackage;

import org.json.JSONObject;
public final class xv0 implements Runnable {
    public final byte a;
    public final String[] b;
    public final int c;
    public final dx0 d;
    public final fx0 e;

    public xv0(String[] strArr, int i, dx0 dx0Var, fx0 fx0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = dx0Var;
        this.e = fx0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fx0 fx0Var = this.e;
        dx0 dx0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        hx0.t(i, dx0Var, fx0Var, "phone_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    hx0.t(i, dx0Var, fx0Var, "write_access_requested", jSONObject2);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
        }
    }
}
