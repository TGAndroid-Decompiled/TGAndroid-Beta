package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ype extends c4 {
    public static final Parcelable.Creator<ype> CREATOR = new xpe((byte) 8);
    public final String a;

    public ype(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.s(parcel, r);
    }
}
