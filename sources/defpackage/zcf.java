package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public abstract class zcf extends dbf implements IInterface {
    public final byte b;

    public zcf(byte b) {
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

    public void T(Status status, mu7 mu7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void U(cff cffVar);

    public void V(Status status, ou7 ou7Var) {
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
                                Status status = (Status) eef.a(parcel, Status.CREATOR);
                                eef.d(parcel);
                                yaf.a();
                            }
                        } else {
                            Status status2 = (Status) eef.a(parcel, Status.CREATOR);
                            nu7 nu7Var = (nu7) eef.a(parcel, nu7.CREATOR);
                            eef.d(parcel);
                            yaf.a();
                        }
                        return false;
                    }
                    eef.d(parcel);
                    V((Status) eef.a(parcel, Status.CREATOR), (ou7) eef.a(parcel, ou7.CREATOR));
                    return true;
                }
                eef.d(parcel);
                T((Status) eef.a(parcel, Status.CREATOR), (mu7) eef.a(parcel, mu7.CREATOR));
                return true;
            default:
                switch (i) {
                    case 3:
                        nx2 nx2Var = (nx2) eef.a(parcel, nx2.CREATOR);
                        adf adfVar = (adf) eef.a(parcel, adf.CREATOR);
                        eef.d(parcel);
                        break;
                    case 4:
                        Status status3 = (Status) eef.a(parcel, Status.CREATOR);
                        eef.d(parcel);
                        break;
                    case 5:
                    default:
                        return false;
                    case 6:
                        Status status4 = (Status) eef.a(parcel, Status.CREATOR);
                        eef.d(parcel);
                        break;
                    case 7:
                        Status status5 = (Status) eef.a(parcel, Status.CREATOR);
                        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) eef.a(parcel, GoogleSignInAccount.CREATOR);
                        eef.d(parcel);
                        break;
                    case 8:
                        eef.d(parcel);
                        U((cff) eef.a(parcel, cff.CREATOR));
                        break;
                    case 9:
                        uef uefVar = (uef) eef.a(parcel, uef.CREATOR);
                        eef.d(parcel);
                        break;
                }
                parcel2.writeNoException();
                return true;
        }
    }
}
