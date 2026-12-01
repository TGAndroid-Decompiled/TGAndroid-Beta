package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class xd1 extends c4 {
    public final String a;
    public final String b;
    public final kld c;
    public final qs7 d;
    public final boolean e;
    public final boolean f;
    public static final oh6 h = new oh6("CastMediaOptions", null);
    public static final Parcelable.Creator<xd1> CREATOR = new hbd((byte) 28);

    public xd1(String str, String str2, IBinder iBinder, qs7 qs7Var, boolean z, boolean z2) {
        kld k9dVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            k9dVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof kld) {
                k9dVar = (kld) queryLocalInterface;
            } else {
                k9dVar = new k9d(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = k9dVar;
        this.d = qs7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        kld kldVar = this.c;
        if (kldVar != null) {
            try {
                Parcel T = kldVar.T(kldVar.R(), 2);
                ao5 T2 = fv7.T(T.readStrongBinder());
                T.recycle();
                if (fv7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", kld.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.l(parcel, 3, this.b);
        kld kldVar = this.c;
        if (kldVar == null) {
            iBinder = null;
        } else {
            iBinder = kldVar.b;
        }
        u3f.f(parcel, 4, iBinder);
        u3f.k(parcel, 5, this.d, i);
        u3f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u3f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        u3f.s(parcel, r);
    }
}
