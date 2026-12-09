package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class zm7 extends c4 {
    public static final Parcelable.Creator<zm7> CREATOR = new xed((byte) 5);
    public final int a;
    public final boolean b;

    public zm7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        r7f.s(parcel, r);
    }
}
