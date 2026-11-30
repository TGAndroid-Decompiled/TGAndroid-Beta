package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class wwd extends lkd implements h2e {
    public static h2e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof h2e) {
            return (h2e) queryLocalInterface;
        }
        return new oqd(iBinder);
    }
}
