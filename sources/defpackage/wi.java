package defpackage;

import android.app.Activity;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
public final class wi implements te, f39, vj0 {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public wi(wj0 wj0Var, Activity activity, l5 l5Var, h7c h7cVar, List list, ctg ctgVar) {
        this.a = (byte) 1;
        this.c = wj0Var;
        this.d = activity;
        this.b = l5Var;
        this.e = h7cVar;
        this.f = list;
        this.h = ctgVar;
    }

    @Override
    public final void a(defpackage.zj0 r14, java.util.List r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi.a(zj0, java.util.List):void");
    }

    @Override
    public final void d(zj0 zj0Var, List list) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        switch (b) {
            case 2:
                l7c l7cVar = (l7c) obj6;
                wt8 a = ((zt8) list.get(0)).a();
                l7cVar.currency = a.c;
                l7cVar.amount = (long) (Math.pow(10.0d, wj0.h().g(((qpc) obj5).currency)) * (a.b / 1000000.0d));
                ?? tLMethod = new TLMethod();
                tLMethod.purpose = l7cVar;
                ((ConnectionsManager) obj4).sendRequest(tLMethod, new bp0((kp0) obj3, list, zj0Var, (kp0) obj2, (e) obj, l7cVar, (byte) 0));
                return;
            default:
                k7c k7cVar = (k7c) obj6;
                wt8 a2 = ((zt8) list.get(0)).a();
                k7cVar.currency = a2.c;
                k7cVar.amount = (long) (Math.pow(10.0d, wj0.h().g(((qpc) obj5).currency)) * (a2.b / 1000000.0d));
                ?? tLMethod2 = new TLMethod();
                tLMethod2.purpose = k7cVar;
                ((ConnectionsManager) obj4).sendRequest(tLMethod2, new bp0((yjf) obj3, list, zj0Var, (yjf) obj2, (e) obj, k7cVar, (byte) 1));
                return;
        }
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.b;
        Object obj6 = this.c;
        switch (b) {
            case 0:
                s8d s8dVar = (s8d) obj6;
                l5 l5Var = (l5) obj5;
                wu1 wu1Var = (wu1) obj4;
                iqb iqbVar = (iqb) obj3;
                z77 z77Var = (z77) obj2;
                bh2[] bh2VarArr = (bh2[]) obj;
                if (s8dVar != null) {
                    wi7 c0 = wi7.c0(l5Var.a);
                    c0.a.b(new zg7(c0, wu1Var.a(), s8dVar.id, (byte) 3));
                } else {
                    wi7 c02 = wi7.c0(l5Var.a);
                    c02.a.b(new zg7(c02, wu1Var.a(), -iqbVar.id, (byte) 3));
                }
                ?? tLMethod = new TLMethod();
                tLMethod.msg_id = z77Var.j1();
                tLMethod.delete_message = true;
                tLMethod.delete_history = true;
                if (bh2VarArr[0].b()) {
                    tLMethod.report_spam = true;
                    if (wu1Var.getParentActivity() != null) {
                        wu1Var.o6();
                        UndoView undoView = wu1Var.R3;
                        if (undoView != null) {
                            undoView.j(74, 0L, null);
                        }
                    }
                }
                ConnectionsManager.getInstance(l5Var.a).sendRequest(tLMethod, new hg(l5Var, (byte) 0));
                return;
            default:
                uv5 uv5Var = (uv5) obj6;
                x68 x68Var = (x68) uv5Var.b;
                x68Var.c0[0].setText((String) obj5);
                x68Var.c0[1].setText((String) obj4);
                x68Var.c0[2].setText((String) obj3);
                x68Var.Y1(true, true);
                uv5Var.c((sr7) obj2, (nw3) obj);
                return;
        }
    }

    public wi(s8d s8dVar, l5 l5Var, wu1 wu1Var, iqb iqbVar, z77 z77Var, bh2[] bh2VarArr, wue wueVar) {
        this.a = (byte) 0;
        this.c = s8dVar;
        this.b = l5Var;
        this.d = wu1Var;
        this.e = iqbVar;
        this.f = z77Var;
        this.h = bh2VarArr;
    }

    public wi(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
        this.h = obj6;
    }
}
