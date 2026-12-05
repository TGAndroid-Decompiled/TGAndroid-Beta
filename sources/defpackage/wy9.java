package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class wy9 extends c4 {
    public static final Parcelable.Creator<wy9> CREATOR = new oue((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.k(parcel, 3, this.b, i);
        q6f.k(parcel, 4, this.c, i);
        long j = this.d;
        q6f.q(parcel, 5, 8);
        parcel.writeLong(j);
        q6f.c(parcel, 6, this.e);
        q6f.s(parcel, r);
        this.c = null;
    }
}
