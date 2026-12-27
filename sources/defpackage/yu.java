package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class yu implements View.OnLongClickListener {
    public final byte a;
    public final Object b;

    public yu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        int measuredHeight;
        rx1 rx1Var;
        final bxa bxaVar = (bxa) this.b;
        jo3 jo3Var = bxaVar.n1;
        boolean z = bxaVar.b2;
        Activity activity = bxaVar.a2;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(bxaVar.getContext());
        linearLayout.setOrientation(1);
        if (bxaVar.H1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, bxaVar.K0);
            if (z) {
                qsd.h(ord.Og, bxaVar.K0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new kwa(bxaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new wva(bxaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, bxaVar.K0, bxaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(ord.u0(ord.Wg, bxaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, tzg.o(-1, 48));
            c8Var.k(qo6.M0(2131744887, null), 0, null);
            bxaVar.C2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, bxaVar.K0, bxaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(ord.u0(ord.Wg, bxaVar.K0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, tzg.o(-1, 48));
            c8Var2.k(qo6.M0(2131748950, null), 0, null);
            c8Var2.setChecked(!bxaVar.C2);
            c8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    bxa bxaVar2 = bxaVar;
                    switch (b) {
                        case 0:
                            bxaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!bxaVar2.C2);
                            return;
                        default:
                            bxaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!bxaVar2.C2);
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
                    bxa bxaVar2 = bxaVar;
                    switch (b) {
                        case 0:
                            bxaVar2.C2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!bxaVar2.C2);
                            return;
                        default:
                            bxaVar2.C2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!bxaVar2.C2);
                            return;
                    }
                }
            });
            bxa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout, ord.C5, bxaVar.K0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, tzg.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, bxaVar.K0);
        if (z) {
            qsd.h(ord.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new kwa(bxaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new wva(bxaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, bxaVar.K0, bxaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(ord.u0(ord.Wg, bxaVar.K0));
            c8Var3.setIconColor(ord.u0(ord.B6, bxaVar.K0));
        }
        c8Var3.k(qo6.M0(2131745139, null), 2131231518, null);
        c8Var3.setMinimumWidth(an.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, tzg.o(-1, 48));
        c8Var3.setOnClickListener(new vva(bxaVar, (byte) 2));
        c8 c8Var4 = new c8(0, bxaVar.K0, bxaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(ord.u0(ord.Wg, bxaVar.K0));
            c8Var4.setIconColor(ord.u0(ord.B6, bxaVar.K0));
        }
        c8Var4.k(qo6.M0(2131745157, null), 2131232373, null);
        c8Var4.setMinimumWidth(an.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, tzg.o(-1, 48));
        c8Var4.setOnClickListener(new vva(bxaVar, (byte) 3));
        bxa.M0(actionBarPopupWindow$ActionBarPopupWindowLayout2, ord.C5, bxaVar.K0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, tzg.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        bxaVar.D2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(2131755193);
        bxaVar.D2.setOutsideTouchable(true);
        bxaVar.D2.setClippingEnabled(true);
        bxaVar.D2.setInputMethodMode(2);
        bxaVar.D2.setSoftInputMode(0);
        bxaVar.D2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = pxa.a;
        SharedPreferences.Editor edit = kq7.g1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE));
        bxaVar.D2.setFocusable(true);
        int[] iArr = new int[2];
        jo3Var.getLocationInWindow(iArr);
        if (bxaVar.d && (rx1Var = bxaVar.Z1) != null && rx1Var.q1.getMeasuredHeight() > an.M(58.0f)) {
            measuredHeight = jo3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - an.M(2.0f);
        }
        bxaVar.D2.showAtLocation(jo3Var, 51, an.M(8.0f) + ((jo3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        bxaVar.D2.b();
        try {
            jo3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yu.onLongClick(android.view.View):boolean");
    }
}
