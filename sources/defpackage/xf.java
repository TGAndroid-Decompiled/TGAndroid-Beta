package defpackage;

import android.app.Activity;
import android.content.DialogInterface;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class xf implements DialogInterface.OnDismissListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public xf(Object obj, Object obj2, Object obj3, byte b) {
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
                bm.x1((ck) obj3);
                if (eVar != null) {
                    bm.Z2(activity, eVar.getClassGuid());
                    return;
                }
                return;
            case 1:
                ((cqc) obj3).a(Integer.valueOf(((vi) obj).getValue() + (((ti) obj2).getValue() * 60)));
                return;
            case 2:
                e eVar2 = (e) obj2;
                Activity activity2 = (Activity) obj;
                bm.x1((b00) obj3);
                if (eVar2 != null) {
                    bm.Z2(activity2, eVar2.getClassGuid());
                    return;
                }
                return;
            case 3:
                as0 as0Var = (as0) obj3;
                boolean[] zArr = (boolean[]) obj2;
                dv0 dv0Var = (dv0) obj;
                as0Var.getClass();
                if (!zArr[0]) {
                    as0Var.d = true;
                    as0Var.e = false;
                    as0Var.j();
                    Iterator it = as0Var.f.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    zArr[0] = true;
                    dv0Var.a(Boolean.TRUE, Boolean.FALSE);
                    return;
                }
                return;
            case 4:
                vw0 vw0Var = (vw0) obj3;
                sw0 sw0Var = (sw0) obj;
                if (!((AtomicBoolean) obj2).get()) {
                    vw0Var.u(sw0Var, "popup_closed", new JSONObject());
                }
                vw0Var.d0 = null;
                vw0Var.f0 = System.currentTimeMillis();
                return;
            case 5:
                int i = ChatActivityEnterView.V7;
                ((oc) obj2).Q.remove((b02) obj);
                ((ChatActivityEnterView) obj3).M0 = null;
                return;
            case 6:
                bp6 bp6Var = (bp6) obj3;
                boolean[] zArr2 = (boolean[]) obj;
                if (bp6Var.f0 == ((de) obj2)) {
                    bp6Var.f0 = null;
                }
                if (!zArr2[0] && bp6Var.o()) {
                    bp6Var.t(false);
                    return;
                }
                return;
            default:
                boolean[] zArr3 = (boolean[]) obj2;
                cqc cqcVar = (cqc) obj;
                if (!((boolean[]) obj3)[0] && !zArr3[0]) {
                    zArr3[0] = true;
                    cqcVar.a("USER_DECLINED");
                    return;
                }
                return;
        }
    }
}
