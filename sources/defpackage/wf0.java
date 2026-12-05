package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wf0 extends c4 {
    public static final Parcelable.Creator<wf0> CREATOR = new oue((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        int i2 = this.c;
        q6f.q(parcel, 4, 4);
        parcel.writeInt(i2);
        q6f.s(parcel, r);
    }
}
