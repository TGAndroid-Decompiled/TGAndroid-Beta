package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wzd extends c4 {
    public static final Parcelable.Creator<wzd> CREATOR = new exd((byte) 10);
    public final int a;
    public final boolean b;

    public wzd(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        a1f.s(parcel, r);
    }
}
