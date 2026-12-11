package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
public final class xv0 implements nu7, ou7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public xv0(ru7 ru7Var, nu7 nu7Var) {
        this.a = (byte) 2;
        this.b = new k7d(ru7Var, this);
        this.c = new WeakReference(nu7Var);
    }

    @Override
    public final void a() {
        ((k7d) this.b).a();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = this.a;
        Object obj = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                if (i == 312) {
                    int intValue = ((Integer) objArr[0]).intValue();
                    int[] iArr = (int[]) objArr[2];
                    if (intValue == 5000) {
                        ru7.e().n(this, 312);
                        zw0 zw0Var = (zw0) obj2;
                        if (iArr[0] == 0) {
                            Activity activity = zw0Var.a0;
                            if (activity != null) {
                                zw0Var.h0 = wb1.k0(activity, 3, new no6(zw0Var));
                                return;
                            }
                            return;
                        }
                        zw0Var.u((ww0) obj, "scan_qr_popup_closed", new JSONObject());
                        return;
                    }
                    return;
                }
                return;
            case 1:
                if (i == 280) {
                    ((ce) obj).dismiss();
                    ru7.e().n(this, i);
                    am.g3(new cb5(this, (byte) 22), 100L);
                    return;
                }
                return;
            default:
                nu7 nu7Var = (nu7) ((WeakReference) obj2).get();
                if (nu7Var != null) {
                    nu7Var.didReceivedNotification(i, i2, objArr);
                    return;
                }
                lf4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                a();
                return;
        }
    }

    public xv0(nu7 nu7Var, Object obj, byte b) {
        this.a = b;
        this.c = nu7Var;
        this.b = obj;
    }
}
