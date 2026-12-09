package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class zhd extends zcd implements IInterface {
    public final byte b;
    public final cid c;

    public zhd(cid cidVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = cidVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        cid cidVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) thd.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) thd.a(parcel, Status.CREATOR);
                thd.b(parcel);
                c9d.b();
                return false;
            case 102:
                Status status2 = (Status) thd.a(parcel, Status.CREATOR);
                thd.b(parcel);
                switch (b) {
                    case 0:
                        cidVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) thd.a(parcel, Status.CREATOR);
                thd.b(parcel);
                switch (b) {
                    case 1:
                        cidVar.a(status3);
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
