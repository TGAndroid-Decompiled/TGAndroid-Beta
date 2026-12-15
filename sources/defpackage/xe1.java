package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class xe1 extends c4 {
    public final String a;
    public final String b;
    public final ard c;
    public final ax7 d;
    public final boolean e;
    public final boolean f;
    public static final el6 h = new el6("CastMediaOptions", null);
    public static final Parcelable.Creator<xe1> CREATOR = new vgd((byte) 28);

    public xe1(String str, String str2, IBinder iBinder, ax7 ax7Var, boolean z, boolean z2) {
        ard yedVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            yedVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof ard) {
                yedVar = (ard) queryLocalInterface;
            } else {
                yedVar = new yed(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = yedVar;
        this.d = ax7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        ard ardVar = this.c;
        if (ardVar != null) {
            try {
                Parcel T = ardVar.T(ardVar.R(), 2);
                mr5 T2 = kz7.T(T.readStrongBinder());
                T.recycle();
                if (kz7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", ard.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        ard ardVar = this.c;
        if (ardVar == null) {
            iBinder = null;
        } else {
            iBinder = ardVar.b;
        }
        q9f.f(parcel, 4, iBinder);
        q9f.k(parcel, 5, this.d, i);
        q9f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        q9f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        q9f.s(parcel, r);
    }
}
