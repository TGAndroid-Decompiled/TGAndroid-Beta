package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class x8f {
    public static du9 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = w7f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(w7f.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ae1 ae1Var = new ae1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, w7f.a(jSONObject2.optString("name")), w7f.a(jSONObject2.optString("address_line1")), w7f.a(jSONObject2.optString("address_line2")), w7f.a(jSONObject2.optString("address_city")), w7f.a(jSONObject2.optString("address_state")), w7f.a(jSONObject2.optString("address_zip")), w7f.a(jSONObject2.optString("address_country")), y7f.a(w7f.a(jSONObject2.optString("brand"))), w7f.a(jSONObject2.optString("last4")), w7f.a(jSONObject2.optString("fingerprint")), y7f.b(w7f.a(jSONObject2.optString("funding"))), w7f.a(jSONObject2.optString("country")), w7f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new du9(a, valueOf, ae1Var, str2);
    }
}
