package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wq7 extends c4 {
    public static final Parcelable.Creator<wq7> CREATOR = new bqf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public wq7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u3f.l(parcel, 4, this.c);
        u3f.s(parcel, r);
    }
}
