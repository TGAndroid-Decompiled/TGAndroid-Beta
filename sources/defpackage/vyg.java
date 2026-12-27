package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vyg extends c4 {
    public static final Parcelable.Creator<vyg> CREATOR = new ltg((byte) 19);
    public final boolean a;

    public vyg(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        g6h.s(parcel, r);
    }
}
