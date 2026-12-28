package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class wwf {
    public static final ywf a;

    static {
        ywf dm5Var;
        try {
            dm5Var = new x6b((WebViewProviderFactoryBoundaryInterface) f01.a(WebViewProviderFactoryBoundaryInterface.class, o2i.a()), (byte) 10);
        } catch (ClassNotFoundException unused) {
            dm5Var = new dm5((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            wte.l(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            wte.l(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            wte.l(e);
            return;
        }
        a = dm5Var;
    }
}
