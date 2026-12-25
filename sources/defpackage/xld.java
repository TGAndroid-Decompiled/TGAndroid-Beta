package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class xld {
    public static final zld a;

    static {
        ef9 ef9Var;
        try {
            ef9Var = new ef9((WebViewProviderFactoryBoundaryInterface) l11.a(WebViewProviderFactoryBoundaryInterface.class, oqf.a()), (byte) 26);
        } catch (ClassNotFoundException unused) {
            ef9Var = new Object();
        } catch (IllegalAccessException e) {
            e = e;
            qac.k(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            qac.k(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            qac.k(e);
            return;
        }
        a = ef9Var;
    }
}
