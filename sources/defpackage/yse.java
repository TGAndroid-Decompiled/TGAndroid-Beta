package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yse extends c4 {
    public static final Parcelable.Creator<yse> CREATOR = new lee((byte) 27);
    public final int a;
    public final int b;

    public yse(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        q9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        q9f.s(parcel, r);
    }
}
