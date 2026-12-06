package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wbe extends c4 {
    public static final Parcelable.Creator<wbe> CREATOR = new tbe((byte) 11);
    public final int a;

    public wbe(int i) {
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
