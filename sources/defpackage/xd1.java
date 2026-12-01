package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class xd1 extends c4 {
    public final String a;
    public final String b;
    public final old c;
    public final us7 d;
    public final boolean e;
    public final boolean f;
    public static final oh6 h = new oh6("CastMediaOptions", null);
    public static final Parcelable.Creator<xd1> CREATOR = new lbd((byte) 28);

    public xd1(String str, String str2, IBinder iBinder, us7 us7Var, boolean z, boolean z2) {
        old o9dVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            o9dVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof old) {
                o9dVar = (old) queryLocalInterface;
            } else {
                o9dVar = new o9d(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = o9dVar;
        this.d = us7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        old oldVar = this.c;
        if (oldVar != null) {
            try {
                Parcel T = oldVar.T(oldVar.R(), 2);
                ao5 T2 = jv7.T(T.readStrongBinder());
                T.recycle();
                if (jv7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", old.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        old oldVar = this.c;
        if (oldVar == null) {
            iBinder = null;
        } else {
            iBinder = oldVar.b;
        }
        y3f.f(parcel, 4, iBinder);
        y3f.k(parcel, 5, this.d, i);
        y3f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        y3f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        y3f.s(parcel, r);
    }
}
