package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
public final class ze1 extends c4 {
    public final String a;
    public final String b;
    public final ldg c;
    public final ex7 d;
    public final boolean e;
    public final boolean f;
    public static final el6 h = new el6("CastMediaOptions", null);
    public static final Parcelable.Creator<ze1> CREATOR = new l3g((byte) 28);

    public ze1(String str, String str2, IBinder iBinder, ex7 ex7Var, boolean z, boolean z2) {
        ldg o1gVar;
        this.a = str;
        this.b = str2;
        if (iBinder == null) {
            o1gVar = 0;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.IImagePicker");
            if (queryLocalInterface instanceof ldg) {
                o1gVar = (ldg) queryLocalInterface;
            } else {
                o1gVar = new o1g(iBinder, "com.google.android.gms.cast.framework.media.IImagePicker", (byte) 3);
            }
        }
        this.c = o1gVar;
        this.d = ex7Var;
        this.e = z;
        this.f = z2;
    }

    public final void b() {
        ldg ldgVar = this.c;
        if (ldgVar != null) {
            try {
                Parcel T = ldgVar.T(ldgVar.R(), 2);
                nr5 T2 = oz7.T(T.readStrongBinder());
                T.recycle();
                if (oz7.U(T2) != null) {
                    throw new ClassCastException();
                }
            } catch (RemoteException e) {
                h.a(e, "Unable to call %s on %s.", "getWrappedClientObject", ldg.class.getSimpleName());
            }
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        IBinder iBinder;
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        ldg ldgVar = this.c;
        if (ldgVar == null) {
            iBinder = null;
        } else {
            iBinder = ldgVar.b;
        }
        wwh.f(parcel, 4, iBinder);
        wwh.k(parcel, 5, this.d, i);
        wwh.q(parcel, 6, 4);
        parcel.writeInt(this.e ? 1 : 0);
        wwh.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        wwh.s(parcel, r);
    }
}
