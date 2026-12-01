package defpackage;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
public final class vw9 extends c4 {
    public static final Parcelable.Creator<vw9> CREATOR = new wre((byte) 8);
    public String a;
    public DataHolder b;
    public ParcelFileDescriptor c;
    public long d;
    public byte[] e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.k(parcel, 3, this.b, i);
        u3f.k(parcel, 4, this.c, i);
        long j = this.d;
        u3f.q(parcel, 5, 8);
        parcel.writeLong(j);
        u3f.c(parcel, 6, this.e);
        u3f.s(parcel, r);
        this.c = null;
    }
}
