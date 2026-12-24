package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class wnd extends hid {
    public final byte b = 0;
    public final Object c;

    public wnd(pr4 pr4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = pr4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        nod nodVar = null;
        epe epeVar = null;
        int i2 = 2;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                    if (queryLocalInterface instanceof nod) {
                        nodVar = (nod) queryLocalInterface;
                    } else {
                        nodVar = new iid(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                xzd.a(parcel);
                at6 at6Var = new at6(nodVar);
                HashMap hashMap = ((d75) ((c45) obj).b).b;
                if (((c75) hashMap.get(at6Var)) == null) {
                    hashMap.put(at6Var, new c75(at6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                pr4 pr4Var = (pr4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((a57) pr4Var.b).t();
                } else {
                    ((a57) pr4Var.b).t();
                }
                parcel2.writeNoException();
                return true;
            case 2:
                if (i != 1) {
                    return false;
                }
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                    if (queryLocalInterface2 instanceof epe) {
                        epeVar = (epe) queryLocalInterface2;
                    } else {
                        epeVar = new iid(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                xzd.a(parcel);
                f75 f75Var = (f75) obj;
                xq4 xq4Var = new xq4(epeVar);
                ko2 ko2Var = f75Var.a;
                ?? r6 = f75Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = xq4Var;
                r6.accept(obj2);
                ko2Var.n((k9a) ko2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                xr5 T = o08.T(parcel.readStrongBinder());
                xzd.a(parcel);
                ((w52) ((c45) obj).b).accept((Location) o08.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((q52) ((c45) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                xzd.a(parcel);
                yq5 yq5Var = (yq5) ((c45) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                yq5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((lj6) ((c45) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((q52) ((c45) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public wnd(c45 c45Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = c45Var;
    }

    public wnd(c45 c45Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = c45Var;
    }

    public wnd(c45 c45Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = c45Var;
    }

    public wnd(c45 c45Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = c45Var;
    }

    public wnd(c45 c45Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = c45Var;
    }

    public wnd(c45 c45Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = c45Var;
    }

    public wnd(f75 f75Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = f75Var;
    }
}
