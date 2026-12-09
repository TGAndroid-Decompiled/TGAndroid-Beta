package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class x9f {
    public static kv9 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = w8f.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(w8f.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        ke1 ke1Var = new ke1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, w8f.a(jSONObject2.optString("name")), w8f.a(jSONObject2.optString("address_line1")), w8f.a(jSONObject2.optString("address_line2")), w8f.a(jSONObject2.optString("address_city")), w8f.a(jSONObject2.optString("address_state")), w8f.a(jSONObject2.optString("address_zip")), w8f.a(jSONObject2.optString("address_country")), y8f.a(w8f.a(jSONObject2.optString("brand"))), w8f.a(jSONObject2.optString("last4")), w8f.a(jSONObject2.optString("fingerprint")), y8f.b(w8f.a(jSONObject2.optString("funding"))), w8f.a(jSONObject2.optString("country")), w8f.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new kv9(a, valueOf, ke1Var, str2);
    }
}
