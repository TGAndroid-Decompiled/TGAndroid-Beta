package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class y50 extends c4 {
    public static final Parcelable.Creator<y50> CREATOR = new iod((byte) 7);
    public final yfc a;
    public final x6e b;
    public final z50 c;
    public final lke d;
    public final String e;

    public y50(yfc yfcVar, x6e x6eVar, z50 z50Var, lke lkeVar, String str) {
        this.a = yfcVar;
        this.b = x6eVar;
        this.c = z50Var;
        this.d = lkeVar;
        this.e = str;
    }

    public final JSONObject b() {
        try {
            JSONObject jSONObject = new JSONObject();
            z50 z50Var = this.c;
            if (z50Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", z50Var.a);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            yfc yfcVar = this.a;
            if (yfcVar != null) {
                jSONObject.put("uvm", yfcVar.b());
            }
            lke lkeVar = this.d;
            if (lkeVar != null) {
                jSONObject.put("prf", lkeVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            okb.h("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y50)) {
            return false;
        }
        y50 y50Var = (y50) obj;
        if (!fye.a(this.a, y50Var.a) || !fye.a(this.b, y50Var.b) || !fye.a(this.c, y50Var.c) || !fye.a(this.d, y50Var.d) || !fye.a(this.e, y50Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return te4.y("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 1, this.a, i);
        m1f.k(parcel, 2, this.b, i);
        m1f.k(parcel, 3, this.c, i);
        m1f.k(parcel, 4, this.d, i);
        m1f.l(parcel, 5, this.e);
        m1f.s(parcel, r);
    }
}
