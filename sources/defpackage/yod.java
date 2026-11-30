package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yod extends c4 {
    public static final Parcelable.Creator<yod> CREATOR = new rid((byte) 27);
    public final int a;

    public yod(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u2f.s(parcel, r);
    }
}
