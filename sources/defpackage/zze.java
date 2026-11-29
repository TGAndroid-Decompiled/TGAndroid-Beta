package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zze extends c4 {
    public static final Parcelable.Creator<zze> CREATOR = new rpe((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        int i2 = this.a;
        m1f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        m1f.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        m1f.s(parcel, r);
    }
}
