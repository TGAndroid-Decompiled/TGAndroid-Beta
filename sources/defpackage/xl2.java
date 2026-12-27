package defpackage;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
public final class xl2 {
    public final ArrayList a;

    public xl2(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new u59(optJSONObject));
                }
            }
        }
        this.a = arrayList;
    }

    public final wl2 a(int i) {
        return (wl2) this.a.get(i);
    }

    public final ArrayList b(int i, int i2, int i3, boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.a;
        ArrayList arrayList3 = new ArrayList(arrayList2);
        int size = arrayList3.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList3.get(i4);
            i4++;
            int[] iArr = (int[]) obj;
            if (!z || iArr[2] != 0) {
                if (i3 != 0) {
                    if (iArr[2] <= i3) {
                        arrayList.add(iArr);
                        arrayList2.remove(iArr);
                    }
                } else if (iArr[0] == i) {
                    if (i2 != 0 && iArr[1] != i2) {
                    }
                    arrayList.add(iArr);
                    arrayList2.remove(iArr);
                }
            }
        }
        return arrayList;
    }

    public xl2(ArrayList arrayList) {
        this.a = arrayList;
    }

    public xl2(wl2 wl2Var) {
        ArrayList arrayList = new ArrayList(1);
        this.a = arrayList;
        arrayList.add(wl2Var);
    }

    public xl2() {
        this.a = new ArrayList();
    }
}
