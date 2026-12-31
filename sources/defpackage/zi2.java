package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zi2 extends e4 {
    public static final Parcelable.Creator<zi2> CREATOR = new m41((byte) 6);
    public final boolean a;

    public zi2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        o8i.s(parcel, r);
    }
}
