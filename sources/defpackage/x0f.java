package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class x0f extends c4 {
    public static final Parcelable.Creator<x0f> CREATOR = new t0f((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public x0f(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return o40.l(m0c.l("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 1, this.a);
        ucf.l(parcel, 2, this.b);
        ucf.l(parcel, 3, this.c);
        ucf.s(parcel, r);
    }
}
