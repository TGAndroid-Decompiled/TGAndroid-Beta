package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public final class xqd implements brd, IInterface {
    public final IBinder a;

    public xqd(IBinder iBinder) {
        this.a = iBinder;
    }

    @Override
    public final IBinder asBinder() {
        return this.a;
    }
}
