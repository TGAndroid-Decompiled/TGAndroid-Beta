package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.wearable.ConnectionConfiguration;
public final class y1e extends c4 {
    public static final Parcelable.Creator<y1e> CREATOR = new exd((byte) 21);
    public final int a;
    public final ConnectionConfiguration b;

    public y1e(int i, ConnectionConfiguration connectionConfiguration) {
        this.a = i;
        this.b = connectionConfiguration;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.k(parcel, 3, this.b, i);
        a1f.s(parcel, r);
    }
}
