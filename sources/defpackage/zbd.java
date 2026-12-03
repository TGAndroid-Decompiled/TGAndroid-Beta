package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class zbd implements dcd, IInterface {
    public final IBinder a;

    public zbd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
