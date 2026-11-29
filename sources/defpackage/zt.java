package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class zt implements View.OnLongClickListener {
    public final byte a;
    public final Object b;

    public zt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        int measuredHeight;
        zv1 zv1Var;
        final dha dhaVar = (dha) this.b;
        kj3 kj3Var = dhaVar.o1;
        boolean z = dhaVar.c2;
        Activity activity = dhaVar.b2;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(dhaVar.getContext());
        linearLayout.setOrientation(1);
        if (dhaVar.I1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, dhaVar.J0);
            if (z) {
                asb.h(brb.Wg, dhaVar.J0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new mga(dhaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new yfa(dhaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, dhaVar.J0, dhaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(brb.v0(brb.eh, dhaVar.J0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, dve.o(-1, 48));
            a8Var.j(nd6.M0(2131745027, null), 0, null);
            dhaVar.D2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, dhaVar.J0, dhaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(brb.v0(brb.eh, dhaVar.J0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, dve.o(-1, 48));
            a8Var2.j(nd6.M0(2131749030, null), 0, null);
            a8Var2.setChecked(!dhaVar.D2);
            a8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    dha dhaVar2 = dhaVar;
                    switch (b) {
                        case 0:
                            dhaVar2.D2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!dhaVar2.D2);
                            return;
                        default:
                            dhaVar2.D2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!dhaVar2.D2);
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
                    dha dhaVar2 = dhaVar;
                    switch (b) {
                        case 0:
                            dhaVar2.D2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!dhaVar2.D2);
                            return;
                        default:
                            dhaVar2.D2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!dhaVar2.D2);
                            return;
                    }
                }
            });
            dha.R0(actionBarPopupWindow$ActionBarPopupWindowLayout, brb.I5, dhaVar.J0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, dve.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, dhaVar.J0);
        if (z) {
            asb.h(brb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new mga(dhaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new yfa(dhaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, dhaVar.J0, dhaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(brb.v0(brb.eh, dhaVar.J0));
            a8Var3.setIconColor(brb.v0(brb.H6, dhaVar.J0));
        }
        a8Var3.j(nd6.M0(2131745279, null), 2131231513, null);
        a8Var3.setMinimumWidth(hm.L(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, dve.o(-1, 48));
        a8Var3.setOnClickListener(new xfa(dhaVar, (byte) 2));
        a8 a8Var4 = new a8(0, dhaVar.J0, dhaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(brb.v0(brb.eh, dhaVar.J0));
            a8Var4.setIconColor(brb.v0(brb.H6, dhaVar.J0));
        }
        a8Var4.j(nd6.M0(2131745297, null), 2131232364, null);
        a8Var4.setMinimumWidth(hm.L(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, dve.o(-1, 48));
        a8Var4.setOnClickListener(new xfa(dhaVar, (byte) 3));
        dha.R0(actionBarPopupWindow$ActionBarPopupWindowLayout2, brb.I5, dhaVar.J0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, dve.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        dhaVar.E2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(2131755193);
        dhaVar.E2.setOutsideTouchable(true);
        dhaVar.E2.setClippingEnabled(true);
        dhaVar.E2.setInputMethodMode(2);
        dhaVar.E2.setSoftInputMode(0);
        dhaVar.E2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = rha.a;
        SharedPreferences.Editor edit = ye7.f1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), Integer.MIN_VALUE));
        dhaVar.E2.setFocusable(true);
        int[] iArr = new int[2];
        kj3Var.getLocationInWindow(iArr);
        if (dhaVar.d && (zv1Var = dhaVar.a2) != null && zv1Var.m1.getMeasuredHeight() > hm.L(58.0f)) {
            measuredHeight = kj3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - hm.L(2.0f);
        }
        dhaVar.E2.showAtLocation(kj3Var, 51, hm.L(8.0f) + ((kj3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        dhaVar.E2.b();
        try {
            kj3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zt.onLongClick(android.view.View):boolean");
    }
}
