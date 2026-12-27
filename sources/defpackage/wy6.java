package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class wy6 extends c4 {
    public static final Parcelable.Creator<wy6> CREATOR = new ltg((byte) 0);
    public float H;
    public LatLng a;
    public String b;
    public String c;
    public mm0 d;
    public float e;
    public float f;
    public boolean h;
    public boolean n;
    public boolean r;
    public float s;
    public float w;
    public float x;
    public float y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder asBinder;
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 2, this.a, i);
        g6h.l(parcel, 3, this.b);
        g6h.l(parcel, 4, this.c);
        mm0 mm0Var = this.d;
        if (mm0Var == null) {
            asBinder = null;
        } else {
            asBinder = mm0Var.a.asBinder();
        }
        g6h.f(parcel, 5, asBinder);
        float f = this.e;
        g6h.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        g6h.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        g6h.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        g6h.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        g6h.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        g6h.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        g6h.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        g6h.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        g6h.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.H;
        g6h.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        g6h.s(parcel, r);
    }
}
