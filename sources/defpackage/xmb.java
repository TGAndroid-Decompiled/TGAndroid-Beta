package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
public final class xmb extends c4 {
    public static final Parcelable.Creator<xmb> CREATOR = new p8d((byte) 0);
    public final int a;
    public List b;

    public xmb(int i, List list) {
        this.a = i;
        this.b = list;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.p(parcel, 2, this.b);
        a1f.s(parcel, r);
    }
}
