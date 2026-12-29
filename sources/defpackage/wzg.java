package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wzg extends c4 {
    public static final Parcelable.Creator<wzg> CREATOR = new pvg((byte) 20);
    public final int a;
    public final String b;

    public wzg(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        n0i.l(parcel, 3, this.b);
        n0i.s(parcel, r);
    }
}
