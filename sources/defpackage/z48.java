package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.identity.intents.model.UserAddress;
public final class z48 extends c4 {
    public static final Parcelable.Creator<z48> CREATOR = new bed((byte) 4);
    public String a;
    public dd1 b;
    public UserAddress c;
    public i68 d;
    public String e;
    public Bundle f;
    public String h;
    public Bundle n;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 1, this.a);
        u2f.k(parcel, 2, this.b, i);
        u2f.k(parcel, 3, this.c, i);
        u2f.k(parcel, 4, this.d, i);
        u2f.l(parcel, 5, this.e);
        u2f.b(parcel, 6, this.f);
        u2f.l(parcel, 7, this.h);
        u2f.b(parcel, 8, this.n);
        u2f.s(parcel, r);
    }
}
