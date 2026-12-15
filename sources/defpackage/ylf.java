package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ylf extends c4 {
    public static final Parcelable.Creator<ylf> CREATOR = new sff((byte) 11);
    public final float a;
    public final int b;

    public ylf(float f, int i) {
        this.a = f;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeFloat(this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m9f.s(parcel, r);
    }
}
