package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class xbg extends h5g {
    public final byte b = 1;
    public final Object c;

    public xbg(ay1 ay1Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = ay1Var;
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
                ay1 ay1Var = (ay1) obj;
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
                    jmg.b(parcel);
                    ay1Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                u08 u08Var = new u08(ay1Var);
                parcel2.writeNoException();
                jmg.d(parcel2, u08Var);
                return true;
            case 1:
                aja ajaVar = (aja) obj;
                switch (i) {
                    case 1:
                        u08 u08Var2 = new u08(ajaVar);
                        parcel2.writeNoException();
                        jmg.d(parcel2, u08Var2);
                        return true;
                    case 2:
                        jmg.b(parcel);
                        ((df1) ajaVar).i((Bundle) jmg.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        jmg.b(parcel);
                        ((df1) ajaVar).i((Bundle) jmg.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = jmg.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        jmg.b(parcel);
                        df1 df1Var = (df1) ajaVar;
                        ieg iegVar = df1Var.e;
                        if (iegVar != null) {
                            try {
                                xdg xdgVar = (xdg) iegVar;
                                Parcel R = xdgVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                xdgVar.V(R, 6);
                            } catch (RemoteException e) {
                                df1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", ieg.class.getSimpleName());
                            }
                            df1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        df1 df1Var2 = (df1) ajaVar;
                        ryh.e("Must be called from the main thread.");
                        sj9 sj9Var = df1Var2.j;
                        if (sj9Var == null) {
                            g = 0;
                        } else {
                            g = sj9Var.g() - df1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        jmg.b(parcel);
                        ((df1) ajaVar).k = CastDevice.b((Bundle) jmg.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        jmg.b(parcel);
                        ((df1) ajaVar).k = CastDevice.b((Bundle) jmg.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        jmg.b(parcel);
                        df1 df1Var3 = (df1) ajaVar;
                        CastDevice b2 = CastDevice.b((Bundle) jmg.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(df1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = df1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                df1Var3.k = b2;
                                zl6 zl6Var = df1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                zl6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = df1Var3.k) != null) {
                                    emi emiVar = df1Var3.h;
                                    if (emiVar != null) {
                                        zl6 zl6Var2 = emi.v;
                                        Log.i(zl6Var2.a, zl6Var2.d("update Cast device to %s", castDevice));
                                        emiVar.o = castDevice;
                                        emiVar.b();
                                    }
                                    Iterator it = new HashSet(df1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((oni) it.next()).getClass();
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
                hdg hdgVar = (hdg) obj;
                cf1 cf1Var = hdgVar.d;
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
                        String str3 = hdgVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = cf1Var.e;
                    parcel2.writeNoException();
                    int i4 = jmg.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                jmg.b(parcel);
                pr5 f = new df1(hdgVar.a, hdgVar.b, readString, hdgVar.d, hdgVar.e, new emi(hdgVar.a, cf1Var, hdgVar.e)).f();
                parcel2.writeNoException();
                jmg.d(parcel2, f);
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
                jmg.b(parcel);
                w4h.a((w4h) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                df1 df1Var4 = (df1) obj;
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
                            jmg.b(parcel);
                            df1.g(df1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        jmg.b(parcel);
                        alg algVar = df1Var4.i;
                        if (algVar != null && algVar.G == 2) {
                            the b3 = uhe.b();
                            b3.a = new uk9(algVar, readString2, false, (byte) 25);
                            b3.d = (char) 8409;
                            algVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    e96 e96Var = (e96) jmg.a(parcel, e96.CREATOR);
                    jmg.b(parcel);
                    alg algVar2 = df1Var4.i;
                    if (algVar2 != null && algVar2.G == 2) {
                        the b4 = uhe.b();
                        b4.a = new sbg(algVar2, readString3, e96Var, (byte) 3);
                        b4.d = (char) 8406;
                        algVar2.e(1, b4.a()).addOnCompleteListener(new tjg(this));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                jmg.b(parcel);
                alg algVar3 = df1Var4.i;
                if (algVar3 != null && algVar3.G == 2) {
                    the b5 = uhe.b();
                    b5.a = new hig(algVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    algVar3.e(1, b5.a()).addOnCompleteListener(new q8b(this, (byte) 25));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public xbg(df1 df1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = df1Var;
    }

    public xbg(aja ajaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = ajaVar;
    }

    public xbg(hdg hdgVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = hdgVar;
    }

    public xbg(w4h w4hVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = w4hVar;
    }
}
