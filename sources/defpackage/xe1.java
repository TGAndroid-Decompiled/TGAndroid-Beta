package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class xe1 extends c4 {
    public final String a;
    public final String b;
    public final yqd c;
    public final yw7 d;
    public final boolean e;
    public final boolean f;
    public static final cl6 h = new cl6("CastMediaOptions", null);
    public static final Parcelable.Creator<xe1> CREATOR = new tgd((byte) 28);

    public xe1(String str, String str2, IBinder iBinder, yw7 yw7Var, boolean z, boolean z2) {
        yqd wedVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            wedVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof yqd) {
                wedVar = (yqd) queryLocalInterface;
            } else {
                wedVar = new wed(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = wedVar;
        this.d = yw7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        yqd yqdVar = this.c;
        if (yqdVar != null) {
            try {
                Parcel T = yqdVar.T(yqdVar.R(), 2);
                kr5 T2 = iz7.T(T.readStrongBinder());
                T.recycle();
                if (iz7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", yqd.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.l(parcel, 3, this.b);
        yqd yqdVar = this.c;
        if (yqdVar == null) {
            iBinder = null;
        } else {
            iBinder = yqdVar.b;
        }
        o9f.f(parcel, 4, iBinder);
        o9f.k(parcel, 5, this.d, i);
        o9f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        o9f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        o9f.s(parcel, r);
    }
}
