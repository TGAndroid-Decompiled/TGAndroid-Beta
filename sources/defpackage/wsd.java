package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wsd extends c4 {
    public static final Parcelable.Creator<wsd> CREATOR = new pmd((byte) 27);
    public final int a;

    public wsd(int i) {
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
