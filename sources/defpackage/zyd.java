package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class zyd extends omd implements j4e {
    public static j4e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof j4e) {
            return (j4e) queryLocalInterface;
        }
        return new rsd(iBinder);
    }
}
