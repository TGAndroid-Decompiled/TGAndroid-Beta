package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class wad extends a15 {
    public final ymb F;

    public wad(Context context, Looper looper, f0c f0cVar, ymb ymbVar, h15 h15Var, i15 i15Var) {
        super(270, h15Var, i15Var, f0cVar, context, looper);
        this.F = ymbVar;
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        if (queryLocalInterface instanceof oad) {
            return (oad) queryLocalInterface;
        }
        return new s6d(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", (byte) 1);
    }

    @Override
    public final j94[] f() {
        return jld.c;
    }

    @Override
    public final Bundle h() {
        ymb ymbVar = this.F;
        ymbVar.getClass();
        Bundle bundle = new Bundle();
        String str = ymbVar.a;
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
