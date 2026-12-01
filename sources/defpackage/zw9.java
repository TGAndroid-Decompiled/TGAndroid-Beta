package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class zw9 extends c4 {
    public static final Parcelable.Creator<zw9> CREATOR = new ase((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.k(parcel, 3, this.b, i);
        y3f.k(parcel, 4, this.c, i);
        long j = this.d;
        y3f.q(parcel, 5, 8);
        parcel.writeLong(j);
        y3f.c(parcel, 6, this.e);
        y3f.s(parcel, r);
        this.c = null;
    }
}
