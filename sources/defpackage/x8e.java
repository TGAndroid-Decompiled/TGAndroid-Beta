package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class x8e implements IInterface {
    public final IBinder a;

    public x8e(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
