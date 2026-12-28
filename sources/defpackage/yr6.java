package defpackage;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
public final class yr6 extends c4 {
    public static final Parcelable.Creator<yr6> CREATOR = new sjh((byte) 0);
    public float H;
    public LatLng a;
    public String b;
    public String c;
    public pp6 d;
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
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 2, this.a, i);
        wwh.l(parcel, 3, this.b);
        wwh.l(parcel, 4, this.c);
        pp6 pp6Var = this.d;
        if (pp6Var == null) {
            asBinder = null;
        } else {
            asBinder = ((nr5) pp6Var.b).asBinder();
        }
        wwh.f(parcel, 5, asBinder);
        float f = this.e;
        wwh.q(parcel, 6, 4);
        parcel.writeFloat(f);
        float f2 = this.f;
        wwh.q(parcel, 7, 4);
        parcel.writeFloat(f2);
        boolean z = this.h;
        wwh.q(parcel, 8, 4);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = this.n;
        wwh.q(parcel, 9, 4);
        parcel.writeInt(z2 ? 1 : 0);
        boolean z3 = this.r;
        wwh.q(parcel, 10, 4);
        parcel.writeInt(z3 ? 1 : 0);
        float f3 = this.s;
        wwh.q(parcel, 11, 4);
        parcel.writeFloat(f3);
        float f4 = this.w;
        wwh.q(parcel, 12, 4);
        parcel.writeFloat(f4);
        float f5 = this.x;
        wwh.q(parcel, 13, 4);
        parcel.writeFloat(f5);
        float f6 = this.y;
        wwh.q(parcel, 14, 4);
        parcel.writeFloat(f6);
        float f7 = this.H;
        wwh.q(parcel, 15, 4);
        parcel.writeFloat(f7);
        wwh.s(parcel, r);
    }
}
