package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class woe extends c4 {
    public static final Parcelable.Creator<woe> CREATOR = new tbe((byte) 18);
    public final int a;

    public woe(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u6f.s(parcel, r);
    }
}
