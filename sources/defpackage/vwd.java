package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class vwd extends yb5 {
    public final uwd F;

    public vwd(Context context, Looper looper, am4 am4Var, uwd uwdVar, ec5 ec5Var, fc5 fc5Var) {
        super(68, am4Var, ec5Var, fc5Var, context, looper);
        uwdVar = uwdVar == null ? uwd.c : uwdVar;
        s8b s8bVar = new s8b((byte) 14, false);
        s8bVar.b = Boolean.FALSE;
        uwd uwdVar2 = uwd.c;
        uwdVar.getClass();
        s8bVar.b = Boolean.valueOf(uwdVar.a);
        s8bVar.c = uwdVar.b;
        s8bVar.c = pwd.a();
        this.F = new uwd(s8bVar);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof xwd) {
            return (xwd) queryLocalInterface;
        }
        return new yrd(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        uwd uwdVar = this.F;
        uwdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", uwdVar.a);
        bundle.putString("log_session_id", uwdVar.b);
        return bundle;
    }

    @Override
    public final int i() {
        return 12800000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
