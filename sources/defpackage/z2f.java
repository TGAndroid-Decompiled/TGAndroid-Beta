package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class z2f extends c4 {
    public static final Parcelable.Creator<z2f> CREATOR = new xpe((byte) 18);
    public final int a;

    public z2f(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        nlf.s(parcel, r);
    }
}
