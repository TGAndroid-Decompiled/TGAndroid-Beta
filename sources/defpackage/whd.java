package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class whd extends gcd {
    public final byte b = 0;
    public final Object c;

    public whd(kt4 kt4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = kt4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        nid nidVar = null;
        dje djeVar = null;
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
                    if (queryLocalInterface instanceof nid) {
                        nidVar = (nid) queryLocalInterface;
                    } else {
                        nidVar = new hcd(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                wtd.a(parcel);
                tp6 tp6Var = new tp6(nidVar);
                HashMap hashMap = ((w45) ((d45) obj).b).b;
                if (((v45) hashMap.get(tp6Var)) == null) {
                    hashMap.put(tp6Var, new v45(tp6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                kt4 kt4Var = (kt4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((fj2) kt4Var.b).v();
                } else {
                    ((fj2) kt4Var.b).v();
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
                    if (queryLocalInterface2 instanceof dje) {
                        djeVar = (dje) queryLocalInterface2;
                    } else {
                        djeVar = new hcd(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                wtd.a(parcel);
                y45 y45Var = (y45) obj;
                et4 et4Var = new et4(djeVar);
                vn2 vn2Var = y45Var.a;
                ?? r6 = y45Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = et4Var;
                r6.accept(obj2);
                vn2Var.m((ku) vn2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                jp5 T = px7.T(parcel.readStrongBinder());
                wtd.a(parcel);
                ((b62) ((d45) obj).b).accept((Location) px7.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((w52) ((d45) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                wtd.a(parcel);
                ko5 ko5Var = (ko5) ((d45) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                ko5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((ug6) ((d45) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((w52) ((d45) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public whd(d45 d45Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = d45Var;
    }

    public whd(d45 d45Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = d45Var;
    }

    public whd(d45 d45Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = d45Var;
    }

    public whd(d45 d45Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = d45Var;
    }

    public whd(d45 d45Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = d45Var;
    }

    public whd(d45 d45Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = d45Var;
    }

    public whd(y45 y45Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = y45Var;
    }
}
