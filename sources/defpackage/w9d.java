package defpackage;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
public abstract class w9d {
    public static final y9d a;

    static {
        y9d bm2Var;
        try {
            bm2Var = new fv8((WebViewProviderFactoryBoundaryInterface) yz0.a(WebViewProviderFactoryBoundaryInterface.class, xdf.a()), (byte) 27);
        } catch (ClassNotFoundException unused) {
            bm2Var = new bm2((byte) 2);
        } catch (IllegalAccessException e) {
            e = e;
            irb.c(e);
            return;
        } catch (NoSuchMethodException e2) {
            e = e2;
            irb.c(e);
            return;
        } catch (InvocationTargetException e3) {
            e = e3;
            irb.c(e);
            return;
        }
        a = bm2Var;
    }
}
