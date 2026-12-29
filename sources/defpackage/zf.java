package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zf implements View.OnClickListener {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public zf(int i, dz0 dz0Var, ule uleVar, LinearLayout linearLayout, long[] jArr, xe7 xe7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = dz0Var;
        this.d = uleVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = xe7Var;
    }

    @Override
    public final void onClick(View view) {
        long j;
        boolean z;
        byte b = this.a;
        int i = this.b;
        Object obj = this.h;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                c08 c08Var = (c08) obj3;
                j75 j75Var = (j75) obj2;
                ubf ubfVar = (ubf) obj;
                ?? tLObject = new TLObject();
                tLObject.day = ((c08) obj5).getValue();
                tLObject.month = ((c08) obj4).getValue() + 1;
                if (c08Var.getValue() != i) {
                    tLObject.flags |= 1;
                    tLObject.year = c08Var.getValue();
                }
                ((dz0) j75Var.b).z0.run();
                ubfVar.a(tLObject);
                return;
            case 1:
                dz0 dz0Var = (dz0) obj5;
                ule uleVar = (ule) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                xe7 xe7Var = (xe7) obj;
                bv0 g = bv0.g(i);
                g.n();
                g.o();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = g.j;
                if (arrayList2 != null) {
                    arrayList.addAll(arrayList2);
                }
                ArrayList arrayList3 = g.l;
                if (arrayList3 != null) {
                    arrayList.addAll(arrayList3);
                }
                arrayList.add(0, t9f.h(i).f());
                h16 h16Var = new h16(dz0Var.b, uleVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj6 = arrayList.get(i2);
                    i2++;
                    TLObject tLObject2 = (TLObject) obj6;
                    if (tLObject2 instanceof k2d) {
                        j = ((k2d) tLObject2).id;
                    } else if (tLObject2 instanceof bxb) {
                        bxb bxbVar = (bxb) tLObject2;
                        if (qe2.V(bxbVar)) {
                            j = -bxbVar.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    h16Var.f(tLObject2, z, new og2(jArr, j2, xe7Var, (byte) 13));
                }
                h16Var.t = false;
                h16Var.s = (short) 0;
                h16Var.Y(5);
                h16Var.d0(nm.M(24.0f), 0.0f);
                h16Var.c0();
                return;
            case 2:
                ajf ajfVar = (ajf) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                xd9 xd9Var = (xd9) obj;
                int currentItem = ajfVar.getCurrentItem();
                if (i != currentItem) {
                    xd9 xd9Var2 = (xd9) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    ajfVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = xd9Var.getX() - ((horizontalScrollView.getWidth() - xd9Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(i63.f);
                    duration.addUpdateListener(new k1(horizontalScrollView, scrollX, x, xd9Var2, xd9Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (y73) obj3, (Context) obj4);
                String M0 = fj6.M0(2131748434, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = fj6.M0(2131748435, null);
                alertDialog$Builder.j(fj6.M0(2131745552, null), new no((u33) obj5, (w61) obj2, (abe) obj, this.b, (byte) 3));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                w61 w61Var = (w61) obj5;
                itc itcVar = (itc) obj4;
                dz0[] dz0VarArr = (dz0[]) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                String str = (String) obj;
                if (!w61Var.U) {
                    w61Var.setLoading(true);
                    ?? tLMethod = new TLMethod();
                    tLMethod.canceled = Boolean.FALSE;
                    tLMethod.peer = new TLObject();
                    tLMethod.subscription_id = itcVar.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new vv0(w61Var, dz0VarArr, i3, tLObject3, str));
                    return;
                }
                return;
            default:
                ule uleVar2 = (ule) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                h16 I = h16.I(((kt7[]) obj5)[0].c, uleVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232369, fj6.M0(2131742274, null), new mre(context, i, wallettransactionArr, (byte) 7), false);
                }
                I.b(2131232860, fj6.M0(2131742272, null), new gg0(context, uleVar2, (byte) 2), false);
                I.d0(0.0f, -nm.M(48.0f));
                I.c0();
                return;
        }
    }

    public zf(w61 w61Var, itc itcVar, int i, dz0[] dz0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = w61Var;
        this.d = itcVar;
        this.b = i;
        this.e = dz0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public zf(c08 c08Var, c08 c08Var2, c08 c08Var3, int i, j75 j75Var, ubf ubfVar) {
        this.a = (byte) 0;
        this.c = c08Var;
        this.d = c08Var2;
        this.e = c08Var3;
        this.b = i;
        this.f = j75Var;
        this.h = ubfVar;
    }

    public zf(ajf ajfVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, xd9 xd9Var) {
        this.a = (byte) 2;
        this.c = ajfVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = xd9Var;
    }

    public zf(Object obj, Object obj2, int i, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.h = obj5;
        this.b = i;
    }
}
