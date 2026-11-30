package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class yyd extends c4 {
    public static final Parcelable.Creator<yyd> CREATOR = new exd((byte) 5);
    public final int a;
    public final ParcelFileDescriptor b;

    public yyd(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.k(parcel, 3, this.b, i);
        a1f.s(parcel, r);
    }
}
