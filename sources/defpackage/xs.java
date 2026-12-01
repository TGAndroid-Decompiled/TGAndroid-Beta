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
        final ija ijaVar = (ija) this.b;
        ij3 ij3Var = ijaVar.k1;
        boolean z = ijaVar.Y1;
        Activity activity = ijaVar.X1;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(ijaVar.getContext());
        linearLayout.setOrientation(1);
        if (ijaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, ijaVar.H0);
            if (z) {
                aub.h(ctb.Wg, ijaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new ria(ijaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new cia(ijaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, ijaVar.H0, ijaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(ctb.v0(ctb.eh, ijaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, uxe.o(-1, 48));
            a8Var.j(ve6.M0(2131745051, null), 0, null);
            ijaVar.z2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, ijaVar.H0, ijaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(ctb.v0(ctb.eh, ijaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, uxe.o(-1, 48));
            a8Var2.j(ve6.M0(2131749054, null), 0, null);
            a8Var2.setChecked(!ijaVar.z2);
            a8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    ija ijaVar2 = ijaVar;
                    switch (b) {
                        case 0:
                            ijaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!ijaVar2.z2);
                            return;
                        default:
                            ijaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!ijaVar2.z2);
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
                    ija ijaVar2 = ijaVar;
                    switch (b) {
                        case 0:
                            ijaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!ijaVar2.z2);
                            return;
                        default:
                            ijaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!ijaVar2.z2);
                            return;
                    }
                }
            });
            ija.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, ctb.I5, ijaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, uxe.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, ijaVar.H0);
        if (z) {
            aub.h(ctb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new ria(ijaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new cia(ijaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, ijaVar.H0, ijaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(ctb.v0(ctb.eh, ijaVar.H0));
            a8Var3.setIconColor(ctb.v0(ctb.H6, ijaVar.H0));
        }
        a8Var3.j(ve6.M0(2131745303, null), 2131231515, null);
        a8Var3.setMinimumWidth(gl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, uxe.o(-1, 48));
        a8Var3.setOnClickListener(new bia(ijaVar, (byte) 2));
        a8 a8Var4 = new a8(0, ijaVar.H0, ijaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(ctb.v0(ctb.eh, ijaVar.H0));
            a8Var4.setIconColor(ctb.v0(ctb.H6, ijaVar.H0));
        }
        a8Var4.j(ve6.M0(2131745321, null), 2131232366, null);
        a8Var4.setMinimumWidth(gl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, uxe.o(-1, 48));
        a8Var4.setOnClickListener(new bia(ijaVar, (byte) 3));
        ija.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, ctb.I5, ijaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, uxe.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        ijaVar.A2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(2131755193);
        ijaVar.A2.setOutsideTouchable(true);
        ijaVar.A2.setClippingEnabled(true);
        ijaVar.A2.setInputMethodMode(2);
        ijaVar.A2.setSoftInputMode(0);
        ijaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = vja.a;
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
        ijaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        ij3Var.getLocationInWindow(iArr);
        if (ijaVar.d && (ov1Var = ijaVar.W1) != null && ov1Var.m1.getMeasuredHeight() > gl.M(58.0f)) {
            measuredHeight = ij3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - gl.M(2.0f);
        }
        ijaVar.A2.showAtLocation(ij3Var, 51, gl.M(8.0f) + ((ij3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        ijaVar.A2.b();
        try {
            ij3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xs.onLongClick(android.view.View):boolean");
    }
}
