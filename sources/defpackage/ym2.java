package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ym2 extends c4 {
    public static final Parcelable.Creator<ym2> CREATOR = new a61((byte) 6);
    public final boolean a;

    public ym2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        g6h.s(parcel, r);
    }
}
