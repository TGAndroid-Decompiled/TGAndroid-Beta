package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class w7f extends c4 {
    public static final Parcelable.Creator<w7f> CREATOR = new s7f((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public w7f(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return y40.k(cyb.j("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.l(parcel, 2, this.b);
        hkf.l(parcel, 3, this.c);
        hkf.s(parcel, r);
    }
}
