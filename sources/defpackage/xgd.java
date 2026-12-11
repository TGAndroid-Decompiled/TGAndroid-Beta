package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class xgd extends h55 {
    public final ssb F;

    public xgd(Context context, Looper looper, qg4 qg4Var, ssb ssbVar, n55 n55Var, o55 o55Var) {
        super(270, qg4Var, n55Var, o55Var, context, looper);
        this.F = ssbVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof pgd) {
            return (pgd) queryLocalInterface;
        }
        return new tcd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final hb4[] f() {
        return rrd.c;
    }

    @Override
    public final Bundle h() {
        ssb ssbVar = this.F;
        ssbVar.getClass();
        Bundle bundle = new Bundle();
        String str = ssbVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override
    public final int i() {
        return 203400000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override
    public final boolean p() {
        return true;
    }
}
