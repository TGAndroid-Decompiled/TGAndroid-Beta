package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class xt implements View.OnLongClickListener {
    public final byte a;
    public final Object b;

    public xt(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final boolean a(View view) {
        int measuredHeight;
        hw1 hw1Var;
        final gma gmaVar = (gma) this.b;
        kk3 kk3Var = gmaVar.k1;
        boolean z = gmaVar.Y1;
        Activity activity = gmaVar.X1;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(gmaVar.getContext());
        linearLayout.setOrientation(1);
        if (gmaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, gmaVar.H0);
            if (z) {
                hxb.h(jwb.Ug, gmaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new ola(gmaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ala(gmaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, gmaVar.H0, gmaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(jwb.w0(jwb.ch, gmaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, b1f.o(-1, 48));
            c8Var.k(jh6.M0(2131744981, null), 0, null);
            gmaVar.z2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, gmaVar.H0, gmaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(jwb.w0(jwb.ch, gmaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, b1f.o(-1, 48));
            c8Var2.k(jh6.M0(2131749038, null), 0, null);
            c8Var2.setChecked(!gmaVar.z2);
            c8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    gma gmaVar2 = gmaVar;
                    switch (b) {
                        case 0:
                            gmaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!gmaVar2.z2);
                            return;
                        default:
                            gmaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!gmaVar2.z2);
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
                    gma gmaVar2 = gmaVar;
                    switch (b) {
                        case 0:
                            gmaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!gmaVar2.z2);
                            return;
                        default:
                            gmaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!gmaVar2.z2);
                            return;
                    }
                }
            });
            gma.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, jwb.I5, gmaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, b1f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, gmaVar.H0);
        if (z) {
            hxb.h(jwb.Ug, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new ola(gmaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new ala(gmaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, gmaVar.H0, gmaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(jwb.w0(jwb.ch, gmaVar.H0));
            c8Var3.setIconColor(jwb.w0(jwb.H6, gmaVar.H0));
        }
        c8Var3.k(jh6.M0(2131745233, null), 2131231515, null);
        c8Var3.setMinimumWidth(am.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, b1f.o(-1, 48));
        c8Var3.setOnClickListener(new zka(gmaVar, (byte) 2));
        c8 c8Var4 = new c8(0, gmaVar.H0, gmaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(jwb.w0(jwb.ch, gmaVar.H0));
            c8Var4.setIconColor(jwb.w0(jwb.H6, gmaVar.H0));
        }
        c8Var4.k(jh6.M0(2131745251, null), 2131232368, null);
        c8Var4.setMinimumWidth(am.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, b1f.o(-1, 48));
        c8Var4.setOnClickListener(new zka(gmaVar, (byte) 3));
        gma.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, jwb.I5, gmaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, b1f.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        gmaVar.A2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(2131755193);
        gmaVar.A2.setOutsideTouchable(true);
        gmaVar.A2.setClippingEnabled(true);
        gmaVar.A2.setInputMethodMode(2);
        gmaVar.A2.setSoftInputMode(0);
        gmaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = uma.a;
        SharedPreferences.Editor edit = li7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(am.M(1000.0f), Integer.MIN_VALUE));
        gmaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        kk3Var.getLocationInWindow(iArr);
        if (gmaVar.d && (hw1Var = gmaVar.W1) != null && hw1Var.m1.getMeasuredHeight() > am.M(58.0f)) {
            measuredHeight = kk3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - am.M(2.0f);
        }
        gmaVar.A2.showAtLocation(kk3Var, 51, am.M(8.0f) + ((kk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        gmaVar.A2.b();
        try {
            kk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt.onLongClick(android.view.View):boolean");
    }
}
