package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class w2e extends b65 {
    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cloudmessaging.internal.ICloudMessagingService");
        if (queryLocalInterface instanceof x8e) {
            return (x8e) queryLocalInterface;
        }
        return new x8e(iBinder);
    }

    @Override
    public final yb4[] f() {
        return b0e.b;
    }

    @Override
    public final int i() {
        return 261200000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.cloudmessaging.internal.ICloudMessagingService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.cloudmessaging.service.START";
    }

    @Override
    public final boolean x() {
        return true;
    }
}
