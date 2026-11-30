package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
public final class ycd extends v15 {
    public final Bundle F;

    public ycd(ie4 ie4Var, b25 b25Var, c25 c25Var, Context context, Looper looper) {
        super(212, ie4Var, b25Var, c25Var, context, looper);
        this.F = new Bundle();
    }

    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.identity.internal.ISignInService");
        if (queryLocalInterface instanceof sdd) {
            return (sdd) queryLocalInterface;
        }
        return new k8d(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService", (byte) 2);
    }

    @Override
    public final l94[] f() {
        return knd.b;
    }

    @Override
    public final Bundle h() {
        return this.F;
    }

    @Override
    public final int i() {
        return 17895000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.auth.api.identity.internal.ISignInService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.auth.api.identity.service.signin.START";
    }

    @Override
    public final boolean p() {
        return true;
    }

    @Override
    public final boolean x() {
        return true;
    }
}
