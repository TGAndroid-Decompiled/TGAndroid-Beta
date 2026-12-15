package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class w5e extends c4 {
    public static final Parcelable.Creator<w5e> CREATOR = new k5e((byte) 1);
    public final int a;
    public final int b;

    public w5e(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        o9f.s(parcel, r);
    }
}
