package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class xgf extends dbf {
    public final byte b = 1;
    public final Object c;

    public xgf(t55 t55Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = t55Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        nhf nhfVar = null;
        whg whgVar = null;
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
                    if (queryLocalInterface instanceof nhf) {
                        nhfVar = (nhf) queryLocalInterface;
                    } else {
                        nhfVar = new ebf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                qsf.a(parcel);
                vy6 vy6Var = new vy6(nhfVar);
                HashMap hashMap = ((mc5) ((t55) obj).b).b;
                if (((lc5) hashMap.get(vy6Var)) == null) {
                    hashMap.put(vy6Var, new lc5(vy6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                kc5 kc5Var = (kc5) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((sl2) kc5Var.b).Q();
                } else {
                    ((sl2) kc5Var.b).Q();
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
                    if (queryLocalInterface2 instanceof whg) {
                        whgVar = (whg) queryLocalInterface2;
                    } else {
                        whgVar = new ebf(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                qsf.a(parcel);
                oc5 oc5Var = (oc5) obj;
                us4 us4Var = new us4(whgVar);
                jq2 jq2Var = oc5Var.a;
                ?? r6 = oc5Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = us4Var;
                r6.accept(obj2);
                jq2Var.j((pga) jq2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                cx5 T = v68.T(parcel.readStrongBinder());
                qsf.a(parcel);
                ((u72) ((t55) obj).b).accept((Location) v68.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((o72) ((t55) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                qsf.a(parcel);
                dw5 dw5Var = (dw5) ((t55) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                dw5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((gp6) ((t55) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((o72) ((t55) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public xgf(t55 t55Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = t55Var;
    }

    public xgf(t55 t55Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = t55Var;
    }

    public xgf(t55 t55Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = t55Var;
    }

    public xgf(t55 t55Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = t55Var;
    }

    public xgf(t55 t55Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = t55Var;
    }

    public xgf(kc5 kc5Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = kc5Var;
    }

    public xgf(oc5 oc5Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = oc5Var;
    }
}
