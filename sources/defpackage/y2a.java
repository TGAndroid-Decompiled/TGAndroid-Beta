package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class y2a extends c4 {
    public static final Parcelable.Creator<y2a> CREATOR = new t0f((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.k(parcel, 3, this.b, i);
        ucf.k(parcel, 4, this.c, i);
        long j = this.d;
        ucf.q(parcel, 5, 8);
        parcel.writeLong(j);
        ucf.c(parcel, 6, this.e);
        ucf.s(parcel, r);
        this.c = null;
    }
}
