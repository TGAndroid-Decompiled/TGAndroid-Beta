package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class x2e extends nqd implements i8e {
    public static i8e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof i8e) {
            return (i8e) queryLocalInterface;
        }
        return new pwd(iBinder);
    }
}
