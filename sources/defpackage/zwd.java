package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class zwd extends xrd implements IInterface {
    public final byte b;
    public final cxd c;

    public zwd(cxd cxdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = cxdVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        cxd cxdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) twd.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) twd.a(parcel, Status.CREATOR);
                twd.b(parcel);
                uod.b();
                return false;
            case 102:
                Status status2 = (Status) twd.a(parcel, Status.CREATOR);
                twd.b(parcel);
                switch (b) {
                    case 0:
                        cxdVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) twd.a(parcel, Status.CREATOR);
                twd.b(parcel);
                switch (b) {
                    case 1:
                        cxdVar.a(status3);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
