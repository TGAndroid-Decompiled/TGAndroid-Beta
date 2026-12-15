package defpackage;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class wjd extends ved implements IInterface {
    public final byte b;
    public final zjd c;

    public wjd(zjd zjdVar, byte b) {
        super("com.google.android.gms.auth.api.signin.internal.ISignInCallbacks", (byte) 2);
        this.b = b;
        this.c = zjdVar;
    }

    @Override
    public final boolean c(int i, Parcel parcel, Parcel parcel2) {
        zjd zjdVar = this.c;
        byte b = this.b;
        switch (i) {
            case 101:
                GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) qjd.a(parcel, GoogleSignInAccount.CREATOR);
                Status status = (Status) qjd.a(parcel, Status.CREATOR);
                qjd.b(parcel);
                zad.b();
                return false;
            case 102:
                Status status2 = (Status) qjd.a(parcel, Status.CREATOR);
                qjd.b(parcel);
                switch (b) {
                    case 0:
                        zjdVar.a(status2);
                        break;
                    default:
                        throw new UnsupportedOperationException();
                }
            case 103:
                Status status3 = (Status) qjd.a(parcel, Status.CREATOR);
                qjd.b(parcel);
                switch (b) {
                    case 1:
                        zjdVar.a(status3);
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
