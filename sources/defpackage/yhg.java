package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yhg extends c4 {
    public static final Parcelable.Creator<yhg> CREATOR = new sbg((byte) 27);
    public final int a;

    public yhg(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.s(parcel, r);
    }
}
