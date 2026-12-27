package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class x9a extends c4 {
    public static final Parcelable.Creator<x9a> CREATOR = new ltg((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.k(parcel, 3, this.b, i);
        g6h.k(parcel, 4, this.c, i);
        long j = this.d;
        g6h.q(parcel, 5, 8);
        parcel.writeLong(j);
        g6h.c(parcel, 6, this.e);
        g6h.s(parcel, r);
        this.c = null;
    }
}
