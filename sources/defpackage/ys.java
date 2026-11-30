package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ys implements View.OnLongClickListener {
    public final byte a;
    public final Object b;

    public ys(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        int measuredHeight;
        cv1 cv1Var;
        final dia diaVar = (dia) this.b;
        pi3 pi3Var = diaVar.o1;
        boolean z = diaVar.c2;
        Activity activity = diaVar.b2;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(diaVar.getContext());
        linearLayout.setOrientation(1);
        if (diaVar.I1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, diaVar.J0);
            if (z) {
                vsb.h(xrb.Wg, diaVar.J0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new mha(diaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new yga(diaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, diaVar.J0, diaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(xrb.v0(xrb.eh, diaVar.J0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, rwe.o(-1, 48));
            a8Var.j(xd6.M0(2131745051, null), 0, null);
            diaVar.D2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, diaVar.J0, diaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(xrb.v0(xrb.eh, diaVar.J0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, rwe.o(-1, 48));
            a8Var2.j(xd6.M0(2131749054, null), 0, null);
            a8Var2.setChecked(!diaVar.D2);
            a8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    dia diaVar2 = diaVar;
                    switch (b) {
                        case 0:
                            diaVar2.D2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!diaVar2.D2);
                            return;
                        default:
                            diaVar2.D2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!diaVar2.D2);
                            return;
                    }
                }
            });
            a8Var2.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    dia diaVar2 = diaVar;
                    switch (b) {
                        case 0:
                            diaVar2.D2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!diaVar2.D2);
                            return;
                        default:
                            diaVar2.D2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!diaVar2.D2);
                            return;
                    }
                }
            });
            dia.R0(actionBarPopupWindow$ActionBarPopupWindowLayout, xrb.I5, diaVar.J0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, rwe.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, diaVar.J0);
        if (z) {
            vsb.h(xrb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new mha(diaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new yga(diaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, diaVar.J0, diaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(xrb.v0(xrb.eh, diaVar.J0));
            a8Var3.setIconColor(xrb.v0(xrb.H6, diaVar.J0));
        }
        a8Var3.j(xd6.M0(2131745303, null), 2131231515, null);
        a8Var3.setMinimumWidth(hl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, rwe.o(-1, 48));
        a8Var3.setOnClickListener(new xga(diaVar, (byte) 2));
        a8 a8Var4 = new a8(0, diaVar.J0, diaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(xrb.v0(xrb.eh, diaVar.J0));
            a8Var4.setIconColor(xrb.v0(xrb.H6, diaVar.J0));
        }
        a8Var4.j(xd6.M0(2131745321, null), 2131232366, null);
        a8Var4.setMinimumWidth(hl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, rwe.o(-1, 48));
        a8Var4.setOnClickListener(new xga(diaVar, (byte) 3));
        dia.R0(actionBarPopupWindow$ActionBarPopupWindowLayout2, xrb.I5, diaVar.J0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, rwe.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        diaVar.E2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(2131755193);
        diaVar.E2.setOutsideTouchable(true);
        diaVar.E2.setClippingEnabled(true);
        diaVar.E2.setInputMethodMode(2);
        diaVar.E2.setSoftInputMode(0);
        diaVar.E2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = qia.a;
        SharedPreferences.Editor edit = ef7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), Integer.MIN_VALUE));
        diaVar.E2.setFocusable(true);
        int[] iArr = new int[2];
        pi3Var.getLocationInWindow(iArr);
        if (diaVar.d && (cv1Var = diaVar.a2) != null && cv1Var.m1.getMeasuredHeight() > hl.M(58.0f)) {
            measuredHeight = pi3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - hl.M(2.0f);
        }
        diaVar.E2.showAtLocation(pi3Var, 51, hl.M(8.0f) + ((pi3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        diaVar.E2.b();
        try {
            pi3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ys.onLongClick(android.view.View):boolean");
    }
}
