package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zwe extends c4 {
    public static final Parcelable.Creator<zwe> CREATOR = new zre((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public zwe(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        ue6.j("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(1);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        x3f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        x3f.s(parcel, r);
    }
}
