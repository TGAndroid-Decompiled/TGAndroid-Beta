package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zpe extends c4 {
    public static final Parcelable.Creator<zpe> CREATOR = new yge((byte) 17);
    public int a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        int i2 = this.a;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        int i3 = this.b;
        nlf.q(parcel, 3, 4);
        parcel.writeInt(i3);
        int i4 = this.c;
        nlf.q(parcel, 4, 4);
        parcel.writeInt(i4);
        boolean z = this.d;
        nlf.q(parcel, 5, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.e;
        nlf.q(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        float f = this.f;
        nlf.q(parcel, 7, 4);
        parcel.writeFloat(f);
        nlf.s(parcel, r);
    }
}
