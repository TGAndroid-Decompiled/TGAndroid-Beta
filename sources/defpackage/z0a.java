package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class z0a extends c4 {
    public static final Parcelable.Creator<z0a> CREATOR = new xwe((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.k(parcel, 3, this.b, i);
        c9f.k(parcel, 4, this.c, i);
        long j = this.d;
        c9f.q(parcel, 5, 8);
        parcel.writeLong(j);
        c9f.c(parcel, 6, this.e);
        c9f.s(parcel, r);
        this.c = null;
    }
}
