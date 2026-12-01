package defpackage;

import android.os.IBinder;
import android.os.IInterface;
public abstract class wxd extends lld implements g3e {
    public static g3e asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.flags.IFlagProvider");
        if (queryLocalInterface instanceof g3e) {
            return (g3e) queryLocalInterface;
        }
        return new ord(iBinder);
    }
}
