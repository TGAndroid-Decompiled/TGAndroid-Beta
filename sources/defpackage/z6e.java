package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class z6e extends c4 {
    public static final Parcelable.Creator<z6e> CREATOR = new zzd((byte) 27);
    public final int a;
    public final ije b;

    public z6e(int i, ije ijeVar) {
        this.a = i;
        this.b = ijeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        x3f.k(parcel, 3, this.b, i);
        x3f.s(parcel, r);
    }
}
