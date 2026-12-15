package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zud extends c4 {
    public static final Parcelable.Creator<zud> CREATOR = new tod((byte) 27);
    public final int a;

    public zud(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        c9f.s(parcel, r);
    }
}
