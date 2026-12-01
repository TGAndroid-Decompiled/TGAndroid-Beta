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
        final fja fjaVar = (fja) this.b;
        ij3 ij3Var = fjaVar.k1;
        boolean z = fjaVar.Y1;
        Activity activity = fjaVar.X1;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(fjaVar.getContext());
        linearLayout.setOrientation(1);
        if (fjaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, fjaVar.H0);
            if (z) {
                xtb.h(zsb.Wg, fjaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new oia(fjaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new zha(fjaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, fjaVar.H0, fjaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(zsb.v0(zsb.eh, fjaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, rxe.o(-1, 48));
            a8Var.j(ue6.M0(2131745051, null), 0, null);
            fjaVar.z2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, fjaVar.H0, fjaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(zsb.v0(zsb.eh, fjaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, rxe.o(-1, 48));
            a8Var2.j(ue6.M0(2131749054, null), 0, null);
            a8Var2.setChecked(!fjaVar.z2);
            a8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    fja fjaVar2 = fjaVar;
                    switch (b) {
                        case 0:
                            fjaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!fjaVar2.z2);
                            return;
                        default:
                            fjaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!fjaVar2.z2);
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
                    fja fjaVar2 = fjaVar;
                    switch (b) {
                        case 0:
                            fjaVar2.z2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!fjaVar2.z2);
                            return;
                        default:
                            fjaVar2.z2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!fjaVar2.z2);
                            return;
                    }
                }
            });
            fja.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, zsb.I5, fjaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, rxe.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, fjaVar.H0);
        if (z) {
            xtb.h(zsb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new oia(fjaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new zha(fjaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, fjaVar.H0, fjaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(zsb.v0(zsb.eh, fjaVar.H0));
            a8Var3.setIconColor(zsb.v0(zsb.H6, fjaVar.H0));
        }
        a8Var3.j(ue6.M0(2131745303, null), 2131231515, null);
        a8Var3.setMinimumWidth(gl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, rxe.o(-1, 48));
        a8Var3.setOnClickListener(new yha(fjaVar, (byte) 2));
        a8 a8Var4 = new a8(0, fjaVar.H0, fjaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(zsb.v0(zsb.eh, fjaVar.H0));
            a8Var4.setIconColor(zsb.v0(zsb.H6, fjaVar.H0));
        }
        a8Var4.j(ue6.M0(2131745321, null), 2131232366, null);
        a8Var4.setMinimumWidth(gl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, rxe.o(-1, 48));
        a8Var4.setOnClickListener(new yha(fjaVar, (byte) 3));
        fja.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, zsb.I5, fjaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, rxe.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        fjaVar.A2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(2131755193);
        fjaVar.A2.setOutsideTouchable(true);
        fjaVar.A2.setClippingEnabled(true);
        fjaVar.A2.setInputMethodMode(2);
        fjaVar.A2.setSoftInputMode(0);
        fjaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = sja.a;
        SharedPreferences.Editor edit = fg7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
        fjaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        ij3Var.getLocationInWindow(iArr);
        if (fjaVar.d && (ov1Var = fjaVar.W1) != null && ov1Var.m1.getMeasuredHeight() > gl.M(58.0f)) {
            measuredHeight = ij3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - gl.M(2.0f);
        }
        fjaVar.A2.showAtLocation(ij3Var, 51, gl.M(8.0f) + ((ij3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        fjaVar.A2.b();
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
