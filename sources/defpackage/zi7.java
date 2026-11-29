package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zi7 extends c4 {
    public static final Parcelable.Creator<zi7> CREATOR = new jz6((byte) 29);
    public final boolean a;
    public final int b;

    public zi7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m1f.s(parcel, r);
    }
}
