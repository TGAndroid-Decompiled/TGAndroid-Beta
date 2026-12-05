package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
public final class w50 extends c4 {
    public static final Parcelable.Creator<w50> CREATOR = new htd((byte) 7);
    public final mkc a;
    public final ube b;
    public final x50 c;
    public final ipe d;
    public final String e;

    public w50(mkc mkcVar, ube ubeVar, x50 x50Var, ipe ipeVar, String str) {
        this.a = mkcVar;
        this.b = ubeVar;
        this.c = x50Var;
        this.d = ipeVar;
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
            mkc mkcVar = this.a;
            if (mkcVar != null) {
                jSONObject.put("uvm", mkcVar.b());
            }
            ipe ipeVar = this.d;
            if (ipeVar != null) {
                jSONObject.put("prf", ipeVar.b());
            }
            String str = this.e;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            ucc.g("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w50)) {
            return false;
        }
        w50 w50Var = (w50) obj;
        if (!k3f.a(this.a, w50Var.a) || !k3f.a(this.b, w50Var.b) || !k3f.a(this.c, w50Var.c) || !k3f.a(this.d, w50Var.d) || !k3f.a(this.e, w50Var.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }

    public final String toString() {
        return wx6.o("AuthenticationExtensionsClientOutputs{", b().toString(), "}");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 1, this.a, i);
        q6f.k(parcel, 2, this.b, i);
        q6f.k(parcel, 3, this.c, i);
        q6f.k(parcel, 4, this.d, i);
        q6f.l(parcel, 5, this.e);
        q6f.s(parcel, r);
    }
}
