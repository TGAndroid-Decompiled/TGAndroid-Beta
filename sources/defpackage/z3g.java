package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class z3g implements IInterface {
    public final IBinder a;

    public z3g(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
