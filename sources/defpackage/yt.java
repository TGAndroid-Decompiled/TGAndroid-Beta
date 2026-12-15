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
        final wna wnaVar = (wna) this.b;
        yk3 yk3Var = wnaVar.k1;
        boolean z = wnaVar.Y1;
        Activity activity = wnaVar.X1;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(wnaVar.getContext());
        linearLayout.setOrientation(1);
        if (wnaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, wnaVar.H0);
            if (z) {
                izb.h(gyb.Og, wnaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new ena(wnaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new qma(wnaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, wnaVar.H0, wnaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(gyb.u0(gyb.Wg, wnaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, l3f.o(-1, 48));
            c8Var.k(ki6.M0(2131744965, null), 0, null);
            wnaVar.z2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, wnaVar.H0, wnaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(gyb.u0(gyb.Wg, wnaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, l3f.o(-1, 48));
            c8Var2.k(ki6.M0(2131749029, null), 0, null);
            c8Var2.setChecked(!wnaVar.z2);
            c8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    wna wnaVar2 = wnaVar;
                    switch (b) {
                        case 0:
                            wnaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!wnaVar2.z2);
                            return;
                        default:
                            wnaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!wnaVar2.z2);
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
                    wna wnaVar2 = wnaVar;
                    switch (b) {
                        case 0:
                            wnaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!wnaVar2.z2);
                            return;
                        default:
                            wnaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!wnaVar2.z2);
                            return;
                    }
                }
            });
            wna.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, gyb.C5, wnaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, l3f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, wnaVar.H0);
        if (z) {
            izb.h(gyb.Og, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new ena(wnaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new qma(wnaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, wnaVar.H0, wnaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(gyb.u0(gyb.Wg, wnaVar.H0));
            c8Var3.setIconColor(gyb.u0(gyb.B6, wnaVar.H0));
        }
        c8Var3.k(ki6.M0(2131745217, null), 2131231515, null);
        c8Var3.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, l3f.o(-1, 48));
        c8Var3.setOnClickListener(new pma(wnaVar, (byte) 2));
        c8 c8Var4 = new c8(0, wnaVar.H0, wnaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(gyb.u0(gyb.Wg, wnaVar.H0));
            c8Var4.setIconColor(gyb.u0(gyb.B6, wnaVar.H0));
        }
        c8Var4.k(ki6.M0(2131745235, null), 2131232368, null);
        c8Var4.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, l3f.o(-1, 48));
        c8Var4.setOnClickListener(new pma(wnaVar, (byte) 3));
        wna.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, gyb.C5, wnaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, l3f.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        wnaVar.A2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(2131755193);
        wnaVar.A2.setOutsideTouchable(true);
        wnaVar.A2.setClippingEnabled(true);
        wnaVar.A2.setInputMethodMode(2);
        wnaVar.A2.setSoftInputMode(0);
        wnaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = joa.a;
        SharedPreferences.Editor edit = oj7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
        wnaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        yk3Var.getLocationInWindow(iArr);
        if (wnaVar.d && (gw1Var = wnaVar.W1) != null && gw1Var.m1.getMeasuredHeight() > bm.M(58.0f)) {
            measuredHeight = yk3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - bm.M(2.0f);
        }
        wnaVar.A2.showAtLocation(yk3Var, 51, bm.M(8.0f) + ((yk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        wnaVar.A2.b();
        try {
            yk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yt.onLongClick(android.view.View):boolean");
    }
}
