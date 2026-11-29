package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class wcd extends c4 {
    public static final Parcelable.Creator<wcd> CREATOR = new iod((byte) 4);
    public final PointF[] a;
    public final int b;

    public wcd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.o(parcel, 2, this.a, i);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m1f.s(parcel, r);
    }
}
