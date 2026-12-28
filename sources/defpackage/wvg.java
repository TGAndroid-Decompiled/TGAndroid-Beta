package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wvg extends c4 {
    public static final Parcelable.Creator<wvg> CREATOR = new urg((byte) 12);
    public final int a;
    public final boolean b;

    public wvg(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        wwh.s(parcel, r);
    }
}
