package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xue extends c4 {
    public static final Parcelable.Creator<xue> CREATOR = new tue((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public xue(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return f10.k(pvb.l("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.l(parcel, 1, this.a);
        u6f.l(parcel, 2, this.b);
        u6f.l(parcel, 3, this.c);
        u6f.s(parcel, r);
    }
}
