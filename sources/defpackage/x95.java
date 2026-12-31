package defpackage;

import org.json.JSONObject;
public final class x95 {
    public final u1d a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final z95 f;
    public final byte[] g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final int l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public Runnable r;

    public x95(fvd fvdVar, t1d t1dVar, JSONObject jSONObject, String str, byte[] bArr) {
        z95 z95Var;
        this.a = fvdVar.session;
        this.b = t1dVar.msg_id;
        this.c = t1dVar.expires;
        t1dVar.body.clone();
        this.i = t1dVar.trace_id;
        this.d = jSONObject.getString("id");
        this.e = jSONObject.optString("method");
        int optInt = jSONObject.optInt("errorCode", -1);
        this.l = optInt;
        String str2 = null;
        this.j = jSONObject.optString("errorMessage", null);
        if (optInt < 0 && jSONObject.has("transaction")) {
            z95Var = new z95(jSONObject.getJSONObject("transaction"));
        } else {
            z95Var = null;
        }
        this.f = z95Var;
        if (optInt < 0 && jSONObject.has("data")) {
            str2 = jSONObject.getJSONObject("data").toString();
        }
        this.k = str2;
        this.h = str;
        this.g = (byte[]) bArr.clone();
    }
}
