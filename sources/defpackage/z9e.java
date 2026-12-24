package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class z9e implements sle, IInterface {
    public final IBinder a;

    public z9e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
