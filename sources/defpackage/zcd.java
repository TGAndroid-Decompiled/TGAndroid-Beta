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
public abstract class zcd extends Binder implements IInterface {
    public final byte a;

    public zcd(String str, byte b) {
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
        int i = mud.a;
        int dataAvail = parcel.dataAvail();
        if (dataAvail <= 0) {
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(dataAvail).length() + 45);
        sb.append("Parcel data not fully consumed, unread size: ");
        sb.append(dataAvail);
        throw new BadParcelableException(sb.toString());
    }

    public abstract void P(Status status, dv5 dv5Var);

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

    public abstract void f(Status status, w74 w74Var);

    @Override
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        boolean z;
        hp createFromParcel;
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
                ted tedVar = (ted) this;
                if (i == 3) {
                    Parcelable.Creator<Status> creator = Status.CREATOR;
                    int i3 = odd.a;
                    Status createFromParcel2 = parcel.readInt() == 0 ? null : creator.createFromParcel(parcel);
                    bed createFromParcel3 = parcel.readInt() == 0 ? null : bed.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail = parcel.dataAvail();
                    if (dataAvail <= 0) {
                        createFromParcel2.getClass();
                        if (createFromParcel2.b() && createFromParcel3 != null) {
                            ui0 ui0Var = ycd.l;
                            Log.i(ui0Var.b, ui0Var.b("Verification support info received.", new Object[0]));
                            ui0Var.a("result: " + createFromParcel3, new Object[0]);
                        } else {
                            ui0 ui0Var2 = ycd.l;
                            Log.w(ui0Var2.b, ui0Var2.b("Failed to get verification support info. Status: " + createFromParcel2, new Object[0]));
                        }
                        i9f.a(createFromParcel2, createFromParcel3, tedVar.b);
                        return true;
                    }
                    throw new BadParcelableException(op9.k(dataAvail, "Parcel data not fully consumed, unread size: "));
                }
                if (i == 4) {
                    Parcelable.Creator<Status> creator2 = Status.CREATOR;
                    int i4 = odd.a;
                    Status createFromParcel4 = parcel.readInt() == 0 ? null : creator2.createFromParcel(parcel);
                    tdd createFromParcel5 = parcel.readInt() == 0 ? null : tdd.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail2 = parcel.dataAvail();
                    if (dataAvail2 <= 0) {
                        createFromParcel4.getClass();
                        c9d.b();
                    } else {
                        throw new BadParcelableException(op9.k(dataAvail2, "Parcel data not fully consumed, unread size: "));
                    }
                } else if (i == 5) {
                    Parcelable.Creator<Status> creator3 = Status.CREATOR;
                    int i5 = odd.a;
                    Status createFromParcel6 = parcel.readInt() == 0 ? null : creator3.createFromParcel(parcel);
                    fed createFromParcel7 = parcel.readInt() == 0 ? null : fed.CREATOR.createFromParcel(parcel);
                    createFromParcel = parcel.readInt() != 0 ? hp.CREATOR.createFromParcel(parcel) : null;
                    int dataAvail3 = parcel.dataAvail();
                    if (dataAvail3 <= 0) {
                        createFromParcel6.getClass();
                        c9d.b();
                    } else {
                        throw new BadParcelableException(op9.k(dataAvail3, "Parcel data not fully consumed, unread size: "));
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
                rvd rvdVar = (rvd) this;
                if (i == 1) {
                    int readInt = parcel.readInt();
                    int i6 = and.a;
                    int dataAvail4 = parcel.dataAvail();
                    if (dataAvail4 <= 0) {
                        rvdVar.b.a(Integer.valueOf(readInt));
                        return true;
                    }
                    throw new BadParcelableException(op9.k(dataAvail4, "Parcel data not fully consumed, unread size: "));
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
                pve pveVar = (pve) this;
                switch (i) {
                    case 1:
                        pveVar.b.a((Status) gud.a(parcel, Status.CREATOR));
                        return true;
                    case 2:
                        Status status = (Status) gud.a(parcel, Status.CREATOR);
                        c9d.b();
                        break;
                    case 3:
                        Status status2 = (Status) gud.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        c9d.b();
                        break;
                    case 4:
                        Status status3 = (Status) gud.a(parcel, Status.CREATOR);
                        c9d.b();
                        break;
                    case 5:
                        Status status4 = (Status) gud.a(parcel, Status.CREATOR);
                        parcel.readLong();
                        c9d.b();
                        break;
                    case 6:
                        Status status5 = (Status) gud.a(parcel, Status.CREATOR);
                        i7e[] i7eVarArr = (i7e[]) parcel.createTypedArray(i7e.CREATOR);
                        c9d.b();
                        break;
                    case 7:
                        DataHolder dataHolder = (DataHolder) gud.a(parcel, DataHolder.CREATOR);
                        c9d.b();
                        break;
                    case 8:
                        Status status6 = (Status) gud.a(parcel, Status.CREATOR);
                        pud pudVar = (pud) gud.a(parcel, pud.CREATOR);
                        c9d.b();
                        break;
                    case 9:
                        Status status7 = (Status) gud.a(parcel, Status.CREATOR);
                        pud pudVar2 = (pud) gud.a(parcel, pud.CREATOR);
                        c9d.b();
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
                fx5 fx5Var = (fx5) this;
                TaskCompletionSource taskCompletionSource = fx5Var.c;
                byte b = fx5Var.b;
                switch (i) {
                    case 1:
                        Status status8 = (Status) mud.a(parcel, Status.CREATOR);
                        je8 je8Var = (je8) mud.a(parcel, je8.CREATOR);
                        a(parcel);
                        status8.getClass();
                        switch (b) {
                            case 1:
                                i9f.a(status8, je8Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 2:
                        kh9 kh9Var = (kh9) mud.a(parcel, kh9.CREATOR);
                        a(parcel);
                        ((Status) mud.a(parcel, Status.CREATOR)).getClass();
                        c9d.b();
                        break;
                    case 3:
                        yk2 yk2Var = (yk2) mud.a(parcel, yk2.CREATOR);
                        a(parcel);
                        ((Status) mud.a(parcel, Status.CREATOR)).getClass();
                        c9d.b();
                        break;
                    case 4:
                        ke8 ke8Var = (ke8) mud.a(parcel, ke8.CREATOR);
                        a(parcel);
                        ((Status) mud.a(parcel, Status.CREATOR)).getClass();
                        c9d.b();
                        break;
                    case 5:
                        zg9 zg9Var = (zg9) mud.a(parcel, zg9.CREATOR);
                        a(parcel);
                        ((Status) mud.a(parcel, Status.CREATOR)).getClass();
                        c9d.b();
                        break;
                    case 6:
                        k33 k33Var = (k33) mud.a(parcel, k33.CREATOR);
                        a(parcel);
                        ((Status) mud.a(parcel, Status.CREATOR)).getClass();
                        c9d.b();
                        break;
                    case 7:
                        Status status9 = (Status) mud.a(parcel, Status.CREATOR);
                        e33 e33Var = (e33) mud.a(parcel, e33.CREATOR);
                        a(parcel);
                        status9.getClass();
                        switch (b) {
                            case 0:
                                i9f.a(status9, e33Var, taskCompletionSource);
                                return true;
                            default:
                                throw new UnsupportedOperationException();
                        }
                    case 8:
                        yg9 yg9Var = (yg9) mud.a(parcel, yg9.CREATOR);
                        a(parcel);
                        ((Status) mud.a(parcel, Status.CREATOR)).getClass();
                        c9d.b();
                        break;
                    case 9:
                        rk2 rk2Var = (rk2) mud.a(parcel, rk2.CREATOR);
                        a(parcel);
                        ((Status) mud.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 10:
                        jta jtaVar = (jta) mud.a(parcel, jta.CREATOR);
                        a(parcel);
                        ((Status) mud.a(parcel, Status.CREATOR)).getClass();
                        throw new UnsupportedOperationException();
                    case 11:
                        sk2 sk2Var = (sk2) mud.a(parcel, sk2.CREATOR);
                        a(parcel);
                        ((Status) mud.a(parcel, Status.CREATOR)).getClass();
                        c9d.b();
                        break;
                    case 12:
                        pu5 pu5Var = (pu5) mud.a(parcel, pu5.CREATOR);
                        a(parcel);
                        ((Status) mud.a(parcel, Status.CREATOR)).getClass();
                        c9d.b();
                        break;
                    case 13:
                        w94 w94Var = (w94) mud.a(parcel, w94.CREATOR);
                        a(parcel);
                        ((Status) mud.a(parcel, Status.CREATOR)).getClass();
                        c9d.b();
                        break;
                    case 14:
                        n53 n53Var = (n53) mud.a(parcel, n53.CREATOR);
                        a(parcel);
                        ((Status) mud.a(parcel, Status.CREATOR)).getClass();
                        c9d.b();
                        break;
                    case 15:
                        ok2 ok2Var = (ok2) mud.a(parcel, ok2.CREATOR);
                        a(parcel);
                        ((Status) mud.a(parcel, Status.CREATOR)).getClass();
                        c9d.b();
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
                anf anfVar = (anf) this;
                if (i == 1) {
                    anfVar.b.a(new elf((Status) vud.a(parcel, Status.CREATOR), (qid) vud.a(parcel, qid.CREATOR)));
                    return true;
                }
                if (i == 2) {
                    parcel.readString();
                    c9d.b();
                } else if (i == 3) {
                    Status status10 = (Status) vud.a(parcel, Status.CREATOR);
                    c0a c0aVar = (c0a) vud.a(parcel, c0a.CREATOR);
                    c9d.b();
                } else if (i == 4) {
                    Status status11 = (Status) vud.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    c9d.b();
                } else if (i == 6) {
                    Status status12 = (Status) vud.a(parcel, Status.CREATOR);
                    nce nceVar = (nce) vud.a(parcel, nce.CREATOR);
                    c9d.b();
                } else if (i == 8) {
                    Status status13 = (Status) vud.a(parcel, Status.CREATOR);
                    c1e c1eVar = (c1e) vud.a(parcel, c1e.CREATOR);
                    c9d.b();
                } else if (i == 10) {
                    Status status14 = (Status) vud.a(parcel, Status.CREATOR);
                    parcel.readInt();
                    c9d.b();
                } else if (i == 11) {
                    Status status15 = (Status) vud.a(parcel, Status.CREATOR);
                    c9d.b();
                } else if (i == 15) {
                    Status status16 = (Status) vud.a(parcel, Status.CREATOR);
                    dqe dqeVar = (dqe) vud.a(parcel, dqe.CREATOR);
                    c9d.b();
                } else if (i == 16) {
                    Status status17 = (Status) vud.a(parcel, Status.CREATOR);
                    parcel.readString();
                    parcel.readInt();
                    c9d.b();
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
                    Status status18 = (Status) uud.a(parcel, Status.CREATOR);
                    dv5 dv5Var = (dv5) uud.a(parcel, dv5.CREATOR);
                    int dataAvail5 = parcel.dataAvail();
                    if (dataAvail5 <= 0) {
                        P(status18, dv5Var);
                        return true;
                    }
                    throw new BadParcelableException(op9.k(dataAvail5, "Parcel data not fully consumed, unread size: "));
                } else if (i != 2) {
                    return false;
                } else {
                    Status status19 = (Status) uud.a(parcel, Status.CREATOR);
                    w74 w74Var = (w74) uud.a(parcel, w74.CREATOR);
                    int dataAvail6 = parcel.dataAvail();
                    if (dataAvail6 <= 0) {
                        f(status19, w74Var);
                        return true;
                    }
                    throw new BadParcelableException(op9.k(dataAvail6, "Parcel data not fully consumed, unread size: "));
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
                        MaskedWallet maskedWallet = (MaskedWallet) wud.a(parcel, MaskedWallet.CREATOR);
                        Bundle bundle = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 2:
                        parcel.readInt();
                        FullWallet fullWallet = (FullWallet) wud.a(parcel, FullWallet.CREATOR);
                        Bundle bundle2 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 3:
                        int readInt2 = parcel.readInt();
                        int i7 = wud.a;
                        z4 = parcel.readInt() != 0;
                        Bundle bundle3 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        S(readInt2, z4);
                        return true;
                    case 4:
                        parcel.readInt();
                        Bundle bundle4 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 5:
                    default:
                        return false;
                    case 6:
                        parcel.readInt();
                        int i8 = wud.a;
                        parcel.readInt();
                        Bundle bundle5 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 7:
                        Status status20 = (Status) wud.a(parcel, Status.CREATOR);
                        lve lveVar = (lve) wud.a(parcel, lve.CREATOR);
                        Bundle bundle6 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 8:
                        Status status21 = (Status) wud.a(parcel, Status.CREATOR);
                        Bundle bundle7 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 9:
                        Status status22 = (Status) wud.a(parcel, Status.CREATOR);
                        z4 = parcel.readInt() != 0;
                        Bundle bundle8 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        Q(status22, z4);
                        return true;
                    case 10:
                        Status status23 = (Status) wud.a(parcel, Status.CREATOR);
                        w5f w5fVar = (w5f) wud.a(parcel, w5f.CREATOR);
                        Bundle bundle9 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 11:
                        Status status24 = (Status) wud.a(parcel, Status.CREATOR);
                        Bundle bundle10 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 12:
                        Status status25 = (Status) wud.a(parcel, Status.CREATOR);
                        rnd rndVar = (rnd) wud.a(parcel, rnd.CREATOR);
                        Bundle bundle11 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 13:
                        Status status26 = (Status) wud.a(parcel, Status.CREATOR);
                        Bundle bundle12 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 14:
                        Bundle bundle13 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        R((Status) wud.a(parcel, Status.CREATOR), (p98) wud.a(parcel, p98.CREATOR));
                        return true;
                    case 15:
                        Status status27 = (Status) wud.a(parcel, Status.CREATOR);
                        bnf bnfVar = (bnf) wud.a(parcel, bnf.CREATOR);
                        Bundle bundle14 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 16:
                        Status status28 = (Status) wud.a(parcel, Status.CREATOR);
                        wdf wdfVar = (wdf) wud.a(parcel, wdf.CREATOR);
                        Bundle bundle15 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 17:
                        Status status29 = (Status) wud.a(parcel, Status.CREATOR);
                        wif wifVar = (wif) wud.a(parcel, wif.CREATOR);
                        Bundle bundle16 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 18:
                        parcel.readInt();
                        Bundle bundle17 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                    case 19:
                        Status status30 = (Status) wud.a(parcel, Status.CREATOR);
                        o98 o98Var = (o98) wud.a(parcel, o98.CREATOR);
                        Bundle bundle18 = (Bundle) wud.a(parcel, Bundle.CREATOR);
                        return true;
                }
        }
    }

    public void Q(Status status, boolean z) {
    }

    public void R(Status status, p98 p98Var) {
    }

    public void S(int i, boolean z) {
    }

    public zcd(byte b) {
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
