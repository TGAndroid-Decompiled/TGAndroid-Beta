package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
public final class zb6 extends c4 {
    public static final Parcelable.Creator<zb6> CREATOR = new xpe((byte) 3);
    public String a;
    public String b;
    public ArrayList c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.p(parcel, 4, this.c);
        nlf.s(parcel, r);
    }
}
