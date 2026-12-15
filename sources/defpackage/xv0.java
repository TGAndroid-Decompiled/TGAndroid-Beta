package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
public final class xv0 implements nv7, ov7 {
    public final byte a;
    public final Object b;
    public final Object c;

    public xv0(rv7 rv7Var, nv7 nv7Var) {
        this.a = (byte) 2;
        this.b = new o9d(rv7Var, this);
        this.c = new WeakReference(nv7Var);
    }

    @Override
    public final void a() {
        ((o9d) this.b).a();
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
                        rv7.e().n(this, 312);
                        zw0 zw0Var = (zw0) obj2;
                        if (iArr[0] == 0) {
                            Activity activity = zw0Var.a0;
                            if (activity != null) {
                                zw0Var.h0 = zb1.k0(activity, 3, new xi9(zw0Var));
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
                    ((de) obj).dismiss();
                    rv7.e().n(this, i);
                    bm.g3(new wb5(this, (byte) 23), 100L);
                    return;
                }
                return;
            default:
                nv7 nv7Var = (nv7) ((WeakReference) obj2).get();
                if (nv7Var != null) {
                    nv7Var.didReceivedNotification(i, i2, objArr);
                    return;
                }
                bg4.d("MEMORY_LEAK observer " + i + " with destroyed WeakReference");
                a();
                return;
        }
    }

    public xv0(nv7 nv7Var, Object obj, byte b) {
        this.a = b;
        this.c = nv7Var;
        this.b = obj;
    }
}
