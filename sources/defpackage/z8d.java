package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class z8d extends d7d implements IInterface {
    public final byte b;

    public z8d(byte b) {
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

    public void T(Status status, zi7 zi7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(cbd cbdVar);

    public void V(Status status, bj7 bj7Var) {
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
                                Status status = (Status) ead.a(parcel, Status.CREATOR);
                                ead.d(parcel);
                                w3d.b();
                            }
                        } else {
                            Status status2 = (Status) ead.a(parcel, Status.CREATOR);
                            aj7 aj7Var = (aj7) ead.a(parcel, aj7.CREATOR);
                            ead.d(parcel);
                            w3d.b();
                        }
                        return false;
                    }
                    ead.d(parcel);
                    V((Status) ead.a(parcel, Status.CREATOR), (bj7) ead.a(parcel, bj7.CREATOR));
                    return true;
                }
                ead.d(parcel);
                T((Status) ead.a(parcel, Status.CREATOR), (zi7) ead.a(parcel, zi7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        cu2 cu2Var = (cu2) ead.a(parcel, cu2.CREATOR);
                        a9d a9dVar = (a9d) ead.a(parcel, a9d.CREATOR);
                        ead.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) ead.a(parcel, Status.CREATOR);
                        ead.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) ead.a(parcel, Status.CREATOR);
                        ead.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) ead.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) ead.a(parcel, GoogleSignInAccount.CREATOR);
                        ead.d(parcel);
                        break;
                    case 8:
                        ead.d(parcel);
                        U((cbd) ead.a(parcel, cbd.CREATOR));
                        break;
                    case 9:
                        uad uadVar = (uad) ead.a(parcel, uad.CREATOR);
                        ead.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
