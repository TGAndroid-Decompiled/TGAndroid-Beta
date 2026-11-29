package defpackage;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
public abstract class zk6 {
    public static final eg5 a;

    static {
        Object obj;
        int i = ckb.a;
        try {
            System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
        }
        try {
            Iterator it = Arrays.asList(new Object()).iterator();
            it.getClass();
            Iterator it2 = dba.a(new qu2(new eba(it, (byte) 1))).iterator();
            if (!it2.hasNext()) {
                obj = null;
            } else {
                Object next = it2.next();
                if (it2.hasNext()) {
                    ((dl) next).getClass();
                    do {
                        ((dl) it2.next()).getClass();
                    } while (it2.hasNext());
                    obj = next;
                } else {
                    obj = next;
                }
            }
            if (((dl) obj) != null) {
                Looper mainLooper = Looper.getMainLooper();
                if (mainLooper != null) {
                    a = new eg5(fg5.a(mainLooper), false);
                    return;
                } else {
                    okb.g("The main looper is not available");
                    return;
                }
            }
            okb.g("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
