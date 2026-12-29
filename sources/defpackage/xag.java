package defpackage;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public final class xag extends h5g {
    public final byte b = 2;
    public final Object c;

    public xag(nk4 nk4Var) {
        super("com.google.android.gms.maps.internal.ICancelableCallback", (byte) 9);
        this.c = nk4Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        byte b = this.b;
        nbg nbgVar = null;
        ybh ybhVar = null;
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
                    if (queryLocalInterface instanceof nbg) {
                        nbgVar = (nbg) queryLocalInterface;
                    } else {
                        nbgVar = new i5g(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                    }
                }
                smg.a(parcel);
                et6 et6Var = new et6(nbgVar);
                HashMap hashMap = ((k85) ((t15) obj).b).b;
                if (((j85) hashMap.get(et6Var)) == null) {
                    hashMap.put(et6Var, new j85(et6Var));
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                return true;
            case 1:
                nk4 nk4Var = (nk4) obj;
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    ((c57) nk4Var.a).v();
                } else {
                    ((c57) nk4Var.a).v();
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
                    if (queryLocalInterface2 instanceof ybh) {
                        ybhVar = (ybh) queryLocalInterface2;
                    } else {
                        ybhVar = new i5g(readStrongBinder2, "com.google.android.gms.maps.internal.IGoogleMapDelegate", (byte) 6);
                    }
                }
                smg.a(parcel);
                m85 m85Var = (m85) obj;
                kf4 kf4Var = new kf4(ybhVar);
                vn2 vn2Var = m85Var.a;
                ?? r6 = m85Var.b;
                ?? obj2 = new Object();
                obj2.b = new HashMap();
                obj2.c = new HashMap();
                obj2.a = kf4Var;
                r6.accept(obj2);
                vn2Var.n((p8a) vn2Var.b);
                parcel2.writeNoException();
                return true;
            case 3:
                if (i != 1) {
                    return false;
                }
                pr5 T = u08.T(parcel.readStrongBinder());
                smg.a(parcel);
                ((v52) ((t15) obj).b).accept((Location) u08.U(T));
                parcel2.writeNoException();
                return true;
            case 4:
                if (i != 1) {
                    return false;
                }
                ((p52) ((t15) obj).b).run();
                parcel2.writeNoException();
                return true;
            case 5:
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                smg.a(parcel);
                qq5 qq5Var = (qq5) ((t15) obj).b;
                if (readInt != 2) {
                    i2 = 3;
                    if (readInt != 3) {
                        i2 = 1;
                    }
                }
                qq5Var.c(i2);
                parcel2.writeNoException();
                return true;
            case 6:
                if (i != 1) {
                    return false;
                }
                ((vj6) ((t15) obj).b).run();
                parcel2.writeNoException();
                return true;
            default:
                if (i != 1) {
                    return false;
                }
                ((p52) ((t15) obj).b).run();
                parcel2.writeNoException();
                return true;
        }
    }

    public xag(t15 t15Var) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener", (byte) 9);
        this.c = t15Var;
    }

    public xag(t15 t15Var, byte b) {
        super("com.google.android.gms.maps.internal.IOnMyLocationChangeListener", (byte) 9);
        this.c = t15Var;
    }

    public xag(t15 t15Var, byte b, boolean z) {
        super("com.google.android.gms.maps.internal.IOnCameraIdleListener", (byte) 9);
        this.c = t15Var;
    }

    public xag(t15 t15Var, char c) {
        super("com.google.android.gms.maps.internal.IOnMapLoadedCallback", (byte) 9);
        this.c = t15Var;
    }

    public xag(t15 t15Var, int i) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener", (byte) 9);
        this.c = t15Var;
    }

    public xag(t15 t15Var, short s) {
        super("com.google.android.gms.maps.internal.IOnCameraMoveListener", (byte) 9);
        this.c = t15Var;
    }

    public xag(m85 m85Var) {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback", (byte) 9);
        this.c = m85Var;
    }
}
