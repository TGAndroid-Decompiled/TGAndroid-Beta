package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class vud extends vb5 {
    public final l3c F;

    public vud(Context context, Looper looper, yl4 yl4Var, l3c l3cVar, bc5 bc5Var, cc5 cc5Var) {
        super(270, yl4Var, bc5Var, cc5Var, context, looper);
        this.F = l3cVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof lud) {
            return (lud) queryLocalInterface;
        }
        return new pqd(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final ng4[] f() {
        return m5e.c;
    }

    @Override
    public final Bundle h() {
        l3c l3cVar = this.F;
        l3cVar.getClass();
        Bundle bundle = new Bundle();
        String str = l3cVar.a;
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
