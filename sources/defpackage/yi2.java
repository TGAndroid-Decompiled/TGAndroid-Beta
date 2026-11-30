package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yi2 extends c4 {
    public static final Parcelable.Creator<yi2> CREATOR = new h31((byte) 6);
    public final boolean a;

    public yi2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        a1f.s(parcel, r);
    }
}
