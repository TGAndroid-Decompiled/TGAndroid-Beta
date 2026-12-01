package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class zed extends j9d {
    public final byte b = 2;
    public final Object c;

    public zed(th4 th4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = th4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        qfd qfdVar = null;
        hge hgeVar = null;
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
                    if (queryLocalInterface instanceof qfd) {
                        qfdVar = (qfd) queryLocalInterface;
                    } else {
                        qfdVar = new k9d(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                yqd.a(parcel);
                io6 io6Var = new io6(qfdVar);
                HashMap hashMap = ((m35) ((t25) obj).b).b;
                if (((l35) hashMap.get(io6Var)) == null) {
                    hashMap.put(io6Var, new l35(io6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                th4 th4Var = (th4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((ni2) th4Var.b).s();
                } else {
                    ((ni2) th4Var.b).s();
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
                    if (queryLocalInterface2 instanceof hge) {
                        hgeVar = (hge) queryLocalInterface2;
                    } else {
                        hgeVar = new k9d(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                yqd.a(parcel);
                o35 o35Var = (o35) obj;
                zo4 zo4Var = new zo4(hgeVar);
                dn2 dn2Var = o35Var.a;
                ?? r6 = o35Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = zo4Var;
                r6.accept(obj2);
                dn2Var.j((rt) dn2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                ao5 T = fv7.T(parcel.readStrongBinder());
                yqd.a(parcel);
                ((j52) ((t25) obj).b).accept((Location) fv7.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((e52) ((t25) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                yqd.a(parcel);
                bn5 bn5Var = (bn5) ((t25) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                bn5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((jf6) ((t25) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((e52) ((t25) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public zed(t25 t25Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = t25Var;
    }

    public zed(t25 t25Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = t25Var;
    }

    public zed(t25 t25Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = t25Var;
    }

    public zed(t25 t25Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = t25Var;
    }

    public zed(t25 t25Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = t25Var;
    }

    public zed(t25 t25Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = t25Var;
    }

    public zed(o35 o35Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = o35Var;
    }
}
