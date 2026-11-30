package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wdf extends c4 {
    public static final Parcelable.Creator<wdf> CREATOR = new q7f((byte) 11);
    public final float a;
    public final int b;

    public wdf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        a1f.s(parcel, r);
    }
}
