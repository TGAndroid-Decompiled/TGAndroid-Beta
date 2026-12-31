package defpackage;

import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.wallet.FullWallet;
import com.google.android.gms.wallet.MaskedWallet;
public abstract class xcg extends Binder implements IInterface {
    public final byte a;

    public xcg(String str, byte b) {
        this.a = b;
        switch (b) {
            case 2:
                attachInterface(this, str);
                return;
            case 3:
            case 5:
            case 7:
            case 10:
            case 11:
            default:
                attachInterface(this, str);
                return;
            case 4:
                attachInterface(this, str);
                return;
            case 6:
                attachInterface(this, str);
                return;
            case 8:
                attachInterface(this, str);
                return;
            case 9:
                attachInterface(this, str);
                return;
            case 12:
                attachInterface(this, str);
                return;
        }
    }

    public static void a(Parcel parcel) {
        int i = fug.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, ys5 ys5Var);

    @Override
    public final IBinder asBinder() {
        byte b = this.a;
        return this;
    }

    public abstract boolean b(int i, Parcel parcel, Parcel parcel2);

    public abstract boolean c(int i, Parcel parcel, Parcel parcel2);

    public boolean d(int i, Parcel parcel, Parcel parcel2) {
        return false;
    }

    public abstract boolean e(Parcel parcel, int i);

