package defpackage;

import org.json.JSONObject;
public final class xw0 implements Runnable {
    public final byte a;
    public final String[] b;
    public final int c;
    public final cy0 d;
    public final ey0 e;

    public xw0(String[] strArr, int i, cy0 cy0Var, ey0 ey0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = cy0Var;
        this.e = ey0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ey0 ey0Var = this.e;
        cy0 cy0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        hy0.t(i, cy0Var, ey0Var, "phone_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        mk4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    hy0.t(i, cy0Var, ey0Var, "write_access_requested", jSONObject2);
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
        }
    }
}
