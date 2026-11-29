package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
public abstract class wy2 {
    public static final Collection a;

    static {
        try {
            Iterator it = Arrays.asList(new el()).iterator();
            it.getClass();
            a = dba.a(new qu2(new eba(it, (byte) 1)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