    public abstract void f(Status status, t64 t64Var);

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        Status createFromParcel;
        zdg createFromParcel2;
        Status createFromParcel3;
        rdg createFromParcel4;
        Status createFromParcel5;
        deg createFromParcel6;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        switch (this.a) {
            case 0:
                if (i > 16777215) {
                    z = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z = false;
                }
                if (z) {
                    return true;
                }
                reg regVar = (reg) this;
                wp wpVar = null;
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            Parcelable.Creator<Status> creator = Status.CREATOR;
                            int i3 = mdg.a;
                            if (parcel.readInt() == 0) {
                                createFromParcel5 = null;
                            } else {
                                createFromParcel5 = creator.createFromParcel(parcel);
                            }
                            Status status = createFromParcel5;
                            Parcelable.Creator<deg> creator2 = deg.CREATOR;
                            if (parcel.readInt() == 0) {
                                createFromParcel6 = null;
                            } else {
                                createFromParcel6 = creator2.createFromParcel(parcel);
                            }
                            Parcelable.Creator<wp> creator3 = wp.CREATOR;
                            if (parcel.readInt() != 0) {
                                wpVar = creator3.createFromParcel(parcel);
                            }
                            int dataAvail = parcel.dataAvail();
                            if (dataAvail <= 0) {
                                status.getClass();
                                scg.a();
                            } else {
                                throw new BadParcelableException(loa.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                            }
                        }
                    } else {
                        Parcelable.Creator<Status> creator4 = Status.CREATOR;
                        int i4 = mdg.a;
                        if (parcel.readInt() == 0) {
                            createFromParcel3 = null;
                        } else {
                            createFromParcel3 = creator4.createFromParcel(parcel);
                        }
                        Status status2 = createFromParcel3;
                        Parcelable.Creator<rdg> creator5 = rdg.CREATOR;
                        if (parcel.readInt() == 0) {
                            createFromParcel4 = null;
                        } else {
                            createFromParcel4 = creator5.createFromParcel(parcel);
                        }
                        Parcelable.Creator<wp> creator6 = wp.CREATOR;
                        if (parcel.readInt() != 0) {
                            wpVar = creator6.createFromParcel(parcel);
                        }
                        int dataAvail2 = parcel.dataAvail();
                        if (dataAvail2 <= 0) {
                            status2.getClass();
                            scg.a();
                        } else {
                            throw new BadParcelableException(loa.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                        }
                    }
                    return false;
                }
                Parcelable.Creator<Status> creator7 = Status.CREATOR;
                int i5 = mdg.a;
                if (parcel.readInt() == 0) {
                    createFromParcel = null;
                } else {
                    createFromParcel = creator7.createFromParcel(parcel);
                }
                Status status3 = createFromParcel;
                Parcelable.Creator<zdg> creator8 = zdg.CREATOR;
                if (parcel.readInt() == 0) {
                    createFromParcel2 = null;
                } else {
                    createFromParcel2 = creator8.createFromParcel(parcel);
                }
                zdg zdgVar = createFromParcel2;
                Parcelable.Creator<wp> creator9 = wp.CREATOR;
                if (parcel.readInt() != 0) {
                    wpVar = creator9.createFromParcel(parcel);
                }
                int dataAvail3 = parcel.dataAvail();
                if (dataAvail3 <= 0) {
                    status3.getClass();
                    if (status3.b() && zdgVar != null) {
                        fj0 fj0Var = wcg.l;
                        Log.i(fj0Var.b, fj0Var.b("Verification support info received.", new Object[0]));
                        fj0Var.a("result: " + zdgVar, new Object[0]);
                    } else {
                        fj0 fj0Var2 = wcg.l;
                        Log.w(fj0Var2.b, fj0Var2.b("Failed to get verification support info. Status: " + status3, new Object[0]));
                    }
                    jci.a(status3, zdgVar, regVar.b);
                    return true;
                }
                throw new BadParcelableException(loa.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
            case 1:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return b(i, parcel, parcel2);
            case 2:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return c(i, parcel, parcel2);
            case 3:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                kvg kvgVar = (kvg) this;
                if (i != 1) {
                    return false;
                }
                int readInt = parcel.readInt();
                int i6 = tmg.a;
                int dataAvail4 = parcel.dataAvail();
                if (dataAvail4 <= 0) {
                    kvgVar.b.a(Integer.valueOf(readInt));
                    return true;
                }
                throw new BadParcelableException(loa.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
            case 4:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return d(i, parcel, parcel2);
            case 5:
                if (i > 16777215) {
                    z2 = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z2 = false;
                }
                if (z2) {
                    return true;
                }
                dvh dvhVar = (dvh) this;
                switch (i) {
                    case 1:
                        dvhVar.b.a((Status) ztg.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status4 = (Status) ztg.a(parcel, Status.CREATOR);
                        scg.a();
                        break;
                    case 3:
                        Status status5 = (Status) ztg.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        scg.a();
                        break;
                    case 4:
                        Status status6 = (Status) ztg.a(parcel, Status.CREATOR);
                        scg.a();
                        break;
                    case 5:
                        Status status7 = (Status) ztg.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        scg.a();
                        break;
                    case 6:
                        Status status8 = (Status) ztg.a(parcel, Status.CREATOR);
                        y6h[] y6hVarArr = (y6h[]) parcel.createTypedArray(y6h.CREATOR);
                        scg.a();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) ztg.a(parcel, DataHolder.CREATOR);
                        scg.a();
                        break;
                    case 8:
                        Status status9 = (Status) ztg.a(parcel, Status.CREATOR);
                        iug iugVar = (iug) ztg.a(parcel, iug.CREATOR);
                        scg.a();
                        break;
                    case 9:
                        Status status10 = (Status) ztg.a(parcel, Status.CREATOR);
                        iug iugVar2 = (iug) ztg.a(parcel, iug.CREATOR);
                        scg.a();
                        break;
                }
                return false;
            case 6:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return d(i, parcel, parcel2);
            case 7:
                if (i > 16777215) {
                    z3 = super.onTransact(i, parcel, parcel2, i2);
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                    z3 = false;
                }
                if (z3) {
                    return true;
                }
                jv5 jv5Var = (jv5) this;
                TaskCompletionSource taskCompletionSource = jv5Var.c;
                byte b = jv5Var.b;
                switch (i) {
                    case 1:
                        Status status11 = (Status) fug.a(parcel, Status.CREATOR);
                        yb8 yb8Var = (yb8) fug.a(parcel, yb8.CREATOR);
                        a(parcel);
                        status11.getClass();
                        switch (b) {
                            case 1:
                                jci.a(status11, yb8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        ud9 ud9Var = (ud9) fug.a(parcel, ud9.CREATOR);
                        a(parcel);
                        ((Status) fug.a(parcel, Status.CREATOR)).getClass();
                        scg.a();
                        break;
                    case 3:
                        hj2 hj2Var = (hj2) fug.a(parcel, hj2.CREATOR);
                        a(parcel);
                        ((Status) fug.a(parcel, Status.CREATOR)).getClass();
                        scg.a();
                        break;
                    case 4:
                        zb8 zb8Var = (zb8) fug.a(parcel, zb8.CREATOR);
                        a(parcel);
                        ((Status) fug.a(parcel, Status.CREATOR)).getClass();
                        scg.a();
                        break;
                    case 5:
                        jd9 jd9Var = (jd9) fug.a(parcel, jd9.CREATOR);
                        a(parcel);
                        ((Status) fug.a(parcel, Status.CREATOR)).getClass();
                        scg.a();
                        break;
                    case 6:
                        l13 l13Var = (l13) fug.a(parcel, l13.CREATOR);
                        a(parcel);
                        ((Status) fug.a(parcel, Status.CREATOR)).getClass();
                        scg.a();
                        break;
                    case 7:
                        Status status12 = (Status) fug.a(parcel, Status.CREATOR);
                        f13 f13Var = (f13) fug.a(parcel, f13.CREATOR);
                        a(parcel);
                        status12.getClass();
                        switch (b) {
                            case 0:
                                jci.a(status12, f13Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        id9 id9Var = (id9) fug.a(parcel, id9.CREATOR);
                        a(parcel);
                        ((Status) fug.a(parcel, Status.CREATOR)).getClass();
                        scg.a();
                        break;
                    case 9:
                        cj2 cj2Var = (cj2) fug.a(parcel, cj2.CREATOR);
                        a(parcel);
                        ((Status) fug.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        vna vnaVar = (vna) fug.a(parcel, vna.CREATOR);
                        a(parcel);
                        ((Status) fug.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        dj2 dj2Var = (dj2) fug.a(parcel, dj2.CREATOR);
                        a(parcel);
                        ((Status) fug.a(parcel, Status.CREATOR)).getClass();
                        scg.a();
                        break;
                    case 12:
                        is5 is5Var = (is5) fug.a(parcel, is5.CREATOR);
                        a(parcel);
                        ((Status) fug.a(parcel, Status.CREATOR)).getClass();
                        scg.a();
                        break;
                    case 13:
                        a94 a94Var = (a94) fug.a(parcel, a94.CREATOR);
                        a(parcel);
                        ((Status) fug.a(parcel, Status.CREATOR)).getClass();
                        scg.a();
                        break;
                    case 14:
                        n33 n33Var = (n33) fug.a(parcel, n33.CREATOR);
                        a(parcel);
                        ((Status) fug.a(parcel, Status.CREATOR)).getClass();
                        scg.a();
                        break;
                    case 15:
                        zi2 zi2Var = (zi2) fug.a(parcel, zi2.CREATOR);
                        a(parcel);
                        ((Status) fug.a(parcel, Status.CREATOR)).getClass();
                        scg.a();
                        break;
                }
                return false;
            case 8:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return e(parcel, i);
            case 9:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return d(i, parcel, parcel2);
            case 10:
            default:
                return super.onTransact(i, parcel, parcel2, i2);
            case 11:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                kmi kmiVar = (kmi) this;
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i != 6) {
                                    if (i != 8) {
                                        if (i != 10) {
                                            if (i != 11) {
                                                if (i != 15) {
                                                    if (i == 16) {
                                                        Status status13 = (Status) oug.a(parcel, Status.CREATOR);
                                                        parcel.readString();
                                                        parcel.readInt();
                                                        scg.a();
                                                    }
                                                } else {
                                                    Status status14 = (Status) oug.a(parcel, Status.CREATOR);
                                                    rph rphVar = (rph) oug.a(parcel, rph.CREATOR);
                                                    scg.a();
                                                }
                                            } else {
                                                Status status15 = (Status) oug.a(parcel, Status.CREATOR);
                                                scg.a();
                                            }
                                        } else {
                                            Status status16 = (Status) oug.a(parcel, Status.CREATOR);
                                            parcel.readInt();
                                            scg.a();
                                        }
                                    } else {
                                        Status status17 = (Status) oug.a(parcel, Status.CREATOR);
                                        s0h s0hVar = (s0h) oug.a(parcel, s0h.CREATOR);
                                        scg.a();
                                    }
                                } else {
                                    Status status18 = (Status) oug.a(parcel, Status.CREATOR);
                                    dch dchVar = (dch) oug.a(parcel, dch.CREATOR);
                                    scg.a();
                                }
                            } else {
                                Status status19 = (Status) oug.a(parcel, Status.CREATOR);
                                parcel.readInt();
                                scg.a();
                            }
                        } else {
                            Status status20 = (Status) oug.a(parcel, Status.CREATOR);
                            dw9 dw9Var = (dw9) oug.a(parcel, dw9.CREATOR);
                            scg.a();
                        }
                    } else {
                        parcel.readString();
                        scg.a();
                    }
                    return false;
                }
                kmiVar.b.a(new pki((Status) oug.a(parcel, Status.CREATOR), (oig) oug.a(parcel, oig.CREATOR)));
                return true;
            case 12:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                return d(i, parcel, parcel2);
            case 13:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                if (i != 1) {
                    if (i != 2) {
                        return false;
                    }
                    Status status21 = (Status) nug.a(parcel, Status.CREATOR);
                    t64 t64Var = (t64) nug.a(parcel, t64.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        f(status21, t64Var);
                        return true;
                    }
                    throw new BadParcelableException(loa.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                }
                Status status22 = (Status) nug.a(parcel, Status.CREATOR);
                ys5 ys5Var = (ys5) nug.a(parcel, ys5.CREATOR);
                int dataAvail6 = parcel.dataAvail();
                if (dataAvail6 <= 0) {
                    P(status22, ys5Var);
                    return true;
                }
                throw new BadParcelableException(loa.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
            case 14:
                if (i > 16777215) {
                    if (super.onTransact(i, parcel, parcel2, i2)) {
                        return true;
                    }
                } else {
                    parcel.enforceInterface(getInterfaceDescriptor());
                }
                switch (i) {
                    case 1:
                        parcel.readInt();
                        MaskedWallet maskedWallet = (MaskedWallet) pug.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) pug.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = pug.a;
                        if (parcel.readInt() != 0) {
                            z4 = true;
                        }
                        Bundle bundle3 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = pug.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status23 = (Status) pug.a(parcel, Status.CREATOR);
                        zuh zuhVar = (zuh) pug.a(parcel, zuh.CREATOR);
                        Bundle bundle6 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status24 = (Status) pug.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status25 = (Status) pug.a(parcel, Status.CREATOR);
                        if (parcel.readInt() != 0) {
                            z4 = true;
                        }
                        Bundle bundle8 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        Q(status25, z4);
                        return true;
                    case 10:
                        Status status26 = (Status) pug.a(parcel, Status.CREATOR);
                        j5i j5iVar = (j5i) pug.a(parcel, j5i.CREATOR);
                        Bundle bundle9 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status27 = (Status) pug.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status28 = (Status) pug.a(parcel, Status.CREATOR);
                        kng kngVar = (kng) pug.a(parcel, kng.CREATOR);
                        Bundle bundle11 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status29 = (Status) pug.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        R((Status) pug.a(parcel, Status.CREATOR), (p78) pug.a(parcel, p78.CREATOR));
                        return true;
                    case 15:
                        Status status30 = (Status) pug.a(parcel, Status.CREATOR);
                        lmi lmiVar = (lmi) pug.a(parcel, lmi.CREATOR);
                        Bundle bundle14 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status31 = (Status) pug.a(parcel, Status.CREATOR);
                        idi idiVar = (idi) pug.a(parcel, idi.CREATOR);
                        Bundle bundle15 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status32 = (Status) pug.a(parcel, Status.CREATOR);
                        iii iiiVar = (iii) pug.a(parcel, iii.CREATOR);
                        Bundle bundle16 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status33 = (Status) pug.a(parcel, Status.CREATOR);
                        o78 o78Var = (o78) pug.a(parcel, o78.CREATOR);
                        Bundle bundle18 = (Bundle) pug.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, p78 p78Var) {
    }

    public void S(int i, boolean z) {
    }

    public xcg(byte b) {
        this.a = b;
        switch (b) {
            case 14:
                attachInterface(this, "com.google.android.gms.wallet.internal.IWalletServiceCallbacks");
                return;
            default:
                attachInterface(this, "com.google.android.gms.recaptchabase.internal.IRecaptchaBaseCallbacks");
                return;
        }
    }
}
