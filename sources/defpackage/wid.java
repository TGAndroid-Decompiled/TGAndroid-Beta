package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cast.CastDevice;
import java.util.HashSet;
import java.util.Iterator;
public final class wid extends gcd {
    public final byte b = 1;
    public final Object c;

    public wid(p32 p32Var) {
        super("com.google.android.gms.cast.framework.ICastStateListener", (byte) 4);
        this.c = p32Var;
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
                p32 p32Var = (p32) obj;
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
                    ntd.b(parcel);
                    p32Var.getClass();
                    Log.d("CAST_STATE", "onCastStateChanged " + readInt);
                    parcel2.writeNoException();
                    return true;
                }
                px7 px7Var = new px7(p32Var);
                parcel2.writeNoException();
                ntd.d(parcel2, px7Var);
                return true;
            case 1:
                aga agaVar = (aga) obj;
                switch (i) {
                    case 1:
                        px7 px7Var2 = new px7(agaVar);
                        parcel2.writeNoException();
                        ntd.d(parcel2, px7Var2);
                        return true;
                    case 2:
                        ntd.b(parcel);
                        ((se1) agaVar).i((Bundle) ntd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        ntd.b(parcel);
                        ((se1) agaVar).i((Bundle) ntd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        int i3 = ntd.a;
                        if (parcel.readInt() != 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        ntd.b(parcel);
                        se1 se1Var = (se1) agaVar;
                        kld kldVar = se1Var.e;
                        if (kldVar != null) {
                            try {
                                zkd zkdVar = (zkd) kldVar;
                                Parcel R = zkdVar.R();
                                R.writeInt(i2);
                                R.writeInt(0);
                                zkdVar.V(R, 6);
                            } catch (RemoteException e) {
                                se1.m.a(e, "Unable to call %s on %s.", "disconnectFromDevice", kld.class.getSimpleName());
                            }
                            se1Var.d(0);
                        }
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        se1 se1Var2 = (se1) agaVar;
                        r4f.e("Must be called from the main thread.");
                        vg9 vg9Var = se1Var2.j;
                        if (vg9Var == null) {
                            g = 0;
                        } else {
                            g = vg9Var.g() - se1Var2.j.a();
                        }
                        parcel2.writeNoException();
                        parcel2.writeLong(g);
                        return true;
                    case 6:
                        parcel2.writeNoException();
                        parcel2.writeInt(12451000);
                        return true;
                    case 7:
                        ntd.b(parcel);
                        ((se1) agaVar).k = CastDevice.b((Bundle) ntd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        ntd.b(parcel);
                        ((se1) agaVar).k = CastDevice.b((Bundle) ntd.a(parcel, Bundle.CREATOR));
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        ntd.b(parcel);
                        se1 se1Var3 = (se1) agaVar;
                        CastDevice b2 = CastDevice.b((Bundle) ntd.a(parcel, Bundle.CREATOR));
                        if (b2 != null) {
                            String str2 = b2.d;
                            if (!b2.equals(se1Var3.k)) {
                                if (!TextUtils.isEmpty(str2) && ((castDevice2 = se1Var3.k) == null || !TextUtils.equals(castDevice2.d, str2))) {
                                    objArr = 1;
                                } else {
                                    objArr = null;
                                }
                                se1Var3.k = b2;
                                zi6 zi6Var = se1.m;
                                if (1 != objArr) {
                                    str = "unchanged";
                                } else {
                                    str = "changed";
                                }
                                zi6Var.b("update to device (%s) with name %s", b2, str);
                                if (objArr != null && (castDevice = se1Var3.k) != null) {
                                    mtf mtfVar = se1Var3.h;
                                    if (mtfVar != null) {
                                        zi6 zi6Var2 = mtf.v;
                                        Log.i(zi6Var2.a, zi6Var2.d("update Cast device to %s", castDevice));
                                        mtfVar.o = castDevice;
                                        mtfVar.b();
                                    }
                                    Iterator it = new HashSet(se1Var3.d).iterator();
                                    while (it.hasNext()) {
                                        ((xuf) it.next()).getClass();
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
                jkd jkdVar = (jkd) obj;
                re1 re1Var = jkdVar.d;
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
                        String str3 = jkdVar.b;
                        parcel2.writeNoException();
                        parcel2.writeString(str3);
                        return true;
                    }
                    boolean z = re1Var.e;
                    parcel2.writeNoException();
                    int i4 = ntd.a;
                    parcel2.writeInt(z ? 1 : 0);
                    return true;
                }
                String readString = parcel.readString();
                ntd.b(parcel);
                jp5 f = new se1(jkdVar.a, jkdVar.b, readString, jkdVar.d, jkdVar.e, new mtf(jkdVar.a, re1Var, jkdVar.e)).f();
                parcel2.writeNoException();
                ntd.d(parcel2, f);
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
                ntd.b(parcel);
                bce.a((bce) obj, new Long[]{Long.valueOf(readLong), Long.valueOf(readLong2)});
                parcel2.writeNoException();
                return true;
            default:
                se1 se1Var4 = (se1) obj;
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
                            ntd.b(parcel);
                            se1.g(se1Var4, readInt2);
                            parcel2.writeNoException();
                            return true;
                        }
                        String readString2 = parcel.readString();
                        ntd.b(parcel);
                        fsd fsdVar = se1Var4.i;
                        if (fsdVar != null && fsdVar.G == 2) {
                            nrb b3 = orb.b();
                            b3.a = new bec(fsdVar, readString2, false, (byte) 14);
                            b3.d = (char) 8409;
                            fsdVar.e(1, b3.a());
                        }
                        parcel2.writeNoException();
                        return true;
                    }
                    String readString3 = parcel.readString();
                    r66 r66Var = (r66) ntd.a(parcel, r66.CREATOR);
                    ntd.b(parcel);
                    fsd fsdVar2 = se1Var4.i;
                    if (fsdVar2 != null && fsdVar2.G == 2) {
                        nrb b4 = orb.b();
                        b4.a = new ou9(fsdVar2, readString3, r66Var, (byte) 22);
                        b4.d = (char) 8406;
                        fsdVar2.e(1, b4.a()).addOnCompleteListener(new rgd(this, (byte) 10));
                    }
                    parcel2.writeNoException();
                    return true;
                }
                String readString4 = parcel.readString();
                String readString5 = parcel.readString();
                ntd.b(parcel);
                fsd fsdVar3 = se1Var4.i;
                if (fsdVar3 != null && fsdVar3.G == 2) {
                    nrb b5 = orb.b();
                    b5.a = new lpd(fsdVar3, readString4, readString5, (byte) 0);
                    b5.d = (char) 8407;
                    fsdVar3.e(1, b5.a()).addOnCompleteListener(new hje(this, (byte) 5));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    public wid(se1 se1Var) {
        super("com.google.android.gms.cast.framework.ICastConnectionController", (byte) 4);
        this.c = se1Var;
    }

    public wid(aga agaVar) {
        super("com.google.android.gms.cast.framework.ISessionProxy", (byte) 4);
        this.c = agaVar;
    }

    public wid(jkd jkdVar) {
        super("com.google.android.gms.cast.framework.ISessionProvider", (byte) 4);
        this.c = jkdVar;
    }

    public wid(bce bceVar) {
        super("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTaskProgressPublisher", (byte) 4);
        this.c = bceVar;
    }
}
