package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wsh extends c4 {
    public static final Parcelable.Creator<wsh> CREATOR = new mnh((byte) 19);
    public final boolean a;

    public wsh(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        n0i.s(parcel, r);
    }
}
