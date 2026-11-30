package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class zdd extends j8d {
    public final byte b = 2;
    public final Object c;

    public zdd(n25 n25Var) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = n25Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        qed qedVar = null;
        hfe hfeVar = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                    if (queryLocalInterface instanceof qed) {
                        qedVar = (qed) queryLocalInterface;
                    } else {
                        qedVar = new k8d(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                ypd.a(parcel);
                ln6 ln6Var = new ln6(qedVar);
                HashMap hashMap = ((p25) ((n25) obj).b).b;
                if (((o25) hashMap.get(ln6Var)) == null) {
                    hashMap.put(ln6Var, new o25(ln6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                if (i != 1) {
                    return false;
                }
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                    if (queryLocalInterface2 instanceof hfe) {
                        hfeVar = (hfe) queryLocalInterface2;
                    } else {
                        hfeVar = new k8d(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                ypd.a(parcel);
                r25 r25Var = (r25) obj;
                wn4 wn4Var = new wn4(hfeVar);
                km2 km2Var = r25Var.a;
                ?? r5 = r25Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = wn4Var;
                r5.accept(obj2);
                km2Var.k((st) km2Var.b);
                parcel2.writeNoException();
                return true;
            case 2:
                if (i != 1) {
                    return false;
                }
                dn5 T = eu7.T(parcel.readStrongBinder());
                ypd.a(parcel);
                ((s42) ((n25) obj).b).accept((Location) eu7.U(T));
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                ((n42) ((n25) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                ypd.a(parcel);
                em5 em5Var = (em5) ((n25) obj).b;
                int i2 = 2;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                em5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                ((me6) ((n25) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((n42) ((n25) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public zdd(n25 n25Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = n25Var;
    }

    public zdd(n25 n25Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = n25Var;
    }

    public zdd(n25 n25Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = n25Var;
    }

    public zdd(n25 n25Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = n25Var;
    }

    public zdd(n25 n25Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = n25Var;
    }

    public zdd(r25 r25Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = r25Var;
    }
}
