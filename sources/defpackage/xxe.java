package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xxe extends c4 {
    public static final Parcelable.Creator<xxe> CREATOR = new yse((byte) 14);
    public final int a;
    public final float b;
    public final int c;

    public xxe(int i, int i2, float f, int i3) {
        if (i == 1) {
            this.a = i2;
            this.b = f;
            this.c = i3;
            return;
        }
        nf6.i("Unknown language.");
        throw null;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(1);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 4, 4);
        parcel.writeFloat(this.b);
        v4f.q(parcel, 5, 4);
        parcel.writeInt(this.c);
        v4f.s(parcel, r);
    }
}
