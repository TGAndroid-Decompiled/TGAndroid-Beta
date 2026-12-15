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
public abstract class xed extends Binder implements IInterface {
    public final byte a;

    public xed(String str, byte b) {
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
        int i = lwd.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, cw5 cw5Var);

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

    public abstract void f(Status status, m84 m84Var);

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        ip createFromParcel;
        boolean z2;
        boolean z3;
        boolean z4;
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
                rgd rgdVar = (rgd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = mfd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    zfd createFromParcel3 = parcel.readInt() == 0 ? null : zfd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            vi0 vi0Var = wed.l;
                            Log.i(vi0Var.b, vi0Var.b("Verification support info received.", new Object[0]));
                            vi0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            vi0 vi0Var2 = wed.l;
                            Log.w(vi0Var2.b, vi0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        hbf.a(createFromParcel2, createFromParcel3, rgdVar.b);
                        return true;
                    }
                    throw new BadParcelableException(ss9.j(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = mfd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    rfd createFromParcel5 = parcel.readInt() == 0 ? null : rfd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        bbd.b();
                    } else {
                        throw new BadParcelableException(ss9.j(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = mfd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    dgd createFromParcel7 = parcel.readInt() == 0 ? null : dgd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? ip.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        bbd.b();
                    } else {
                        throw new BadParcelableException(ss9.j(dataAvail3, "Parcel data not fully consumed, unread size: "));
                    }
                }
                return false;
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
                qxd qxdVar = (qxd) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = zod.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        qxdVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(ss9.j(dataAvail4, "Parcel data not fully consumed, unread size: "));
                }
                return false;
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
                oxe oxeVar = (oxe) this;
                switch (i) {
                    case 1:
                        oxeVar.b.a((Status) fwd.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) fwd.a(parcel, Status.CREATOR);
                        bbd.b();
                        break;
                    case 3:
                        Status status2 = (Status) fwd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        bbd.b();
                        break;
                    case 4:
                        Status status3 = (Status) fwd.a(parcel, Status.CREATOR);
                        bbd.b();
                        break;
                    case 5:
                        Status status4 = (Status) fwd.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        bbd.b();
                        break;
                    case 6:
                        Status status5 = (Status) fwd.a(parcel, Status.CREATOR);
                        h9e[] h9eVarArr = (h9e[]) parcel.createTypedArray(h9e.CREATOR);
                        bbd.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) fwd.a(parcel, DataHolder.CREATOR);
                        bbd.b();
                        break;
                    case 8:
                        Status status6 = (Status) fwd.a(parcel, Status.CREATOR);
                        owd owdVar = (owd) fwd.a(parcel, owd.CREATOR);
                        bbd.b();
                        break;
                    case 9:
                        Status status7 = (Status) fwd.a(parcel, Status.CREATOR);
                        owd owdVar2 = (owd) fwd.a(parcel, owd.CREATOR);
                        bbd.b();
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
                ey5 ey5Var = (ey5) this;
                TaskCompletionSource taskCompletionSource = ey5Var.c;
                byte b = ey5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) lwd.a(parcel, Status.CREATOR);
                        if8 if8Var = (if8) lwd.a(parcel, if8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                hbf.a(status8, if8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        ji9 ji9Var = (ji9) lwd.a(parcel, ji9.CREATOR);
                        a(parcel);
                        ((Status) lwd.a(parcel, Status.CREATOR)).getClass();
                        bbd.b();
                        break;
                    case 3:
                        kl2 kl2Var = (kl2) lwd.a(parcel, kl2.CREATOR);
                        a(parcel);
                        ((Status) lwd.a(parcel, Status.CREATOR)).getClass();
                        bbd.b();
                        break;
                    case 4:
                        jf8 jf8Var = (jf8) lwd.a(parcel, jf8.CREATOR);
                        a(parcel);
                        ((Status) lwd.a(parcel, Status.CREATOR)).getClass();
                        bbd.b();
                        break;
                    case 5:
                        yh9 yh9Var = (yh9) lwd.a(parcel, yh9.CREATOR);
                        a(parcel);
                        ((Status) lwd.a(parcel, Status.CREATOR)).getClass();
                        bbd.b();
                        break;
                    case 6:
                        v33 v33Var = (v33) lwd.a(parcel, v33.CREATOR);
                        a(parcel);
                        ((Status) lwd.a(parcel, Status.CREATOR)).getClass();
                        bbd.b();
                        break;
                    case 7:
                        Status status9 = (Status) lwd.a(parcel, Status.CREATOR);
                        p33 p33Var = (p33) lwd.a(parcel, p33.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                hbf.a(status9, p33Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        xh9 xh9Var = (xh9) lwd.a(parcel, xh9.CREATOR);
                        a(parcel);
                        ((Status) lwd.a(parcel, Status.CREATOR)).getClass();
                        bbd.b();
                        break;
                    case 9:
                        dl2 dl2Var = (dl2) lwd.a(parcel, dl2.CREATOR);
                        a(parcel);
                        ((Status) lwd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        rua ruaVar = (rua) lwd.a(parcel, rua.CREATOR);
                        a(parcel);
                        ((Status) lwd.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        el2 el2Var = (el2) lwd.a(parcel, el2.CREATOR);
                        a(parcel);
                        ((Status) lwd.a(parcel, Status.CREATOR)).getClass();
                        bbd.b();
                        break;
                    case 12:
                        ov5 ov5Var = (ov5) lwd.a(parcel, ov5.CREATOR);
                        a(parcel);
                        ((Status) lwd.a(parcel, Status.CREATOR)).getClass();
                        bbd.b();
                        break;
                    case 13:
                        ma4 ma4Var = (ma4) lwd.a(parcel, ma4.CREATOR);
                        a(parcel);
                        ((Status) lwd.a(parcel, Status.CREATOR)).getClass();
                        bbd.b();
                        break;
                    case 14:
                        z53 z53Var = (z53) lwd.a(parcel, z53.CREATOR);
                        a(parcel);
                        ((Status) lwd.a(parcel, Status.CREATOR)).getClass();
                        bbd.b();
                        break;
                    case 15:
                        al2 al2Var = (al2) lwd.a(parcel, al2.CREATOR);
                        a(parcel);
                        ((Status) lwd.a(parcel, Status.CREATOR)).getClass();
                        bbd.b();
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
                yof yofVar = (yof) this;
                if (i == 1) {
                    yofVar.b.a(new cnf((Status) uwd.a(parcel, Status.CREATOR), (pkd) uwd.a(parcel, pkd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    bbd.b();
                } else if (i == 3) {
                    Status status10 = (Status) uwd.a(parcel, Status.CREATOR);
                    f1a f1aVar = (f1a) uwd.a(parcel, f1a.CREATOR);
                    bbd.b();
                } else if (i == 4) {
                    Status status11 = (Status) uwd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    bbd.b();
                } else if (i == 6) {
                    Status status12 = (Status) uwd.a(parcel, Status.CREATOR);
                    mee meeVar = (mee) uwd.a(parcel, mee.CREATOR);
                    bbd.b();
                } else if (i == 8) {
                    Status status13 = (Status) uwd.a(parcel, Status.CREATOR);
                    b3e b3eVar = (b3e) uwd.a(parcel, b3e.CREATOR);
                    bbd.b();
                } else if (i == 10) {
                    Status status14 = (Status) uwd.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    bbd.b();
                } else if (i == 11) {
                    Status status15 = (Status) uwd.a(parcel, Status.CREATOR);
                    bbd.b();
                } else if (i == 15) {
                    Status status16 = (Status) uwd.a(parcel, Status.CREATOR);
                    cse cseVar = (cse) uwd.a(parcel, cse.CREATOR);
                    bbd.b();
                } else if (i == 16) {
                    Status status17 = (Status) uwd.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    bbd.b();
                }
                return false;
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
                if (i == 1) {
                    Status status18 = (Status) twd.a(parcel, Status.CREATOR);
                    cw5 cw5Var = (cw5) twd.a(parcel, cw5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, cw5Var);
                        return true;
                    }
                    throw new BadParcelableException(ss9.j(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) twd.a(parcel, Status.CREATOR);
                    m84 m84Var = (m84) twd.a(parcel, m84.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, m84Var);
                        return true;
                    }
                    throw new BadParcelableException(ss9.j(dataAvail6, "Parcel data not fully consumed, unread size: "));
                }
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
                        MaskedWallet maskedWallet = (MaskedWallet) vwd.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) vwd.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = vwd.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = vwd.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) vwd.a(parcel, Status.CREATOR);
                        kxe kxeVar = (kxe) vwd.a(parcel, kxe.CREATOR);
                        Bundle bundle6 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) vwd.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) vwd.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) vwd.a(parcel, Status.CREATOR);
                        u7f u7fVar = (u7f) vwd.a(parcel, u7f.CREATOR);
                        Bundle bundle9 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) vwd.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) vwd.a(parcel, Status.CREATOR);
                        qpd qpdVar = (qpd) vwd.a(parcel, qpd.CREATOR);
                        Bundle bundle11 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) vwd.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        R((Status) vwd.a(parcel, Status.CREATOR), (na8) vwd.a(parcel, na8.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) vwd.a(parcel, Status.CREATOR);
                        zof zofVar = (zof) vwd.a(parcel, zof.CREATOR);
                        Bundle bundle14 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) vwd.a(parcel, Status.CREATOR);
                        uff uffVar = (uff) vwd.a(parcel, uff.CREATOR);
                        Bundle bundle15 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) vwd.a(parcel, Status.CREATOR);
                        ukf ukfVar = (ukf) vwd.a(parcel, ukf.CREATOR);
                        Bundle bundle16 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) vwd.a(parcel, Status.CREATOR);
                        ma8 ma8Var = (ma8) vwd.a(parcel, ma8.CREATOR);
                        Bundle bundle18 = (Bundle) vwd.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, na8 na8Var) {
    }

    public void S(int i, boolean z) {
    }

    public xed(byte b) {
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
