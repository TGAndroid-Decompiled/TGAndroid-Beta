package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class z65 extends c4 {
    public static final Parcelable.Creator<z65> CREATOR = new q37((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public z65(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        m9f.b(parcel, 3, this.c);
        m9f.s(parcel, r);
    }
}
