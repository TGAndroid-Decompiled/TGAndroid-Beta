package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONObject;
public final class zda extends e4 {
    public static final Parcelable.Creator<zda> CREATOR = new d3h((byte) 4);
    public final bx6 a;
    public String b;
    public final JSONObject c;

    public zda(bx6 bx6Var, JSONObject jSONObject) {
        this.a = bx6Var;
        this.c = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zda)) {
            return false;
        }
        zda zdaVar = (zda) obj;
        if (!m06.a(this.c, zdaVar.c)) {
            return false;
        }
        return t5i.a(this.a, zdaVar.a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, String.valueOf(this.c)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        String jSONObject;
        JSONObject jSONObject2 = this.c;
        if (jSONObject2 == null) {
            jSONObject = null;
        } else {
            jSONObject = jSONObject2.toString();
        }
        this.b = jSONObject;
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 2, this.a, i);
        o8i.l(parcel, 3, this.b);
        o8i.s(parcel, r);
    }
}
