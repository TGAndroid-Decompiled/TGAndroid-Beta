package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xwg extends c4 {
    public static final Parcelable.Creator<xwg> CREATOR = new pvg((byte) 3);
    public final int a;
    public final seg b;

    public xwg(int i, seg segVar) {
        this.a = i;
        this.b = segVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.k(parcel, 3, this.b, i);
        n0i.s(parcel, r);
    }
}
