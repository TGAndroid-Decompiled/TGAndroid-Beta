package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class yf implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public yf(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void onDismiss(DialogInterface dialogInterface) {
        byte b = this.a;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                e eVar = (e) obj2;
                Activity activity = (Activity) obj;
                cm.w1((dk) obj3);
                if (eVar != null) {
                    cm.Y2(activity, eVar.getClassGuid());
                    return;
                }
                return;
            case 1:
                ((yvc) obj3).a(Integer.valueOf(((wi) obj).getValue() + (((ui) obj2).getValue() * 60)));
                return;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                cm.w1((g00) obj3);
                if (eVar2 != null) {
                    cm.Y2(activity2, eVar2.getClassGuid());
                    return;
                }
                return;
            case 3:
                ss0 ss0Var = (ss0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                vv0 vv0Var = (vv0) obj;
                ss0Var.getClass();
                if (!zArr[0]) {
                    ss0Var.d = true;
                    ss0Var.e = false;
                    ss0Var.j();
                    Iterator it = ss0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    vv0Var.a(Boolean.TRUE, Boolean.FALSE);
                    return;
                }
                return;
            case 4:
                nx0 nx0Var = (nx0) obj3;
                kx0 kx0Var = (kx0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    nx0Var.u(kx0Var, "popup_closed", new JSONObject());
                }
                nx0Var.g0 = null;
                nx0Var.i0 = System.currentTimeMillis();
                return;
            case 5:
                float f = ChatActivityEnterView.j9;
                ((oc) obj2).Q.remove((j12) obj);
                ((ChatActivityEnterView) obj3).P0 = null;
                return;
            case 6:
                tt6 tt6Var = (tt6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (tt6Var.g0 == ((ee) obj2)) {
                    tt6Var.g0 = null;
                }
                if (!zArr2[0] && tt6Var.o()) {
                    tt6Var.t(false);
                    return;
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                yvc yvcVar = (yvc) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    yvcVar.a("USER_DECLINED");
                    return;
                }
                return;
        }
    }
}
