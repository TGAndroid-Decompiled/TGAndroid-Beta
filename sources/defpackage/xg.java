package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xg implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public xg(Object obj, Object obj2, Object obj3, byte b) {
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
                an.x1((cl) obj3);
                if (eVar != null) {
                    an.a3(activity, eVar.getClassGuid());
                    return;
                }
                return;
            case 1:
                ((qhe) obj3).a(Integer.valueOf(((vj) obj).getValue() + (((tj) obj2).getValue() * 60)));
                return;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                an.x1((e10) obj3);
                if (eVar2 != null) {
                    an.a3(activity2, eVar2.getClassGuid());
                    return;
                }
                return;
            case 3:
                nt0 nt0Var = (nt0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                pw0 pw0Var = (pw0) obj;
                nt0Var.getClass();
                if (!zArr[0]) {
                    nt0Var.d = true;
                    nt0Var.e = false;
                    nt0Var.j();
                    Iterator it = nt0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    pw0Var.a(Boolean.TRUE, Boolean.FALSE);
                    return;
                }
                return;
            case 4:
                hy0 hy0Var = (hy0) obj3;
                ey0 ey0Var = (ey0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    hy0Var.u(ey0Var, "popup_closed", new JSONObject());
                }
                hy0Var.g0 = null;
                hy0Var.i0 = System.currentTimeMillis();
                return;
            case 5:
                float f = ChatActivityEnterView.s9;
                ((qd) obj2).Q.remove((z12) obj);
                ((ChatActivityEnterView) obj3).P0 = null;
                return;
            case 6:
                wu6 wu6Var = (wu6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (wu6Var.i0 == ((df) obj2)) {
                    wu6Var.i0 = null;
                }
                if (!zArr2[0] && wu6Var.o()) {
                    wu6Var.t(false);
                    return;
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                qhe qheVar = (qhe) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    qheVar.a("USER_DECLINED");
                    return;
                }
                return;
        }
    }
}
