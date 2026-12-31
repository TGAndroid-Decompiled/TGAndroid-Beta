package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
public final class z85 implements rjf {
    public final byte a = 0;
    public final aa5 b;
    public final u1d c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public z85(aa5 aa5Var, ye2 ye2Var, u1d u1dVar, String str, byte[] bArr, JSONArray jSONArray, r8d r8dVar) {
        this.b = aa5Var;
        this.f = ye2Var;
        this.c = u1dVar;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = r8dVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        aa5 aa5Var = this.b;
        switch (b) {
            case 0:
                i75 i75Var = (i75) this.f;
                v75 v75Var = (v75) this.g;
                u1d u1dVar = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                w95 w95Var = (w95) this.h;
                evd evdVar = (evd) obj;
                jxb jxbVar = (jxb) obj2;
                aa5Var.getClass();
                if (jxbVar == null && evdVar != null) {
                    Utilities.e.b(new ep0(aa5Var, v75Var, u1dVar, str, bArr, w95Var, evdVar, i75Var, (byte) 4));
                    return;
                } else {
                    i75Var.a(aa5.z(jxbVar, "registerKey"));
                    return;
                }
            default:
                ye2 ye2Var = (ye2) this.f;
                u1d u1dVar2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                r8d r8dVar = (r8d) this.h;
                v75 v75Var2 = (v75) obj;
                String str3 = (String) obj2;
                aa5Var.getClass();
                if (str3 == null && v75Var2 != null) {
                    v75 b2 = v75Var2.b();
                    Utilities.e.b(new ep0(aa5Var, b2, u1dVar2, str2, bArr2, jSONArray, r8dVar, new ye2(b2, ye2Var, (byte) 24), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                ye2Var.a(null, str3);
                return;
        }
    }

    public z85(aa5 aa5Var, i75 i75Var, v75 v75Var, u1d u1dVar, String str, byte[] bArr, w95 w95Var) {
        this.b = aa5Var;
        this.f = i75Var;
        this.g = v75Var;
        this.c = u1dVar;
        this.d = str;
        this.e = bArr;
        this.h = w95Var;
    }
}
