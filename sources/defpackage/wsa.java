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
public final class wsa extends h55 {
    public final boolean F;
    public final qg4 G;
    public final Bundle H;
    public final Integer I;

    public wsa(Context context, Looper looper, qg4 qg4Var, Bundle bundle, n55 n55Var, o55 o55Var) {
        super(44, qg4Var, n55Var, o55Var, context, looper);
        this.F = true;
        this.G = qg4Var;
        this.H = bundle;
        this.I = (Integer) qg4Var.h;
    }

    public final void B(oed oedVar) {
        GoogleSignInAccount googleSignInAccount;
        try {
            this.G.getClass();
            Account account = new Account("<<default account>>", "com.google");
            if ("<<default account>>".equals(account.name)) {
                googleSignInAccount = idb.a(this.h).b();
            } else {
                googleSignInAccount = null;
            }
            Integer num = this.I;
            f5f.h(num);
            ygd ygdVar = new ygd(2, account, num.intValue(), googleSignInAccount);
            ggd ggdVar = (ggd) k();
            lgd lgdVar = new lgd(1, ygdVar);
            Parcel c = ggdVar.c();
            tfd.b(c, lgdVar);
            tfd.c(c, oedVar);
            ggdVar.d(c, 12);
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                oedVar.U(new rgd(1, new av2(8, null, null), null));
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
        if (queryLocalInterface instanceof ggd) {
            return (ggd) queryLocalInterface;
        }
        return new tcd(iBinder, "com.google.android.gms.signin.internal.ISignInService", (byte) 1);
    }

    @Override
    public final Bundle h() {
        qg4 qg4Var = this.G;
        boolean equals = this.h.getPackageName().equals((String) qg4Var.a);
        Bundle bundle = this.H;
        if (!equals) {
            bundle.putString("com.google.android.gms.signin.internal.realClientPackageName", (String) qg4Var.a);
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
