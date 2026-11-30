package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class wod implements o0e, IInterface {
    public final IBinder a;

    public wod(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
