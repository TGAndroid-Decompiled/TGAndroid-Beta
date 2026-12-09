package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
public final class xj2 extends c4 {
    public static final Parcelable.Creator<xj2> CREATOR = new eud((byte) 2);
    public LatLng a;
    public double b;
    public float c;
    public int d;
    public int e;
    public float f;
    public boolean h;
    public boolean n;
    public ArrayList r;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 2, this.a, i);
        double d = this.b;
        r7f.q(parcel, 3, 8);
        parcel.writeDouble(d);
        float f = this.c;
        r7f.q(parcel, 4, 4);
        parcel.writeFloat(f);
        int i2 = this.d;
        r7f.q(parcel, 5, 4);
        parcel.writeInt(i2);
        int i3 = this.e;
        r7f.q(parcel, 6, 4);
        parcel.writeInt(i3);
        float f2 = this.f;
        r7f.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        r7f.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        r7f.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        r7f.p(parcel, 10, this.r);
        r7f.s(parcel, r);
    }
}
