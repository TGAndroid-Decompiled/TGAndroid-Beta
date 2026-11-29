package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xj2 extends c4 {
    public static final Parcelable.Creator<xj2> CREATOR = new g41((byte) 6);
    public final boolean a;

    public xj2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m1f.s(parcel, r);
    }
}
