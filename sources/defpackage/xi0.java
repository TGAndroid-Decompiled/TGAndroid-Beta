package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
public final class xi0 extends e4 {
    public static final Parcelable.Creator<xi0> CREATOR = new veg((byte) 19);
    public final boolean a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public final ArrayList f;
    public final boolean h;

    public xi0(boolean z, String str, String str2, boolean z2, String str3, ArrayList arrayList, boolean z3) {
        boolean z4 = true;
        if (z2 && z3) {
            z4 = false;
        }
        z6i.a("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z4);
        this.a = z;
        if (z) {
            z6i.i(str, "serverClientId must be provided if Google ID tokens are requested");
        }
        this.b = str;
        this.c = str2;
        this.d = z2;
        ArrayList arrayList2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList2 = new ArrayList(arrayList);
            Collections.sort(arrayList2);
        }
        this.f = arrayList2;
        this.e = str3;
        this.h = z3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xi0) {
            xi0 xi0Var = (xi0) obj;
            if (this.a == xi0Var.a && t5i.a(this.b, xi0Var.b) && t5i.a(this.c, xi0Var.c) && this.d == xi0Var.d && t5i.a(this.e, xi0Var.e) && t5i.a(this.f, xi0Var.f) && this.h == xi0Var.h) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.a), this.b, this.c, Boolean.valueOf(this.d), this.e, this.f, Boolean.valueOf(this.h)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        o8i.l(parcel, 2, this.b);
        o8i.l(parcel, 3, this.c);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        o8i.l(parcel, 5, this.e);
        o8i.n(parcel, 6, this.f);
        o8i.q(parcel, 7, 4);
        parcel.writeInt(this.h ? 1 : 0);
        o8i.s(parcel, r);
    }
}
