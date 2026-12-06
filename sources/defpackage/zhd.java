package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class zhd extends c4 {
    public static final Parcelable.Creator<zhd> CREATOR = new mtd((byte) 4);
    public final PointF[] a;
    public final int b;

    public zhd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.o(parcel, 2, this.a, i);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u6f.s(parcel, r);
    }
}
