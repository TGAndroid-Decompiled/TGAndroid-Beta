package defpackage;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class xad extends c4 {
    public static final Parcelable.Creator<xad> CREATOR = new p8d((byte) 14);
    public final int a;
    public final Account b;
    public final int c;
    public final GoogleSignInAccount d;

    public xad(int i, Account account, int i2, GoogleSignInAccount googleSignInAccount) {
        this.a = i;
        this.b = account;
        this.c = i2;
        this.d = googleSignInAccount;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.k(parcel, 2, this.b, i);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        a1f.k(parcel, 4, this.d, i);
        a1f.s(parcel, r);
    }
}
