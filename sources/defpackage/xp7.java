package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class xp7 extends c4 {
    public static final Parcelable.Creator<xp7> CREATOR = new cpf((byte) 9);
    public final String a;
    public final int b;
    public final String c;

    public xp7(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u2f.l(parcel, 4, this.c);
        u2f.s(parcel, r);
    }
}
