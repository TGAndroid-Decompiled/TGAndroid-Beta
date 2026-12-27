package defpackage;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
public final class vv2 {
    public final byte a = 0;
    public t06 b;
    public ceh c;
    public s14 d;
    public boolean e;
    public boolean f;

    public vv2(List list, ceh cehVar, s14 s14Var, boolean z, boolean z2) {
        boolean z3 = true;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ((m14) it.next()).getClass();
        } else {
            z3 = false;
        }
        i4h.e("Composition must have at least one non-looping sequence.", z3);
        this.b = t06.q(list);
        this.c = cehVar;
        this.d = s14Var;
        this.e = z;
        this.f = z2;
    }

    public final vv2 a() {
        return new vv2(this.b, this.c, this.d, this.e, this.f);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                t06 t06Var = this.b;
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < t06Var.size(); i++) {
                        jSONArray.put(((m14) t06Var.get(i)).b());
                    }
                    jSONObject.put("sequences", jSONArray);
                    jSONObject.put("effects", this.d.a());
                    jSONObject.put("transmuxAudio", false);
                    jSONObject.put("transmuxVideo", this.e);
                    jSONObject.put("hdrMode", 0);
                    jSONObject.put("retainHdrFromUltraHdrImage", this.f);
                } catch (JSONException e) {
                    rmf.h("Composition", "JSON conversion failed.", e);
                    jSONObject = new JSONObject();
                }
                return jSONObject.toString();
            default:
                return super.toString();
        }
    }

    public vv2() {
    }
}
