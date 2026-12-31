package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class xhg extends xcg implements IInterface {
    public final byte b;
    public final aig c;

    public xhg(aig aigVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = aigVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        aig aigVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) rhg.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) rhg.a(parcel, Status.CREATOR);
                rhg.b(parcel);
                scg.a();
                return false;
            case 102:
                Status status2 = (Status) rhg.a(parcel, Status.CREATOR);
                rhg.b(parcel);
                switch (b) {
                    case 0:
                        aigVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) rhg.a(parcel, Status.CREATOR);
                rhg.b(parcel);
                switch (b) {
                    case 1:
                        aigVar.a(status3);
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
