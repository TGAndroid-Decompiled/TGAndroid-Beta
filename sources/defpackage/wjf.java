package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wjf extends c4 {
    public static final Parcelable.Creator<wjf> CREATOR = new qdf((byte) 11);
    public final float a;
    public final int b;

    public wjf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        i7f.s(parcel, r);
    }
}
