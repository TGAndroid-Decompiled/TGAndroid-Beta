package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
public final class w9e extends c4 {
    public static final Parcelable.Creator<w9e> CREATOR = new g3e((byte) 26);
    public final int a;
    public final ParcelFileDescriptor b;

    public w9e(int i, ParcelFileDescriptor parcelFileDescriptor) {
        this.a = i;
        this.b = parcelFileDescriptor;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        i7f.k(parcel, 3, this.b, i | 1);
        i7f.s(parcel, r);
    }
}
