package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class yse extends c4 {
    public static final Parcelable.Creator<yse> CREATOR = new uhe((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public yse(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        ucf.s(parcel, r);
    }
}
