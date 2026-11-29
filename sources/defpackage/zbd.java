package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class zbd extends w15 {
    public final ybd F;

    public zbd(Context context, Looper looper, q0c q0cVar, ybd ybdVar, c25 c25Var, d25 d25Var) {
        super(68, c25Var, d25Var, q0cVar, context, looper);
        ybdVar = ybdVar == null ? ybd.c : ybdVar;
        nmb nmbVar = new nmb((byte) 9, false);
        nmbVar.b = Boolean.FALSE;
        ybd ybdVar2 = ybd.c;
        ybdVar.getClass();
        nmbVar.b = Boolean.valueOf(ybdVar.a);
        nmbVar.c = ybdVar.b;
        nmbVar.c = tbd.a();
        this.F = new ybd(nmbVar);
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        if (queryLocalInterface instanceof bcd) {
            return (bcd) queryLocalInterface;
        }
        return new e7d(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", (byte) 2);
    }

    @Override
    public final Bundle h() {
        ybd ybdVar = this.F;
        ybdVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", ybdVar.a);
        bundle.putString("log_session_id", ybdVar.b);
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
