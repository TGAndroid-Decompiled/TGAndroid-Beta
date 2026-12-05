package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zze extends c4 {
    public static final Parcelable.Creator<zze> CREATOR = new oue((byte) 19);
    public final boolean a;

    public zze(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        q6f.s(parcel, r);
    }
}
