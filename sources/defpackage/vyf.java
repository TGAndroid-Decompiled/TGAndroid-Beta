package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vyf extends c4 {
    public static final Parcelable.Creator<vyf> CREATOR = new psf((byte) 11);
    public final float a;
    public final int b;

    public vyf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        umf.s(parcel, r);
    }
}
