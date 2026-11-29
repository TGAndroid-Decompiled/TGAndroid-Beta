package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class wzd extends c4 {
    public static final Parcelable.Creator<wzd> CREATOR = new rxd((byte) 8);
    public final int a;
    public final ParcelFileDescriptor b;

    public wzd(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.k(parcel, 3, this.b, i);
        m1f.s(parcel, r);
    }
}
