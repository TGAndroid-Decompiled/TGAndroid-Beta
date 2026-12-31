package defpackage;

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
public final class zh2 {
    public final ArrayList a;

    public zh2(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new xt8(optJSONObject));
                }
            }
        }
        this.a = arrayList;
    }

    public final synchronized List a() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.a));
    }

    public final yh2 b(int i) {
        return (yh2) this.a.get(i);
    }

    public zh2(ArrayList arrayList) {
        this.a = arrayList;
    }

    public zh2(yh2 yh2Var) {
        ArrayList arrayList = new ArrayList(1);
        this.a = arrayList;
        arrayList.add(yh2Var);
    }

    public zh2() {
        this.a = new ArrayList();
    }
}
