package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zzh extends e4 {
    public static final Parcelable.Creator<zzh> CREATOR = new avh((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public zzh(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        qf6.j("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(1);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        o8i.s(parcel, r);
    }
}
