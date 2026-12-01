package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
public abstract class zn6 {
    public static boolean a = false;
    public static int b = 1;
    public static final kpf c = new kpf((byte) 16);

    public static synchronized int a(Context context) {
        String str;
        synchronized (zn6.class) {
            x1f.i(context, "Context is null");
            Log.d("zn6", "preferredRenderer: null");
            if (a) {
                return 0;
            }
            try {
                r3e a2 = jbf.a(context);
                try {
                    tld Z = a2.Z();
                    x1f.h(Z);
                    v0e.a = Z;
                    yre b0 = a2.b0();
                    if (xyd.a == null) {
                        x1f.i(b0, "delegate must not be null");
                        xyd.a = b0;
                    }
                    a = true;
                    try {
                        Parcel Q = a2.Q(a2.R(), 9);
                        int readInt = Q.readInt();
                        Q.recycle();
                        if (readInt == 2) {
                            b = 2;
                        }
                        jv7 jv7Var = new jv7(context);
                        Parcel R = a2.R();
                        crd.c(R, jv7Var);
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
