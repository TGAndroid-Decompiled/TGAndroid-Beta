package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class z2e extends c4 {
    public static final Parcelable.Creator<z2e> CREATOR = new wzd((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public z2e(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u3f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        u3f.s(parcel, r);
    }
}
