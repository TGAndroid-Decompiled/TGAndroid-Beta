package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class zxd extends old implements j3e {
    public static j3e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof j3e) {
            return (j3e) queryLocalInterface;
        }
        return new rrd(iBinder);
    }
}
