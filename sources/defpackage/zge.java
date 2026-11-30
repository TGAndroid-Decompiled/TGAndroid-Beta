package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zge extends c4 {
    public static final Parcelable.Creator<zge> CREATOR = new d6e((byte) 14);
    public final int a;
    public final cmd b;

    public zge(int i, cmd cmdVar) {
        this.a = i;
        this.b = cmdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        a1f.k(parcel, 3, this.b, i);
        a1f.s(parcel, r);
    }
}
