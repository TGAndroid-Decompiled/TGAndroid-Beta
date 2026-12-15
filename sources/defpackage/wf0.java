package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wf0 extends c4 {
    public static final Parcelable.Creator<wf0> CREATOR = new qkd((byte) 0);
    public int a;
    public String[] b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        int i2 = this.a;
        q9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        q9f.m(parcel, 3, this.b);
        q9f.s(parcel, r);
    }
}
