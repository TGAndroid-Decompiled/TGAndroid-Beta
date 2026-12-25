package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class wc5 extends c4 {
    public static final Parcelable.Creator<wc5> CREATOR = new ha7((byte) 27);
    public final int a;
    public final int b;
    public final Bundle c;

    public wc5(int i, int i2, Bundle bundle) {
        this.a = i;
        this.b = i2;
        this.c = bundle;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        nlf.b(parcel, 3, this.c);
        nlf.s(parcel, r);
    }
}
