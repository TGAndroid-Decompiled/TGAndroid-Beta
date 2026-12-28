package defpackage;

import org.json.JSONObject;
public abstract class xu9 {
    public static final yd3 a;

    static {
        r36 r36Var = new r36();
        q90 q90Var = q90.a;
        r36Var.a(xu9.class, q90Var);
        r36Var.a(mc0.class, q90Var);
        a = new yd3(r36Var, (byte) 21);
    }

    public static mc0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new mc0(string, string2, string3, string4, j);
    }
}
