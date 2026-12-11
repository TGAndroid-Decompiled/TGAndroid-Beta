package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class z55 {
    public final zq6 a;

    public z55(zq6 zq6Var) {
        this.a = zq6Var;
    }

    public final mp5 a() {
        LatLng createFromParcel;
        zq6 zq6Var = this.a;
        zq6Var.getClass();
        try {
            fvf fvfVar = (fvf) zq6Var.a;
            Parcel Q = fvfVar.Q(fvfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = iud.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new mp5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            t8d.j(e);
            return null;
        }
    }

    public final void b(mp5 mp5Var) {
        LatLng latLng = new LatLng(mp5Var.a, mp5Var.b);
        zq6 zq6Var = this.a;
        zq6Var.getClass();
        try {
            fvf fvfVar = (fvf) zq6Var.a;
            Parcel R = fvfVar.R();
            iud.b(R, latLng);
            fvfVar.V(R, 3);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }

    public final void c(float f) {
        zq6 zq6Var = this.a;
        zq6Var.getClass();
        try {
            fvf fvfVar = (fvf) zq6Var.a;
            Parcel R = fvfVar.R();
            R.writeFloat(f);
            fvfVar.V(R, 22);
        } catch (RemoteException e) {
            t8d.j(e);
        }
    }
}
