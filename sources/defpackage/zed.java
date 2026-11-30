package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class zed extends j8d {
    public final byte b = 3;
    public final Object c;

    public zed(h22 h22Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = h22Var;
    }

    @Override
    public final boolean d(int i, Parcel parcel, Parcel parcel2) {
        int i2;
        long g;
        Object[] objArr;
        String str;
        CastDevice castDevice;
        CastDevice castDevice2;
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                h22 h22Var = (h22) obj;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            return false;
                        }
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    }
                    int readInt = parcel.readInt();
                    ppd.b(parcel);
                    h22Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                eu7 eu7Var = new eu7(h22Var);
                parcel2.writeNoException();
                ppd.d(parcel2, eu7Var);
                return true;
            case 1:
                oca ocaVar = (oca) obj;
                switch (i) {
                    case 1:
                        eu7 eu7Var2 = new eu7(ocaVar);
                        parcel2.writeNoException();
                        ppd.d(parcel2, eu7Var2);
                        return true;
                    case 2:
                        ppd.b(parcel);
                        ((od1) ocaVar).i((Bundle) ppd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        ppd.b(parcel);
                        ((od1) ocaVar).i((Bundle) ppd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = ppd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        ppd.b(parcel);
                        od1 od1Var = (od1) ocaVar;
                        nhd nhdVar = od1Var.e;
                        if (nhdVar != null) {
                            try {
                                chd chdVar = (chd) nhdVar;
                                Parcel R = chdVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                chdVar.V(R, 6);
                            } catch (RemoteException e) {
                                od1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", nhd.class.getSimpleName());
                            }
                            od1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        od1 od1Var2 = (od1) ocaVar;
                        r0f.e("Must be called from the main thread.");
                        kd9 kd9Var = od1Var2.j;
                        if (kd9Var == null) {
                            g = 0;
                        } else {
                            g = kd9Var.g() - od1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        ppd.b(parcel);
                        ((od1) ocaVar).k = CastDevice.b((Bundle) ppd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        ppd.b(parcel);
                        ((od1) ocaVar).k = CastDevice.b((Bundle) ppd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        ppd.b(parcel);
                        od1 od1Var3 = (od1) ocaVar;
                        CastDevice b2 = CastDevice.b((Bundle) ppd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(od1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = od1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                od1Var3.k = b2;
                                rg6 rg6Var = od1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                rg6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = od1Var3.k) != null) {
                                    ppf ppfVar = od1Var3.h;
                                    if (ppfVar != null) {
                                        rg6 rg6Var2 = ppf.v;
                                        Log.i(rg6Var2.a, rg6Var2.d("update Cast device to %s", castDevice));
                                        ppfVar.o = castDevice;
                                        ppfVar.b();
                                    }
                                    Iterator it = new HashSet(od1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((zqf) it.next()).getClass();
                                    }
                                }
                            }
                        }
                        parcel2.writeNoException();
                        return true;
                    default:
                        return false;
                }
            case 2:
                mgd mgdVar = (mgd) obj;
                nd1 nd1Var = mgdVar.d;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                return false;
                            }
                            parcel2.writeNoException();
                            parcel2.writeInt(12451000);
                            return true;
                        }
                        String str3 = mgdVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = nd1Var.e;
                    parcel2.writeNoException();
                    int i4 = ppd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                ppd.b(parcel);
                dn5 f = new od1(mgdVar.a, mgdVar.b, readString, mgdVar.d, mgdVar.e, new ppf(mgdVar.a, nd1Var, mgdVar.e)).f();
                parcel2.writeNoException();
                ppd.d(parcel2, f);
                return true;
            case 3:
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    parcel2.writeNoException();
                    parcel2.writeInt(12451000);
                    return true;
                }
                long readLong = parcel.readLong();
                long readLong2 = parcel.readLong();
                ppd.b(parcel);
                f8e.a((f8e) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                od1 od1Var4 = (od1) obj;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 5) {
                                    return false;
                                }
                                parcel2.writeNoException();
                                parcel2.writeInt(12451000);
                                return true;
                            }
                            int readInt2 = parcel.readInt();
                            ppd.b(parcel);
                            od1.g(od1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        ppd.b(parcel);
                        god godVar = od1Var4.i;
                        if (godVar != null && godVar.G == 2) {
                            tnb b3 = unb.b();
                            b3.a = new ylc(godVar, readString2, false, (byte) 12);
                            b3.d = (char) 8409;
                            godVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    k46 k46Var = (k46) ppd.a(parcel, k46.CREATOR);
                    ppd.b(parcel);
                    god godVar2 = od1Var4.i;
                    if (godVar2 != null && godVar2.G == 2) {
                        tnb b4 = unb.b();
                        b4.a = new er9(godVar2, readString3, k46Var, (byte) 22);
                        b4.d = (char) 8406;
                        godVar2.e(1, b4.a()).addOnCompleteListener(new ucd(this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                ppd.b(parcel);
                god godVar3 = od1Var4.i;
                if (godVar3 != null && godVar3.G == 2) {
                    tnb b5 = unb.b();
                    b5.a = new nld(godVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    godVar3.e(1, b5.a()).addOnCompleteListener(new a8e(this, (byte) 6));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public zed(od1 od1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = od1Var;
    }

    public zed(oca ocaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = ocaVar;
    }

    public zed(mgd mgdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = mgdVar;
    }

    public zed(f8e f8eVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = f8eVar;
    }
}
