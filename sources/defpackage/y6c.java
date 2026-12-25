package defpackage;

import android.content.SharedPreferences;
import java.util.ArrayList;
import org.json.JSONObject;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public final class y6c {
    public String a = "";
    public String b = "";
    public String c = "";
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public float k;
    public long l;
    public long m;
    public long n;
    public boolean o;
    public c7c p;
    public b7c q;
    public float r;
    public ArrayList s;
    public TLRPC.WallPaper t;

    public final void a() {
        a.b.getSharedPreferences("themeconfig", 0).edit().remove(b()).commit();
        uhd.e(this.a).delete();
        uhd.e(this.b).delete();
    }

    public final String b() {
        b7c b7cVar = this.q;
        c7c c7cVar = this.p;
        if (b7cVar != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(c7cVar.a);
            sb.append("_");
            return bxb.j(sb, this.q.a, "_owp");
        }
        return y50.k(new StringBuilder(), c7cVar.a, "_owp");
    }

    public final void c() {
        try {
            String b = b();
            SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("wall", this.a);
            jSONObject.put("owall", this.b);
            jSONObject.put("pColor", this.d);
            jSONObject.put("pGrColor", this.e);
            jSONObject.put("pGrColor2", this.f);
            jSONObject.put("pGrColor3", this.g);
            jSONObject.put("pGrAngle", this.h);
            String str = this.c;
            if (str == null) {
                str = "";
            }
            jSONObject.put("wallSlug", str);
            jSONObject.put("wBlur", this.i);
            jSONObject.put("wMotion", this.j);
            jSONObject.put("pIntensity", this.k);
            edit.putString(b, jSONObject.toString());
            edit.commit();
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }
}
