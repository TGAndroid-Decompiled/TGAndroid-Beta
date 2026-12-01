package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class xad implements bbd, IInterface {
    public final IBinder a;

    public xad(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
