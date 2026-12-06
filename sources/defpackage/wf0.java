package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wf0 extends c4 {
    public static final Parcelable.Creator<wf0> CREATOR = new tue((byte) 9);
    public double a;
    public double b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        double d = this.a;
        u6f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        u6f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        u6f.s(parcel, r);
    }
}
