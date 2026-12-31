package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class x7h extends e4 {
    public static final Parcelable.Creator<x7h> CREATOR = new d3h((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public x7h(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.k(parcel, 3, this.b, i);
        o8i.s(parcel, r);
    }
}
