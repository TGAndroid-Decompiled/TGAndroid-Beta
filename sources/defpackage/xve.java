package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xve extends c4 {
    public static final Parcelable.Creator<xve> CREATOR = new xqe((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public xve(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        wd6.i("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(1);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        u2f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        u2f.s(parcel, r);
    }
}
