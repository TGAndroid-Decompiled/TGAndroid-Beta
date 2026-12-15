package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class zid extends y55 {
    public final nub F;

    public zid(Context context, Looper looper, gh4 gh4Var, nub nubVar, f65 f65Var, g65 g65Var) {
        super(270, gh4Var, f65Var, g65Var, context, looper);
        this.F = nubVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof qid) {
            return (qid) queryLocalInterface;
        }
        return new ued(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final xb4[] f() {
        return std.c;
    }

    @Override
    public final Bundle h() {
        nub nubVar = this.F;
        nubVar.getClass();
        Bundle bundle = new Bundle();
        String str = nubVar.a;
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
