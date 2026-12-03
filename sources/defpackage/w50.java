package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class w50 extends c4 {
    public static final Parcelable.Creator<w50> CREATOR = new rrd((byte) 7);
    public final xic a;
    public final eae b;
    public final x50 c;
    public final sne d;
    public final String e;

    public w50(xic xicVar, eae eaeVar, x50 x50Var, sne sneVar, String str) {
        this.a = xicVar;
        this.b = eaeVar;
        this.c = x50Var;
        this.d = sneVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            x50 x50Var = this.c;
            if (x50Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", x50Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            xic xicVar = this.a;
            if (xicVar != null) {
                jSONObject.put("uvm", xicVar.b());
            }
            sne sneVar = this.d;
            if (sneVar != null) {
                jSONObject.put("prf", sneVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            rkc.f("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w50)) {
            return false;
        }
        w50 w50Var = (w50) obj;
        if (!p1f.a(this.a, w50Var.a) || !p1f.a(this.b, w50Var.b) || !p1f.a(this.c, w50Var.c) || !p1f.a(this.d, w50Var.d) || !p1f.a(this.e, w50Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return en4.x("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.k(parcel, 2, this.b, i);
        v4f.k(parcel, 3, this.c, i);
        v4f.k(parcel, 4, this.d, i);
        v4f.l(parcel, 5, this.e);
        v4f.s(parcel, r);
    }
}
