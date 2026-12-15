package defpackage;

import android.content.res.Configuration;
import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;
public abstract class xee {
    public static hi6 a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new hi6(new ki6(ui0.j(configuration)));
        }
        return hi6.a(configuration.locale);
    }

    public static uce b() {
        String str;
        ClassLoader classLoader = xee.class.getClassLoader();
        if (!uce.class.equals(uce.class)) {
            if (!uce.class.getPackage().equals(xee.class.getPackage())) {
                ei6.j(uce.class.getName());
                return null;
            }
            str = uce.class.getPackage().getName() + ".BlazeGenerated" + uce.class.getSimpleName() + "Loader";
        } else {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        }
        try {
            try {
                try {
                    zu2.t(Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
                    throw null;
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException(e);
                } catch (InstantiationException e2) {
                    throw new IllegalStateException(e2);
                }
            } catch (NoSuchMethodException e3) {
                throw new IllegalStateException(e3);
            } catch (InvocationTargetException e4) {
                throw new IllegalStateException(e4);
            }
        } catch (ClassNotFoundException unused) {
            try {
                ArrayList arrayList = new ArrayList();
                for (Object obj : Arrays.asList(new xee[0])) {
                    try {
                        if (obj == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                        break;
                    } catch (ServiceConfigurationError e5) {
                        Logger.getLogger(jbe.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(uce.class.getSimpleName()), (Throwable) e5);
                    }
                }
                if (arrayList.size() == 1) {
                    return (uce) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (uce) uce.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e6) {
                    gja.l(e6);
                    return null;
                } catch (NoSuchMethodException e7) {
                    gja.l(e7);
                    return null;
                } catch (InvocationTargetException e8) {
                    gja.l(e8);
                    return null;
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }
}
