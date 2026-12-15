package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class wkf extends z55 {
    @Override
    public final IInterface b(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.cast.internal.ICastService");
        if (queryLocalInterface instanceof ind) {
            return (ind) queryLocalInterface;
        }
        return new wed(iBinder, "com.google.android.gms.cast.internal.ICastService", (byte) 3);
    }

    @Override
    public final yb4[] f() {
        return fud.e;
    }

    @Override
    public final int i() {
        return 12451000;
    }

    @Override
    public final String l() {
        return "com.google.android.gms.cast.internal.ICastService";
    }

    @Override
    public final String n() {
        return "com.google.android.gms.cast.service.BIND_CAST_DEVICE_CONTROLLER_SERVICE";
    }

    @Override
    public final boolean x() {
        return true;
    }
}
