package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class zn6 {
    public static boolean a = false;
    public static int b = 1;
    public static final gpf c = new gpf((byte) 16);

    public static synchronized int a(Context context) {
        String str;
        synchronized (zn6.class) {
            t1f.i(context, "Context is null");
            Log.d("zn6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                n3e a2 = fbf.a(context);
                try {
                    pld Z = a2.Z();
                    t1f.h(Z);
                    r0e.a = Z;
                    ure b0 = a2.b0();
                    if (tyd.a == null) {
                        t1f.i(b0, "delegate must not be null");
                        tyd.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        fv7 fv7Var = new fv7(context);
                        Parcel R = a2.R();
                        yqd.c(R, fv7Var);
                        R.writeInt(0);
                        a2.V(R, 10);
                    } catch (RemoteException e) {
                        Log.e("zn6", "Failed to retrieve renderer type or log initialization.", e);
                    }
                    int i = b;
                    if (i != 1) {
                        if (i != 2) {
                            str = "null";
                        } else {
                            str = "LATEST";
                        }
                    } else {
                        str = "LEGACY";
                    }
                    Log.d("zn6", "loadedRenderer: ".concat(str));
                    return 0;
                } catch (RemoteException e2) {
                    throw new RuntimeException(e2);
                }
            } catch (q35 e3) {
                return e3.a;
            }
        }
    }
}
