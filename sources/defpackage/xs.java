package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class xs implements View.OnLongClickListener {
    public final byte a;
    public final Object b;

    public xs(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        int measuredHeight;
        ov1 ov1Var;
        final jja jjaVar = (jja) this.b;
        ij3 ij3Var = jjaVar.k1;
        boolean z = jjaVar.Y1;
        Activity activity = jjaVar.X1;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(jjaVar.getContext());
        linearLayout.setOrientation(1);
        if (jjaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, jjaVar.H0);
            if (z) {
                cub.h(etb.Wg, jjaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new sia(jjaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new dia(jjaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, jjaVar.H0, jjaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(etb.v0(etb.eh, jjaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, vxe.o(-1, 48));
            a8Var.j(ue6.M0(2131745046, null), 0, null);
            jjaVar.z2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, jjaVar.H0, jjaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(etb.v0(etb.eh, jjaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, vxe.o(-1, 48));
            a8Var2.j(ue6.M0(2131749054, null), 0, null);
            a8Var2.setChecked(!jjaVar.z2);
            a8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    jja jjaVar2 = jjaVar;
                    switch (b) {
                        case 0:
                            jjaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!jjaVar2.z2);
                            return;
                        default:
                            jjaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!jjaVar2.z2);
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
                    jja jjaVar2 = jjaVar;
                    switch (b) {
                        case 0:
                            jjaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!jjaVar2.z2);
                            return;
                        default:
                            jjaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!jjaVar2.z2);
                            return;
                    }
                }
            });
            jja.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, etb.I5, jjaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, vxe.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, jjaVar.H0);
        if (z) {
            cub.h(etb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new sia(jjaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new dia(jjaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, jjaVar.H0, jjaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(etb.v0(etb.eh, jjaVar.H0));
            a8Var3.setIconColor(etb.v0(etb.H6, jjaVar.H0));
        }
        a8Var3.j(ue6.M0(2131745298, null), 2131231515, null);
        a8Var3.setMinimumWidth(gl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, vxe.o(-1, 48));
        a8Var3.setOnClickListener(new cia(jjaVar, (byte) 2));
        a8 a8Var4 = new a8(0, jjaVar.H0, jjaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(etb.v0(etb.eh, jjaVar.H0));
            a8Var4.setIconColor(etb.v0(etb.H6, jjaVar.H0));
        }
        a8Var4.j(ue6.M0(2131745316, null), 2131232366, null);
        a8Var4.setMinimumWidth(gl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, vxe.o(-1, 48));
        a8Var4.setOnClickListener(new cia(jjaVar, (byte) 3));
        jja.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, etb.I5, jjaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, vxe.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        jjaVar.A2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(2131755193);
        jjaVar.A2.setOutsideTouchable(true);
        jjaVar.A2.setClippingEnabled(true);
        jjaVar.A2.setInputMethodMode(2);
        jjaVar.A2.setSoftInputMode(0);
        jjaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = wja.a;
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
        jjaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        ij3Var.getLocationInWindow(iArr);
        if (jjaVar.d && (ov1Var = jjaVar.W1) != null && ov1Var.m1.getMeasuredHeight() > gl.M(58.0f)) {
            measuredHeight = ij3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - gl.M(2.0f);
        }
        jjaVar.A2.showAtLocation(ij3Var, 51, gl.M(8.0f) + ((ij3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        jjaVar.A2.b();
        try {
            ij3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs.onLongClick(android.view.View):boolean");
    }
}
