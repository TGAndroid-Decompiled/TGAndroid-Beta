package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class wid extends c4 {
    public static final Parcelable.Creator<wid> CREATOR = new vgd((byte) 12);
    public final int a;
    public final mv2 b;
    public final hjd c;

    public wid(int i, mv2 mv2Var, hjd hjdVar) {
        this.a = i;
        this.b = mv2Var;
        this.c = hjdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q9f.k(parcel, 2, this.b, i);
        q9f.k(parcel, 3, this.c, i);
        q9f.s(parcel, r);
    }
}
