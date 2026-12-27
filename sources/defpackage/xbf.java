package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xbf extends c4 {
    public static final Parcelable.Creator<xbf> CREATOR = new oa7((byte) 21);
    public final String a;

    public xbf(String str) {
        str.getClass();
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.s(parcel, r);
    }
}
