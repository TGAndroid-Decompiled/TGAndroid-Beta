package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class zfd extends j9d {
    public final byte b = 4;
    public final Object c;

    public zfd(x22 x22Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = x22Var;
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
                x22 x22Var = (x22) obj;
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
                    pqd.b(parcel);
                    x22Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                fv7 fv7Var = new fv7(x22Var);
                parcel2.writeNoException();
                pqd.d(parcel2, fv7Var);
                return true;
            case 1:
                pda pdaVar = (pda) obj;
                switch (i) {
                    case 1:
                        fv7 fv7Var2 = new fv7(pdaVar);
                        parcel2.writeNoException();
                        pqd.d(parcel2, fv7Var2);
                        return true;
                    case 2:
                        pqd.b(parcel);
                        ((ae1) pdaVar).i((Bundle) pqd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        pqd.b(parcel);
                        ((ae1) pdaVar).i((Bundle) pqd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = pqd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        pqd.b(parcel);
                        ae1 ae1Var = (ae1) pdaVar;
                        nid nidVar = ae1Var.e;
                        if (nidVar != null) {
                            try {
                                cid cidVar = (cid) nidVar;
                                Parcel R = cidVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                cidVar.V(R, 6);
                            } catch (RemoteException e) {
                                ae1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", nid.class.getSimpleName());
                            }
                            ae1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        ae1 ae1Var2 = (ae1) pdaVar;
                        t1f.e("Must be called from the main thread.");
                        le9 le9Var = ae1Var2.j;
                        if (le9Var == null) {
                            g = 0;
                        } else {
                            g = le9Var.g() - ae1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        pqd.b(parcel);
                        ((ae1) pdaVar).k = CastDevice.b((Bundle) pqd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        pqd.b(parcel);
                        ((ae1) pdaVar).k = CastDevice.b((Bundle) pqd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        pqd.b(parcel);
                        ae1 ae1Var3 = (ae1) pdaVar;
                        CastDevice b2 = CastDevice.b((Bundle) pqd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(ae1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = ae1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                ae1Var3.k = b2;
                                oh6 oh6Var = ae1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                oh6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = ae1Var3.k) != null) {
                                    oqf oqfVar = ae1Var3.h;
                                    if (oqfVar != null) {
                                        oh6 oh6Var2 = oqf.v;
                                        Log.i(oh6Var2.a, oh6Var2.d("update Cast device to %s", castDevice));
                                        oqfVar.o = castDevice;
                                        oqfVar.b();
                                    }
                                    Iterator it = new HashSet(ae1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((yrf) it.next()).getClass();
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
                mhd mhdVar = (mhd) obj;
                zd1 zd1Var = mhdVar.d;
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
                        String str3 = mhdVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = zd1Var.e;
                    parcel2.writeNoException();
                    int i4 = pqd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                pqd.b(parcel);
                ao5 f = new ae1(mhdVar.a, mhdVar.b, readString, mhdVar.d, mhdVar.e, new oqf(mhdVar.a, zd1Var, mhdVar.e)).f();
                parcel2.writeNoException();
                pqd.d(parcel2, f);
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
                pqd.b(parcel);
                e9e.a((e9e) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                ae1 ae1Var4 = (ae1) obj;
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
                            pqd.b(parcel);
                            ae1.g(ae1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        pqd.b(parcel);
                        hpd hpdVar = ae1Var4.i;
                        if (hpdVar != null && hpdVar.G == 2) {
                            wob b3 = xob.b();
                            b3.a = new mob(hpdVar, readString2, false, (byte) 14);
                            b3.d = (char) 8409;
                            hpdVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    h56 h56Var = (h56) pqd.a(parcel, h56.CREATOR);
                    pqd.b(parcel);
                    hpd hpdVar2 = ae1Var4.i;
                    if (hpdVar2 != null && hpdVar2.G == 2) {
                        wob b4 = xob.b();
                        b4.a = new ds9(hpdVar2, readString3, h56Var, (byte) 22);
                        b4.d = (char) 8406;
                        hpdVar2.e(1, b4.a()).addOnCompleteListener(new r3e(this));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                pqd.b(parcel);
                hpd hpdVar3 = ae1Var4.i;
                if (hpdVar3 != null && hpdVar3.G == 2) {
                    wob b5 = xob.b();
                    b5.a = new nmd(hpdVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    hpdVar3.e(1, b5.a()).addOnCompleteListener(new ksd(this, (byte) 8));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public zfd(ae1 ae1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = ae1Var;
    }

    public zfd(pda pdaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = pdaVar;
    }

    public zfd(mhd mhdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = mhdVar;
    }

    public zfd(e9e e9eVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = e9eVar;
    }
}
