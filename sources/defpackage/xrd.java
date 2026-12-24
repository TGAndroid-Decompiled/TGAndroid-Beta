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
public abstract class xrd extends Binder implements IInterface {
    public final byte a;

    public xrd(String str, byte b) {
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
        int i = h9e.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, e26 e26Var);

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

    public abstract void f(Status status, pc4 pc4Var);

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        jq createFromParcel;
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
                rtd rtdVar = (rtd) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = msd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    zsd createFromParcel3 = parcel.readInt() == 0 ? null : zsd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            hk0 hk0Var = wrd.l;
                            Log.i(hk0Var.b, hk0Var.b("Verification support info received.", new Object[0]));
                            hk0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            hk0 hk0Var2 = wrd.l;
                            Log.w(hk0Var2.b, hk0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        nof.a(createFromParcel2, createFromParcel3, rtdVar.b);
                        return true;
                    }
                    throw new BadParcelableException(dg9.m(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = msd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    rsd createFromParcel5 = parcel.readInt() == 0 ? null : rsd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        uod.b();
                    } else {
                        throw new BadParcelableException(dg9.m(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = msd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    dtd createFromParcel7 = parcel.readInt() == 0 ? null : dtd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? jq.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        uod.b();
                    } else {
                        throw new BadParcelableException(dg9.m(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                mae maeVar = (mae) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = v1e.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        maeVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(dg9.m(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                iaf iafVar = (iaf) this;
                switch (i) {
                    case 1:
                        iafVar.b.a((Status) b9e.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) b9e.a(parcel, Status.CREATOR);
                        uod.b();
                        break;
                    case 3:
                        Status status2 = (Status) b9e.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        uod.b();
                        break;
                    case 4:
                        Status status3 = (Status) b9e.a(parcel, Status.CREATOR);
                        uod.b();
                        break;
                    case 5:
                        Status status4 = (Status) b9e.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        uod.b();
                        break;
                    case 6:
                        Status status5 = (Status) b9e.a(parcel, Status.CREATOR);
                        dme[] dmeVarArr = (dme[]) parcel.createTypedArray(dme.CREATOR);
                        uod.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) b9e.a(parcel, DataHolder.CREATOR);
                        uod.b();
                        break;
                    case 8:
                        Status status6 = (Status) b9e.a(parcel, Status.CREATOR);
                        k9e k9eVar = (k9e) b9e.a(parcel, k9e.CREATOR);
                        uod.b();
                        break;
                    case 9:
                        Status status7 = (Status) b9e.a(parcel, Status.CREATOR);
                        k9e k9eVar2 = (k9e) b9e.a(parcel, k9e.CREATOR);
                        uod.b();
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
                o46 o46Var = (o46) this;
                TaskCompletionSource taskCompletionSource = o46Var.c;
                byte b = o46Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) h9e.a(parcel, Status.CREATOR);
                        kn8 kn8Var = (kn8) h9e.a(parcel, kn8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                nof.a(status8, kn8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        xq9 xq9Var = (xq9) h9e.a(parcel, xq9.CREATOR);
                        a(parcel);
                        ((Status) h9e.a(parcel, Status.CREATOR)).getClass();
                        uod.b();
                        break;
                    case 3:
                        qn2 qn2Var = (qn2) h9e.a(parcel, qn2.CREATOR);
                        a(parcel);
                        ((Status) h9e.a(parcel, Status.CREATOR)).getClass();
                        uod.b();
                        break;
                    case 4:
                        ln8 ln8Var = (ln8) h9e.a(parcel, ln8.CREATOR);
                        a(parcel);
                        ((Status) h9e.a(parcel, Status.CREATOR)).getClass();
                        uod.b();
                        break;
                    case 5:
                        mq9 mq9Var = (mq9) h9e.a(parcel, mq9.CREATOR);
                        a(parcel);
                        ((Status) h9e.a(parcel, Status.CREATOR)).getClass();
                        uod.b();
                        break;
                    case 6:
                        c63 c63Var = (c63) h9e.a(parcel, c63.CREATOR);
                        a(parcel);
                        ((Status) h9e.a(parcel, Status.CREATOR)).getClass();
                        uod.b();
                        break;
                    case 7:
                        Status status9 = (Status) h9e.a(parcel, Status.CREATOR);
                        w53 w53Var = (w53) h9e.a(parcel, w53.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                nof.a(status9, w53Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        lq9 lq9Var = (lq9) h9e.a(parcel, lq9.CREATOR);
                        a(parcel);
                        ((Status) h9e.a(parcel, Status.CREATOR)).getClass();
                        uod.b();
                        break;
                    case 9:
                        jn2 jn2Var = (jn2) h9e.a(parcel, jn2.CREATOR);
                        a(parcel);
                        ((Status) h9e.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        z3b z3bVar = (z3b) h9e.a(parcel, z3b.CREATOR);
                        a(parcel);
                        ((Status) h9e.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        kn2 kn2Var = (kn2) h9e.a(parcel, kn2.CREATOR);
                        a(parcel);
                        ((Status) h9e.a(parcel, Status.CREATOR)).getClass();
                        uod.b();
                        break;
                    case 12:
                        o16 o16Var = (o16) h9e.a(parcel, o16.CREATOR);
                        a(parcel);
                        ((Status) h9e.a(parcel, Status.CREATOR)).getClass();
                        uod.b();
                        break;
                    case 13:
                        we4 we4Var = (we4) h9e.a(parcel, we4.CREATOR);
                        a(parcel);
                        ((Status) h9e.a(parcel, Status.CREATOR)).getClass();
                        uod.b();
                        break;
                    case 14:
                        g83 g83Var = (g83) h9e.a(parcel, g83.CREATOR);
                        a(parcel);
                        ((Status) h9e.a(parcel, Status.CREATOR)).getClass();
                        uod.b();
                        break;
                    case 15:
                        gn2 gn2Var = (gn2) h9e.a(parcel, gn2.CREATOR);
                        a(parcel);
                        ((Status) h9e.a(parcel, Status.CREATOR)).getClass();
                        uod.b();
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
                r1g r1gVar = (r1g) this;
                if (i == 1) {
                    r1gVar.b.a(new vzf((Status) q9e.a(parcel, Status.CREATOR), (rxd) q9e.a(parcel, rxd.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    uod.b();
                } else if (i == 3) {
                    Status status10 = (Status) q9e.a(parcel, Status.CREATOR);
                    faa faaVar = (faa) q9e.a(parcel, faa.CREATOR);
                    uod.b();
                } else if (i == 4) {
                    Status status11 = (Status) q9e.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    uod.b();
                } else if (i == 6) {
                    Status status12 = (Status) q9e.a(parcel, Status.CREATOR);
                    hre hreVar = (hre) q9e.a(parcel, hre.CREATOR);
                    uod.b();
                } else if (i == 8) {
                    Status status13 = (Status) q9e.a(parcel, Status.CREATOR);
                    xfe xfeVar = (xfe) q9e.a(parcel, xfe.CREATOR);
                    uod.b();
                } else if (i == 10) {
                    Status status14 = (Status) q9e.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    uod.b();
                } else if (i == 11) {
                    Status status15 = (Status) q9e.a(parcel, Status.CREATOR);
                    uod.b();
                } else if (i == 15) {
                    Status status16 = (Status) q9e.a(parcel, Status.CREATOR);
                    w4f w4fVar = (w4f) q9e.a(parcel, w4f.CREATOR);
                    uod.b();
                } else if (i == 16) {
                    Status status17 = (Status) q9e.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    uod.b();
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
                    Status status18 = (Status) p9e.a(parcel, Status.CREATOR);
                    e26 e26Var = (e26) p9e.a(parcel, e26.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, e26Var);
                        return true;
                    }
                    throw new BadParcelableException(dg9.m(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) p9e.a(parcel, Status.CREATOR);
                    pc4 pc4Var = (pc4) p9e.a(parcel, pc4.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, pc4Var);
                        return true;
                    }
                    throw new BadParcelableException(dg9.m(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) r9e.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) r9e.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = r9e.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = r9e.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) r9e.a(parcel, Status.CREATOR);
                        eaf eafVar = (eaf) r9e.a(parcel, eaf.CREATOR);
                        Bundle bundle6 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) r9e.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) r9e.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) r9e.a(parcel, Status.CREATOR);
                        okf okfVar = (okf) r9e.a(parcel, okf.CREATOR);
                        Bundle bundle9 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) r9e.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) r9e.a(parcel, Status.CREATOR);
                        m2e m2eVar = (m2e) r9e.a(parcel, m2e.CREATOR);
                        Bundle bundle11 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) r9e.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        R((Status) r9e.a(parcel, Status.CREATOR), (qi8) r9e.a(parcel, qi8.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) r9e.a(parcel, Status.CREATOR);
                        s1g s1gVar = (s1g) r9e.a(parcel, s1g.CREATOR);
                        Bundle bundle14 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) r9e.a(parcel, Status.CREATOR);
                        nsf nsfVar = (nsf) r9e.a(parcel, nsf.CREATOR);
                        Bundle bundle15 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) r9e.a(parcel, Status.CREATOR);
                        oxf oxfVar = (oxf) r9e.a(parcel, oxf.CREATOR);
                        Bundle bundle16 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) r9e.a(parcel, Status.CREATOR);
                        pi8 pi8Var = (pi8) r9e.a(parcel, pi8.CREATOR);
                        Bundle bundle18 = (Bundle) r9e.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, qi8 qi8Var) {
    }

    public void S(int i, boolean z) {
    }

    public xrd(byte b) {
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

    public xrd(byte b, boolean z) {
        this.a = b;
    }
}
