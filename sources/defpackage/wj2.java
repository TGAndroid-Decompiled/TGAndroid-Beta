package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wj2 extends c4 {
    public static final Parcelable.Creator<wj2> CREATOR = new s31((byte) 8);
    public final boolean a;

    public wj2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        x3f.s(parcel, r);
    }
}
