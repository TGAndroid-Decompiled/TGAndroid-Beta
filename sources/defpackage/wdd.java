package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class wdd extends acd implements IInterface {
    public final byte b;

    public wdd(byte b) {
        super("com.google.android.gms.common.moduleinstall.internal.IModuleInstallCallbacks", (byte) 1);
        this.b = b;
        switch (b) {
            case 1:
                super("com.google.android.gms.signin.internal.ISignInCallbacks", (byte) 1);
                return;
            default:
                return;
        }
    }

    public void T(Status status, ll7 ll7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(zfd zfdVar);

    public void V(Status status, nl7 nl7Var) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean b(int i, Parcel parcel, Parcel parcel2) {
        switch (this.b) {
            case 0:
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                Status status = (Status) bfd.a(parcel, Status.CREATOR);
                                bfd.d(parcel);
                                b8d.b();
                            }
                        } else {
                            Status status2 = (Status) bfd.a(parcel, Status.CREATOR);
                            ml7 ml7Var = (ml7) bfd.a(parcel, ml7.CREATOR);
                            bfd.d(parcel);
                            b8d.b();
                        }
                        return false;
                    }
                    bfd.d(parcel);
                    V((Status) bfd.a(parcel, Status.CREATOR), (nl7) bfd.a(parcel, nl7.CREATOR));
                    return true;
                }
                bfd.d(parcel);
                T((Status) bfd.a(parcel, Status.CREATOR), (ll7) bfd.a(parcel, ll7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        su2 su2Var = (su2) bfd.a(parcel, su2.CREATOR);
                        xdd xddVar = (xdd) bfd.a(parcel, xdd.CREATOR);
                        bfd.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) bfd.a(parcel, Status.CREATOR);
                        bfd.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) bfd.a(parcel, Status.CREATOR);
                        bfd.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) bfd.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) bfd.a(parcel, GoogleSignInAccount.CREATOR);
                        bfd.d(parcel);
                        break;
                    case 8:
                        bfd.d(parcel);
                        U((zfd) bfd.a(parcel, zfd.CREATOR));
                        break;
                    case 9:
                        rfd rfdVar = (rfd) bfd.a(parcel, rfd.CREATOR);
                        bfd.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
