package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class wod extends hid {
    public final byte b = 3;
    public final Object c;

    public wod(i32 i32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = i32Var;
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
                i32 i32Var = (i32) obj;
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
                    ozd.b(parcel);
                    i32Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                o08 o08Var = new o08(i32Var);
                parcel2.writeNoException();
                ozd.d(parcel2, o08Var);
                return true;
            case 1:
                zja zjaVar = (zja) obj;
                switch (i) {
                    case 1:
                        o08 o08Var2 = new o08(zjaVar);
                        parcel2.writeNoException();
                        ozd.d(parcel2, o08Var2);
                        return true;
                    case 2:
                        ozd.b(parcel);
                        ((we1) zjaVar).i((Bundle) ozd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        ozd.b(parcel);
                        ((we1) zjaVar).i((Bundle) ozd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = ozd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        ozd.b(parcel);
                        we1 we1Var = (we1) zjaVar;
                        krd krdVar = we1Var.e;
                        if (krdVar != null) {
                            try {
                                zqd zqdVar = (zqd) krdVar;
                                Parcel R = zqdVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                zqdVar.V(R, 6);
                            } catch (RemoteException e) {
                                we1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", krd.class.getSimpleName());
                            }
                            we1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        we1 we1Var2 = (we1) zjaVar;
                        saf.e("Must be called from the main thread.");
                        sk9 sk9Var = we1Var2.j;
                        if (sk9Var == null) {
                            g = 0;
                        } else {
                            g = sk9Var.g() - we1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        ozd.b(parcel);
                        ((we1) zjaVar).k = CastDevice.b((Bundle) ozd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        ozd.b(parcel);
                        ((we1) zjaVar).k = CastDevice.b((Bundle) ozd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        ozd.b(parcel);
                        we1 we1Var3 = (we1) zjaVar;
                        CastDevice b2 = CastDevice.b((Bundle) ozd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(we1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = we1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                we1Var3.k = b2;
                                ql6 ql6Var = we1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                ql6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = we1Var3.k) != null) {
                                    mzf mzfVar = we1Var3.h;
                                    if (mzfVar != null) {
                                        ql6 ql6Var2 = mzf.v;
                                        Log.i(ql6Var2.a, ql6Var2.d("update Cast device to %s", castDevice));
                                        mzfVar.o = castDevice;
                                        mzfVar.b();
                                    }
                                    Iterator it = new HashSet(we1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((w0g) it.next()).getClass();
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
                jqd jqdVar = (jqd) obj;
                ve1 ve1Var = jqdVar.d;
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
                        String str3 = jqdVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = ve1Var.e;
                    parcel2.writeNoException();
                    int i4 = ozd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                ozd.b(parcel);
                xr5 f = new we1(jqdVar.a, jqdVar.b, readString, jqdVar.d, jqdVar.e, new mzf(jqdVar.a, ve1Var, jqdVar.e)).f();
                parcel2.writeNoException();
                ozd.d(parcel2, f);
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
                ozd.b(parcel);
                cie.a((cie) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                we1 we1Var4 = (we1) obj;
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
                            ozd.b(parcel);
                            we1.g(we1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        ozd.b(parcel);
                        fyd fydVar = we1Var4.i;
                        if (fydVar != null && fydVar.G == 2) {
                            kwb b3 = lwb.b();
                            b3.a = new zob(fydVar, readString2, false, (byte) 16);
                            b3.d = (char) 8409;
                            fydVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    j96 j96Var = (j96) ozd.a(parcel, j96.CREATOR);
                    ozd.b(parcel);
                    fyd fydVar2 = we1Var4.i;
                    if (fydVar2 != null && fydVar2.G == 2) {
                        kwb b4 = lwb.b();
                        b4.a = new on9(fydVar2, readString3, j96Var, (byte) 25);
                        b4.d = (char) 8406;
                        fydVar2.e(1, b4.a()).addOnCompleteListener(new oq9(this, (byte) 28));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                ozd.b(parcel);
                fyd fydVar3 = we1Var4.i;
                if (fydVar3 != null && fydVar3.G == 2) {
                    kwb b5 = lwb.b();
                    b5.a = new lvd(fydVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    fydVar3.e(1, b5.a()).addOnCompleteListener(new rdd(this, (byte) 15));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public wod(we1 we1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = we1Var;
    }

    public wod(zja zjaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = zjaVar;
    }

    public wod(jqd jqdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = jqdVar;
    }

    public wod(cie cieVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = cieVar;
    }
}
