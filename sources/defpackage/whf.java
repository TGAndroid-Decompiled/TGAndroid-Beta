package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class whf extends dbf {
    public final byte b = 2;
    public final Object c;

    public whf(uz1 uz1Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = uz1Var;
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
                uz1 uz1Var = (uz1) obj;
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
                    hsf.b(parcel);
                    uz1Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                v68 v68Var = new v68(uz1Var);
                parcel2.writeNoException();
                hsf.d(parcel2, v68Var);
                return true;
            case 1:
                jra jraVar = (jra) obj;
                switch (i) {
                    case 1:
                        v68 v68Var2 = new v68(jraVar);
                        parcel2.writeNoException();
                        hsf.d(parcel2, v68Var2);
                        return true;
                    case 2:
                        hsf.b(parcel);
                        ((lg1) jraVar).i((Bundle) hsf.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        hsf.b(parcel);
                        ((lg1) jraVar).i((Bundle) hsf.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = hsf.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        hsf.b(parcel);
                        lg1 lg1Var = (lg1) jraVar;
                        hkf hkfVar = lg1Var.e;
                        if (hkfVar != null) {
                            try {
                                wjf wjfVar = (wjf) hkfVar;
                                Parcel R = wjfVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                wjfVar.V(R, 6);
                            } catch (RemoteException e) {
                                lg1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", hkf.class.getSimpleName());
                            }
                            lg1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        lg1 lg1Var2 = (lg1) jraVar;
                        g4h.e("Must be called from the main thread.");
                        fr9 fr9Var = lg1Var2.j;
                        if (fr9Var == null) {
                            g = 0;
                        } else {
                            g = fr9Var.g() - lg1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        hsf.b(parcel);
                        ((lg1) jraVar).k = CastDevice.b((Bundle) hsf.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        hsf.b(parcel);
                        ((lg1) jraVar).k = CastDevice.b((Bundle) hsf.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        hsf.b(parcel);
                        lg1 lg1Var3 = (lg1) jraVar;
                        CastDevice b2 = CastDevice.b((Bundle) hsf.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(lg1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = lg1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                lg1Var3.k = b2;
                                lr6 lr6Var = lg1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                lr6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = lg1Var3.k) != null) {
                                    dsh dshVar = lg1Var3.h;
                                    if (dshVar != null) {
                                        lr6 lr6Var2 = dsh.v;
                                        Log.i(lr6Var2.a, lr6Var2.d("update Cast device to %s", castDevice));
                                        dshVar.o = castDevice;
                                        dshVar.b();
                                    }
                                    Iterator it = new HashSet(lg1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((nth) it.next()).getClass();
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
                gjf gjfVar = (gjf) obj;
                kg1 kg1Var = gjfVar.d;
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
                        String str3 = gjfVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = kg1Var.e;
                    parcel2.writeNoException();
                    int i4 = hsf.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                hsf.b(parcel);
                cx5 f = new lg1(gjfVar.a, gjfVar.b, readString, gjfVar.d, gjfVar.e, new dsh(gjfVar.a, kg1Var, gjfVar.e)).f();
                parcel2.writeNoException();
                hsf.d(parcel2, f);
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
                hsf.b(parcel);
                uag.a((uag) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                lg1 lg1Var4 = (lg1) obj;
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
                            hsf.b(parcel);
                            lg1.g(lg1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        hsf.b(parcel);
                        yqf yqfVar = lg1Var4.i;
                        if (yqfVar != null && yqfVar.G == 2) {
                            knd b3 = lnd.b();
                            b3.a = new l8b(yqfVar, readString2, (byte) 19);
                            b3.d = (char) 8409;
                            yqfVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    cf6 cf6Var = (cf6) hsf.a(parcel, cf6.CREATOR);
                    hsf.b(parcel);
                    yqf yqfVar2 = lg1Var4.i;
                    if (yqfVar2 != null && yqfVar2.G == 2) {
                        knd b4 = lnd.b();
                        b4.a = new sh8(yqfVar2, readString3, cf6Var, false, (byte) 28);
                        b4.d = (char) 8406;
                        yqfVar2.e(1, b4.a()).addOnCompleteListener(new rff(this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                hsf.b(parcel);
                yqf yqfVar3 = lg1Var4.i;
                if (yqfVar3 != null && yqfVar3.G == 2) {
                    knd b5 = lnd.b();
                    b5.a = new fof(yqfVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    yqfVar3.e(1, b5.a()).addOnCompleteListener(new tee(this, (byte) 17));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public whf(lg1 lg1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = lg1Var;
    }

    public whf(jra jraVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = jraVar;
    }

    public whf(gjf gjfVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = gjfVar;
    }

    public whf(uag uagVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = uagVar;
    }
}
