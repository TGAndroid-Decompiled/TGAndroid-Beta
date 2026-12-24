package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xbe extends c4 {
    public static final Parcelable.Creator<xbe> CREATOR = new u8e((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public xbe(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        ucf.s(parcel, r);
    }
}
