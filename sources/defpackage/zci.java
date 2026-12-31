package defpackage;

import java.util.Date;
import org.json.JSONObject;
public abstract class zci {
    public static c27 a(String str) {
        String str2;
        JSONObject jSONObject = new JSONObject(str);
        String a = uai.a(jSONObject.getString("id"));
        long j = jSONObject.getLong("created");
        jSONObject.getBoolean("livemode");
        if ("card".equals(uai.a(jSONObject.getString("type")))) {
            str2 = "card";
        } else {
            str2 = null;
        }
        Boolean valueOf = Boolean.valueOf(jSONObject.getBoolean("used"));
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        be1 be1Var = new be1(null, Integer.valueOf(jSONObject2.getInt("exp_month")), Integer.valueOf(jSONObject2.getInt("exp_year")), null, uai.a(jSONObject2.optString("name")), uai.a(jSONObject2.optString("address_line1")), uai.a(jSONObject2.optString("address_line2")), uai.a(jSONObject2.optString("address_city")), uai.a(jSONObject2.optString("address_state")), uai.a(jSONObject2.optString("address_zip")), uai.a(jSONObject2.optString("address_country")), yai.a(uai.a(jSONObject2.optString("brand"))), uai.a(jSONObject2.optString("last4")), uai.a(jSONObject2.optString("fingerprint")), yai.b(uai.a(jSONObject2.optString("funding"))), uai.a(jSONObject2.optString("country")), uai.a(jSONObject2.optString("currency")));
        new Date(j * 1000);
        return new c27(a, valueOf, be1Var, str2);
    }
}
