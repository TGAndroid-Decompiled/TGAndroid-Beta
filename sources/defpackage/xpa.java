package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
public final class xpa extends t25 {
    public final boolean F;
    public final ef4 G;
    public final Bundle H;
    public final Integer I;

    public xpa(Context context, Looper looper, ef4 ef4Var, Bundle bundle, a35 a35Var, b35 b35Var) {
        super(44, ef4Var, a35Var, b35Var, context, looper);
        this.F = true;
        this.G = ef4Var;
        this.H = bundle;
        this.I = (Integer) ef4Var.h;
    }

    public final void B(ibd ibdVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = bab.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            w1f.h(num);
            sdd sddVar = new sdd(2, account, num.intValue(), googleSignInAccount);
            add addVar = (add) k();
            fdd fddVar = new fdd(1, sddVar);
            Parcel c = addVar.c();
            ncd.b(c, fddVar);
            ncd.c(c, ibdVar);
            addVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                ibdVar.U(new ldd(1, new zt2(8, null, null), null));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
        if (queryLocalInterface instanceof add) {
            return (add) queryLocalInterface;
        }
        return new n9d(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        ef4 ef4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) ef4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) ef4Var.a);
        }
        return bundle;
    }

    @Override
    public final int i() {
        return 12451000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.signin.internal.ISignInService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.signin.service.START";
    }

    @Override
    public final boolean w() {
        return this.F;
    }
}
