package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class w1f extends c4 {
    public static final Parcelable.Creator<w1f> CREATOR = new xwe((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public w1f(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        ei6.j("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 2, 4);
        parcel.writeInt(1);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        c9f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        c9f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        c9f.s(parcel, r);
    }
}
