package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class yee extends o2e implements jke {
    public static jke asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof jke) {
            return (jke) queryLocalInterface;
        }
        return new q8e(iBinder);
    }
}
