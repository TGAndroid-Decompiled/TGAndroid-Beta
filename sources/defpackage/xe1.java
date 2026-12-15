package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class xe1 extends c4 {
    public final String a;
    public final String b;
    public final wqd c;
    public final xw7 d;
    public final boolean e;
    public final boolean f;
    public static final bl6 h = new bl6("CastMediaOptions", null);
    public static final Parcelable.Creator<xe1> CREATOR = new rgd((byte) 28);

    public xe1(String str, String str2, IBinder iBinder, xw7 xw7Var, boolean z, boolean z2) {
        wqd uedVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            uedVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof wqd) {
                uedVar = (wqd) queryLocalInterface;
            } else {
                uedVar = new ued(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = uedVar;
        this.d = xw7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        wqd wqdVar = this.c;
        if (wqdVar != null) {
            try {
                Parcel T = wqdVar.T(wqdVar.R(), 2);
                jr5 T2 = hz7.T(T.readStrongBinder());
                T.recycle();
                if (hz7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", wqd.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        wqd wqdVar = this.c;
        if (wqdVar == null) {
            iBinder = null;
        } else {
            iBinder = wqdVar.b;
        }
        m9f.f(parcel, 4, iBinder);
        m9f.k(parcel, 5, this.d, i);
        m9f.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        m9f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        m9f.s(parcel, r);
    }
}
