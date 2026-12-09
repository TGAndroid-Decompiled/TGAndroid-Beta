package defpackage;

import org.json.JSONObject;
public abstract class wu9 {
    public static final wr3 a;

    static {
        l26 l26Var = new l26();
        w80 w80Var = w80.a;
        l26Var.a(wu9.class, w80Var);
        l26Var.a(sb0.class, w80Var);
        a = new wr3(l26Var, (byte) 13);
    }

    public static sb0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new sb0(string, string2, string3, string4, j);
    }
}
