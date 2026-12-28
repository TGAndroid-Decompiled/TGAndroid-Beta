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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class xg7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;

    public xg7(c98 c98Var, TLObject tLObject, String str, cnc cncVar, l01 l01Var, TLRPC.TL_error tL_error, jf4 jf4Var) {
        this.a = (byte) 15;
        this.b = c98Var;
        this.f = tLObject;
        this.h = str;
        this.c = cncVar;
        this.e = l01Var;
        this.d = tL_error;
        this.n = jf4Var;
    }

    private final void a() {
        o5b o5bVar = (o5b) this.b;
        List list = (List) this.f;
        a15 a15Var = (a15) this.h;
        s8c s8cVar = (s8c) this.c;
        lqc lqcVar = (lqc) this.d;
        fk0 fk0Var = (fk0) this.e;
        Activity activity = (Activity) this.n;
        if (list.isEmpty()) {
            nm.h3(new f4b(a15Var, (byte) 0));
            return;
        }
        ix8 ix8Var = (ix8) list.get(0);
        fx8 a = ix8Var.a();
        if (a == null) {
            nm.h3(new f4b(a15Var, (byte) 1));
            return;
        }
        s8cVar.currency = a.c;
        s8cVar.amount = (long) (Math.pow(10.0d, ck0.h().g(lqcVar.currency)) * (a.b / 1000000.0d));
        ?? tLMethod = new TLMethod();
        tLMethod.purpose = s8cVar;
        ConnectionsManager.getInstance(o5bVar.a).sendRequest(tLMethod, new ip0(ix8Var, fk0Var, (w7f) a15Var, activity, (m8c) s8cVar, list, (byte) 6));
    }

    private final void b() {
        String str;
        o5b o5bVar = (o5b) this.b;
        TLObject tLObject = (TLObject) this.f;
        xa7 xa7Var = (xa7) this.h;
        l4c l4cVar = (l4c) this.c;
        d8f d8fVar = (d8f) this.e;
        u41 u41Var = (u41) this.n;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        if (tLObject instanceof bfd) {
            o5bVar.Y(xa7Var, l4cVar, (bfd) tLObject, d8fVar);
            return;
        }
        d8fVar.a(Boolean.FALSE);
        if (tL_error != null) {
            str = tL_error.text;
        } else {
            str = "FAILED_GETTING_FORM";
        }
        u41Var.Q(2131624012, 36, ki6.a0(null, null, 2131743327, str)).j();
    }

    private final void c() {
        j8b j8bVar = (j8b) this.b;
        dg6[] dg6VarArr = (dg6[]) this.f;
        int[] iArr = (int[]) this.h;
        RectF rectF = (RectF) this.c;
        View view = (View) this.d;
        jd9 jd9Var = (jd9) this.e;
        gd9 gd9Var = (gd9) this.n;
        if (j8bVar.m1) {
            dg6 dg6Var = dg6VarArr[0];
            if (dg6Var == null) {
                dg6Var = j8bVar.I1.c(j8bVar.J1);
                dg6VarArr[0] = dg6Var;
            }
            if (dg6Var != null) {
                dg6Var.setDrawStar(false);
                dg6Var.getLocationInWindow(iArr);
                TextView textView = dg6Var.I;
                so2[] so2VarArr = dg6Var.K;
                if (so2VarArr[0] != null && textView.getLayout() != null) {
                    float x = textView.getX() + textView.getPaddingLeft() + so2VarArr[0].r;
                    float y = textView.getY() + textView.getPaddingTop();
                    so2 so2Var = so2VarArr[0];
                    float f = y + so2Var.s;
                    rectF.set(x, f, so2Var.c.getBounds().width() + x, so2VarArr[0].c.getBounds().height() + f);
                }
                rectF.offset(iArr[0], iArr[1]);
                return;
            }
            return;
        }
        view.getLocationInWindow(iArr);
        rectF.set(nm.M(4.0f) + iArr[0] + jd9Var.b + gd9Var.w, ((gd9Var.A - nm.M(22.0f)) / 2.0f) + iArr[1] + jd9Var.c + gd9Var.x, nm.M(26.0f) + iArr[0] + jd9Var.b + gd9Var.w, ((nm.M(22.0f) + gd9Var.A) / 2.0f) + iArr[1] + jd9Var.c + gd9Var.x);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xg7.run():void");
    }

    public xg7(yv1 yv1Var, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, zn1 zn1Var, String str, kr1 kr1Var) {
        this.a = (byte) 6;
        this.b = yv1Var;
        this.d = tL_error;
        this.f = tLObject;
        this.h = tLObject2;
        this.c = zn1Var;
        this.e = str;
        this.n = kr1Var;
    }

    public xg7(kv1 kv1Var, ze zeVar, TLObject tLObject, HashSet hashSet, j4c j4cVar, xa7 xa7Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 7;
        this.b = kv1Var;
        this.c = zeVar;
        this.f = tLObject;
        this.h = hashSet;
        this.e = j4cVar;
        this.n = xa7Var;
        this.d = tL_error;
    }

    public xg7(o5b o5bVar, TLObject tLObject, xa7 xa7Var, l4c l4cVar, d8f d8fVar, u41 u41Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 19;
        this.b = o5bVar;
        this.f = tLObject;
        this.h = xa7Var;
        this.c = l4cVar;
        this.e = d8fVar;
        this.n = u41Var;
        this.d = tL_error;
    }

    public xg7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.a = b;
        this.b = obj;
        this.f = obj2;
        this.h = obj3;
        this.c = obj4;
        this.d = obj5;
        this.e = obj6;
        this.n = obj7;
    }

    public xg7(TLRPC.TL_error tL_error, d8f d8fVar, TLObject tLObject, gj7 gj7Var, p4c p4cVar, e eVar, d8f d8fVar2, byte b) {
        this.a = b;
        this.d = tL_error;
        this.f = d8fVar;
        this.h = tLObject;
        this.b = gj7Var;
        this.c = p4cVar;
        this.e = eVar;
        this.n = d8fVar2;
    }

    public xg7(LaunchActivity launchActivity, ze zeVar, TLRPC.TL_error tL_error, String str, Bundle bundle, TLObject tLObject, hmd hmdVar) {
        this.a = (byte) 12;
        this.b = launchActivity;
        this.c = zeVar;
        this.d = tL_error;
        this.f = str;
        this.h = bundle;
        this.e = tLObject;
        this.n = hmdVar;
    }
}
