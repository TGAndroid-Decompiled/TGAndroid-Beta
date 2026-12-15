package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class yjd extends xed implements IInterface {
    public final byte b;
    public final bkd c;

    public yjd(bkd bkdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = bkdVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        bkd bkdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) sjd.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) sjd.a(parcel, Status.CREATOR);
                sjd.b(parcel);
                bbd.b();
                return false;
            case 102:
                Status status2 = (Status) sjd.a(parcel, Status.CREATOR);
                sjd.b(parcel);
                switch (b) {
                    case 0:
                        bkdVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) sjd.a(parcel, Status.CREATOR);
                sjd.b(parcel);
                switch (b) {
                    case 1:
                        bkdVar.a(status3);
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
