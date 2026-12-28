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

    public zf(int i, dz0 dz0Var, wie wieVar, LinearLayout linearLayout, long[] jArr, qd7 qd7Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = dz0Var;
        this.d = wieVar;
        this.e = linearLayout;
        this.f = jArr;
        this.h = qd7Var;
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
                wy7 wy7Var = (wy7) obj3;
                i75 i75Var = (i75) obj2;
                d8f d8fVar = (d8f) obj;
                ?? tLObject = new TLObject();
                tLObject.day = ((wy7) obj5).getValue();
                tLObject.month = ((wy7) obj4).getValue() + 1;
                if (wy7Var.getValue() != i) {
                    tLObject.flags |= 1;
                    tLObject.year = wy7Var.getValue();
                }
                ((dz0) i75Var.b).z0.run();
                d8fVar.a(tLObject);
                return;
            case 1:
                dz0 dz0Var = (dz0) obj5;
                wie wieVar = (wie) obj4;
                LinearLayout linearLayout = (LinearLayout) obj3;
                long[] jArr = (long[]) obj2;
                qd7 qd7Var = (qd7) obj;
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
                arrayList.add(0, b6f.h(i).f());
                g16 g16Var = new g16(dz0Var.b, wieVar, linearLayout, false, false, true);
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj6 = arrayList.get(i2);
                    i2++;
                    TLObject tLObject2 = (TLObject) obj6;
                    if (tLObject2 instanceof qzc) {
                        j = ((qzc) tLObject2).id;
                    } else if (tLObject2 instanceof tub) {
                        tub tubVar = (tub) tLObject2;
                        if (pe2.V(tubVar)) {
                            j = -tubVar.id;
                        }
                    }
                    long j2 = j;
                    if (j2 == jArr[0]) {
                        z = true;
                    } else {
                        z = false;
                    }
                    g16Var.f(tLObject2, z, new ng2(jArr, j2, qd7Var, (byte) 13));
                }
                g16Var.t = false;
                g16Var.s = (short) 0;
                g16Var.Y(5);
                g16Var.d0(nm.M(24.0f), 0.0f);
                g16Var.c0();
                return;
            case 2:
                dff dffVar = (dff) obj5;
                LinearLayout linearLayout2 = (LinearLayout) obj4;
                AtomicBoolean atomicBoolean = (AtomicBoolean) obj3;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj2;
                fc9 fc9Var = (fc9) obj;
                int currentItem = dffVar.getCurrentItem();
                if (i != currentItem) {
                    fc9 fc9Var2 = (fc9) linearLayout2.getChildAt(currentItem);
                    atomicBoolean.set(true);
                    dffVar.x(i, true);
                    float scrollX = horizontalScrollView.getScrollX();
                    float x = fc9Var.getX() - ((horizontalScrollView.getWidth() - fc9Var.getWidth()) / 2.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(150L);
                    duration.setInterpolator(h63.f);
                    duration.addUpdateListener(new k1(horizontalScrollView, scrollX, x, fc9Var2, fc9Var));
                    duration.start();
                    return;
                }
                return;
            case 3:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (x73) obj3, (Context) obj4);
                String M0 = ki6.M0(2131748437, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131748438, null);
                alertDialog$Builder.j(ki6.M0(2131745585, null), new no((t33) obj5, (v61) obj2, (d8e) obj, this.b, (byte) 3));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 4:
                v61 v61Var = (v61) obj5;
                qqc qqcVar = (qqc) obj4;
                dz0[] dz0VarArr = (dz0[]) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                String str = (String) obj;
                if (!v61Var.U) {
                    v61Var.setLoading(true);
                    ?? tLMethod = new TLMethod();
                    tLMethod.canceled = Boolean.FALSE;
                    tLMethod.peer = new TLObject();
                    tLMethod.subscription_id = qqcVar.id;
                    int i3 = this.b;
                    ConnectionsManager.getInstance(i3).sendRequest(tLMethod, new vv0(v61Var, dz0VarArr, i3, tLObject3, str));
                    return;
                }
                return;
            default:
                wie wieVar2 = (wie) obj4;
                TL_wallet.walletTransaction[] wallettransactionArr = (TL_wallet.walletTransaction[]) obj2;
                Context context = (Context) obj;
                g16 I = g16.I(((fs7[]) obj5)[0].c, wieVar2, (ImageView) obj3);
                if (!TextUtils.isEmpty(wallettransactionArr[0].tx_hash)) {
                    I.b(2131232369, ki6.M0(2131742309, null), new ame(context, i, wallettransactionArr, (byte) 8), false);
                }
                I.b(2131232860, ki6.M0(2131742307, null), new gg0(context, wieVar2, (byte) 2), false);
                I.d0(0.0f, -nm.M(48.0f));
                I.c0();
                return;
        }
    }

    public zf(v61 v61Var, qqc qqcVar, int i, dz0[] dz0VarArr, TLObject tLObject, String str) {
        this.a = (byte) 4;
        this.c = v61Var;
        this.d = qqcVar;
        this.b = i;
        this.e = dz0VarArr;
        this.f = tLObject;
        this.h = str;
    }

    public zf(wy7 wy7Var, wy7 wy7Var2, wy7 wy7Var3, int i, i75 i75Var, d8f d8fVar) {
        this.a = (byte) 0;
        this.c = wy7Var;
        this.d = wy7Var2;
        this.e = wy7Var3;
        this.b = i;
        this.f = i75Var;
        this.h = d8fVar;
    }

    public zf(dff dffVar, int i, LinearLayout linearLayout, AtomicBoolean atomicBoolean, HorizontalScrollView horizontalScrollView, fc9 fc9Var) {
        this.a = (byte) 2;
        this.c = dffVar;
        this.b = i;
        this.d = linearLayout;
        this.e = atomicBoolean;
        this.f = horizontalScrollView;
        this.h = fc9Var;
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
