package defpackage;

import android.app.Activity;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class yd7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public yd7(h68 h68Var, TLObject tLObject, String str, duc ducVar, a01 a01Var, jxb jxbVar, nw3 nw3Var) {
        this.a = (byte) 15;
        this.b = h68Var;
        this.f = tLObject;
        this.h = str;
        this.c = ducVar;
        this.e = a01Var;
        this.d = jxbVar;
        this.n = nw3Var;
    }

    private final void a() {
        l0b l0bVar = (l0b) this.b;
        List list = (List) this.f;
        ly4 ly4Var = (ly4) this.h;
        n7c n7cVar = (n7c) this.c;
        ayc aycVar = (ayc) this.d;
        zj0 zj0Var = (zj0) this.e;
        Activity activity = (Activity) this.n;
        if (list.isEmpty()) {
            pm.h3(new aza(ly4Var, (byte) 0));
            return;
        }
        zt8 zt8Var = (zt8) list.get(0);
        wt8 a = zt8Var.a();
        if (a == null) {
            pm.h3(new aza(ly4Var, (byte) 1));
            return;
        }
        n7cVar.currency = a.c;
        n7cVar.amount = (long) (Math.pow(10.0d, wj0.h().g(aycVar.currency)) * (a.b / 1000000.0d));
        ?? tLMethod = new TLMethod();
        tLMethod.purpose = n7cVar;
        ConnectionsManager.getInstance(l0bVar.a).sendRequest(tLMethod, new bp0(zt8Var, zj0Var, (rjf) ly4Var, activity, (h7c) n7cVar, list, (byte) 6));
    }

    private final void b() {
        String str;
        l0b l0bVar = (l0b) this.b;
        TLObject tLObject = (TLObject) this.f;
        z77 z77Var = (z77) this.h;
        g2c g2cVar = (g2c) this.c;
        yjf yjfVar = (yjf) this.e;
        j41 j41Var = (j41) this.n;
        jxb jxbVar = (jxb) this.d;
        if (tLObject instanceof kqd) {
            l0bVar.Y(z77Var, g2cVar, (kqd) tLObject, yjfVar);
            return;
        }
        yjfVar.a(Boolean.FALSE);
        if (jxbVar != null) {
            str = jxbVar.text;
        } else {
            str = "FAILED_GETTING_FORM";
        }
        j41Var.Q(2131624012, 36, rf6.a0(null, null, 2131743291, str)).j();
    }

    private final void c() {
        e3b e3bVar = (e3b) this.b;
        tc6[] tc6VarArr = (tc6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        q99 q99Var = (q99) this.e;
        n99 n99Var = (n99) this.n;
        if (e3bVar.m1) {
            tc6 tc6Var = tc6VarArr[0];
            if (tc6Var == null) {
                tc6Var = e3bVar.I1.c(e3bVar.J1);
                tc6VarArr[0] = tc6Var;
            }
            if (tc6Var != null) {
                tc6Var.setDrawStar(false);
                tc6Var.getLocationInWindow(iArr);
                TextView textView = tc6Var.I;
                fn2[] fn2VarArr = tc6Var.K;
                if (fn2VarArr[0] != null && textView.getLayout() != null) {
                    float x = textView.getX() + textView.getPaddingLeft() + fn2VarArr[0].r;
                    float y = textView.getY() + textView.getPaddingTop();
                    fn2 fn2Var = fn2VarArr[0];
                    float f = y + fn2Var.s;
                    rectF.set(x, f, fn2Var.c.getBounds().width() + x, fn2VarArr[0].c.getBounds().height() + f);
                }
                rectF.offset(iArr[0], iArr[1]);
                return;
            }
            return;
        }
        view.getLocationInWindow(iArr);
        rectF.set(pm.M(4.0f) + iArr[0] + q99Var.b + n99Var.w, ((n99Var.A - pm.M(22.0f)) / 2.0f) + iArr[1] + q99Var.c + n99Var.x, pm.M(26.0f) + iArr[0] + q99Var.b + n99Var.w, ((pm.M(22.0f) + n99Var.A) / 2.0f) + iArr[1] + q99Var.c + n99Var.x);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd7.run():void");
    }

    public yd7(wu1 wu1Var, jxb jxbVar, TLObject tLObject, TLObject tLObject2, bn1 bn1Var, String str, tq1 tq1Var) {
        this.a = (byte) 6;
        this.b = wu1Var;
        this.d = jxbVar;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = bn1Var;
        this.e = str;
        this.n = tq1Var;
    }

    public yd7(iu1 iu1Var, bf bfVar, TLObject tLObject, HashSet hashSet, e2c e2cVar, z77 z77Var, jxb jxbVar) {
        this.a = (byte) 7;
        this.b = iu1Var;
        this.c = bfVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = e2cVar;
        this.n = z77Var;
        this.d = jxbVar;
    }

    public yd7(l0b l0bVar, TLObject tLObject, z77 z77Var, g2c g2cVar, yjf yjfVar, j41 j41Var, jxb jxbVar) {
        this.a = (byte) 18;
        this.b = l0bVar;
        this.f = tLObject;
        this.h = z77Var;
        this.c = g2cVar;
        this.e = yjfVar;
        this.n = j41Var;
        this.d = jxbVar;
    }

    public yd7(jxb jxbVar, yjf yjfVar, TLObject tLObject, gg7 gg7Var, k2c k2cVar, e eVar, yjf yjfVar2, byte b) {
        this.a = b;
        this.d = jxbVar;
        this.f = yjfVar;
        this.h = tLObject;
        this.b = gg7Var;
        this.c = k2cVar;
        this.e = eVar;
        this.n = yjfVar2;
    }

    public yd7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public yd7(LaunchActivity launchActivity, bf bfVar, jxb jxbVar, String str, Bundle bundle, TLObject tLObject, eyd eydVar) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = bfVar;
        this.d = jxbVar;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = eydVar;
    }
}
