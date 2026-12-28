package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wjh extends c4 {
    public static final Parcelable.Creator<wjh> CREATOR = new sjh((byte) 13);
    public final String a;
    public final String b;
    public final String c;

    public wjh(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final String toString() {
        return h50.k(emb.n("DocumentId[packageName=", this.a, ", corpusName=", this.b, ", uri="), this.c, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.l(parcel, 2, this.b);
        wwh.l(parcel, 3, this.c);
        wwh.s(parcel, r);
    }
}
