package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class yw9 extends c4 {
    public static final Parcelable.Creator<yw9> CREATOR = new zre((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.k(parcel, 3, this.b, i);
        x3f.k(parcel, 4, this.c, i);
        long j = this.d;
        x3f.q(parcel, 5, 8);
        parcel.writeLong(j);
        x3f.c(parcel, 6, this.e);
        x3f.s(parcel, r);
        this.c = null;
    }
}
