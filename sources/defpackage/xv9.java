package defpackage;

import org.json.JSONObject;
public abstract class xv9 {
    public static final wl4 a;

    static {
        h36 h36Var = new h36();
        x80 x80Var = x80.a;
        h36Var.a(xv9.class, x80Var);
        h36Var.a(tb0.class, x80Var);
        a = new wl4(h36Var, (byte) 12);
    }

    public static tb0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new tb0(string, string2, string3, string4, j);
    }
}
