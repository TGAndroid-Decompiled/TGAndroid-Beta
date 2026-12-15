package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wf0 extends c4 {
    public static final Parcelable.Creator<wf0> CREATOR = new dkd((byte) 0);
    public int a;
    public String[] b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        int i2 = this.a;
        c9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        c9f.m(parcel, 3, this.b);
        c9f.s(parcel, r);
    }
}
