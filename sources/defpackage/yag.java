package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yag extends c4 {
    public static final Parcelable.Creator<yag> CREATOR = new mfg((byte) 13);
    public final String a;

    public yag(String str) {
        this.a = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.s(parcel, r);
    }
}
