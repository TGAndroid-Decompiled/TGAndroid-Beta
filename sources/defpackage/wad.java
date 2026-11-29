package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wad extends c4 {
    public static final Parcelable.Creator<wad> CREATOR = new b9d((byte) 11);
    public final int a;
    public final jbd b;

    public wad(int i, jbd jbdVar) {
        this.a = i;
        this.b = jbdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.k(parcel, 2, this.b, i);
        m1f.s(parcel, r);
    }
}
