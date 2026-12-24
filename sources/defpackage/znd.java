package defpackage;

import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
public final class znd extends c4 {
    public static final Parcelable.Creator<znd> CREATOR = new nzd((byte) 4);
    public final PointF[] a;
    public final int b;

    public znd(PointF[] pointFArr, int i) {
        this.a = pointFArr;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.o(parcel, 2, this.a, i);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        ucf.s(parcel, r);
    }
}
