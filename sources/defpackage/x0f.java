package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class x0f extends c4 {
    public static final Parcelable.Creator<x0f> CREATOR = new mve((byte) 19);
    public final boolean a;

    public x0f(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        r7f.s(parcel, r);
    }
}
