package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class yt implements View.OnLongClickListener {
    public final byte a;
    public final Object b;

    public yt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        int measuredHeight;
        gw1 gw1Var;
        final qna qnaVar = (qna) this.b;
        xk3 xk3Var = qnaVar.k1;
        boolean z = qnaVar.Y1;
        Activity activity = qnaVar.X1;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(qnaVar.getContext());
        linearLayout.setOrientation(1);
        if (qnaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, qnaVar.H0);
            if (z) {
                xyb.h(vxb.Og, qnaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new yma(qnaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new kma(qnaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, qnaVar.H0, qnaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(vxb.u0(vxb.Wg, qnaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, x2f.o(-1, 48));
            c8Var.k(fi6.M0(2131744965, null), 0, null);
            qnaVar.z2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, qnaVar.H0, qnaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(vxb.u0(vxb.Wg, qnaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, x2f.o(-1, 48));
            c8Var2.k(fi6.M0(2131749029, null), 0, null);
            c8Var2.setChecked(!qnaVar.z2);
            c8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    qna qnaVar2 = qnaVar;
                    switch (b) {
                        case 0:
                            qnaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!qnaVar2.z2);
                            return;
                        default:
                            qnaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!qnaVar2.z2);
                            return;
                    }
                }
            });
            c8Var2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    qna qnaVar2 = qnaVar;
                    switch (b) {
                        case 0:
                            qnaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!qnaVar2.z2);
                            return;
                        default:
                            qnaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!qnaVar2.z2);
                            return;
                    }
                }
            });
            qna.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, vxb.C5, qnaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, x2f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, qnaVar.H0);
        if (z) {
            xyb.h(vxb.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new yma(qnaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new kma(qnaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, qnaVar.H0, qnaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(vxb.u0(vxb.Wg, qnaVar.H0));
            c8Var3.setIconColor(vxb.u0(vxb.B6, qnaVar.H0));
        }
        c8Var3.k(fi6.M0(2131745217, null), 2131231515, null);
        c8Var3.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, x2f.o(-1, 48));
        c8Var3.setOnClickListener(new jma(qnaVar, (byte) 2));
        c8 c8Var4 = new c8(0, qnaVar.H0, qnaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(vxb.u0(vxb.Wg, qnaVar.H0));
            c8Var4.setIconColor(vxb.u0(vxb.B6, qnaVar.H0));
        }
        c8Var4.k(fi6.M0(2131745235, null), 2131232368, null);
        c8Var4.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, x2f.o(-1, 48));
        c8Var4.setOnClickListener(new jma(qnaVar, (byte) 3));
        qna.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, vxb.C5, qnaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, x2f.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        qnaVar.A2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(2131755193);
        qnaVar.A2.setOutsideTouchable(true);
        qnaVar.A2.setClippingEnabled(true);
        qnaVar.A2.setInputMethodMode(2);
        qnaVar.A2.setSoftInputMode(0);
        qnaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = doa.a;
        SharedPreferences.Editor edit = ij7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
        qnaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        xk3Var.getLocationInWindow(iArr);
        if (qnaVar.d && (gw1Var = qnaVar.W1) != null && gw1Var.m1.getMeasuredHeight() > bm.M(58.0f)) {
            measuredHeight = xk3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - bm.M(2.0f);
        }
        qnaVar.A2.showAtLocation(xk3Var, 51, bm.M(8.0f) + ((xk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        qnaVar.A2.b();
        try {
            xk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yt.onLongClick(android.view.View):boolean");
    }
}
