package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yxe extends c4 {
    public static final Parcelable.Creator<yxe> CREATOR = new zse((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public yxe(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        of6.i("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(1);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        w4f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        w4f.s(parcel, r);
    }
}
