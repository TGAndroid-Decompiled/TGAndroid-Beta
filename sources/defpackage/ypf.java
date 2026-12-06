package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class ypf implements IInterface {
    public final IBinder a;

    public ypf(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
