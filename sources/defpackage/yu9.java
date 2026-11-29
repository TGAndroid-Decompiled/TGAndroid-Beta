package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class yu9 extends c4 {
    public static final Parcelable.Creator<yu9> CREATOR = new rpe((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 2, this.a);
        m1f.k(parcel, 3, this.b, i);
        m1f.k(parcel, 4, this.c, i);
        long j = this.d;
        m1f.q(parcel, 5, 8);
        parcel.writeLong(j);
        m1f.c(parcel, 6, this.e);
        m1f.s(parcel, r);
        this.c = null;
    }
}
