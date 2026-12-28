package defpackage;

import org.json.JSONObject;
public final class xv0 implements Runnable {
    public final byte a;
    public final String[] b;
    public final int c;
    public final cx0 d;
    public final ex0 e;

    public xv0(String[] strArr, int i, cx0 cx0Var, ex0 ex0Var, byte b) {
        this.a = b;
        this.b = strArr;
        this.c = i;
        this.d = cx0Var;
        this.e = ex0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ex0 ex0Var = this.e;
        cx0 cx0Var = this.d;
        int i = this.c;
        String[] strArr = this.b;
        switch (b) {
            case 0:
                if (strArr[0] != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("status", strArr[0]);
                        hx0.t(i, cx0Var, ex0Var, "phone_requested", jSONObject);
                        return;
                    } catch (Exception e) {
                        tg4.g(e, true);
                        return;
                    }
                }
                return;
            default:
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("status", strArr[0]);
                    hx0.t(i, cx0Var, ex0Var, "write_access_requested", jSONObject2);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
        }
    }
}
