package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;
public abstract class wcg {
    public static final zl6 a = new zl6("CastDynamiteModule", null);

    public static pdg a(Context context, cf1 cf1Var, oig oigVar, HashMap hashMap) {
        pdg i5gVar;
        rdg b = b(context);
        u08 u08Var = new u08(context.getApplicationContext());
        Parcel R = b.R();
        jmg.d(R, u08Var);
        jmg.c(R, cf1Var);
        jmg.d(R, oigVar);
        R.writeMap(hashMap);
        Parcel T = b.T(R, 1);
        IBinder readStrongBinder = T.readStrongBinder();
        int i = ldg.b;
        if (readStrongBinder == null) {
            i5gVar = 0;
        } else {
            IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            if (queryLocalInterface instanceof pdg) {
                i5gVar = (pdg) queryLocalInterface;
            } else {
                i5gVar = new i5g(readStrongBinder, "com.google.android.gms.cast.framework.ICastContext", (byte) 3);
            }
        }
        T.recycle();
        return i5gVar;
    }

    public static rdg b(Context context) {
        try {
            IBinder b = lw3.c(context, lw3.b, "com.google.android.gms.cast.framework.dynamite").b("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (b == null) {
                return null;
            }
            IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            if (queryLocalInterface instanceof rdg) {
                return (rdg) queryLocalInterface;
            }
            return new i5g(b, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", (byte) 3);
        } catch (iw3 e) {
            throw new Exception(e);
        }
    }
}
