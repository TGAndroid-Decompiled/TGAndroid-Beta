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
        final xga xgaVar = (xga) this.b;
        mi3 mi3Var = xgaVar.o1;
        boolean z = xgaVar.c2;
        Activity activity = xgaVar.b2;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(xgaVar.getContext());
        linearLayout.setOrientation(1);
        if (xgaVar.I1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, xgaVar.J0);
            if (z) {
                nrb.h(pqb.Wg, xgaVar.J0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new gga(xgaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new sfa(xgaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final a8 a8Var = new a8(1, xgaVar.J0, xgaVar.getContext(), true, false);
            if (z) {
                a8Var.setTextColor(pqb.v0(pqb.eh, xgaVar.J0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var, que.o(-1, 48));
            a8Var.j(sc6.M0(2131745051, null), 0, null);
            xgaVar.D2 = true;
            a8Var.setChecked(true);
            final a8 a8Var2 = new a8(1, xgaVar.J0, xgaVar.getContext(), false, true);
            if (z) {
                a8Var2.setTextColor(pqb.v0(pqb.eh, xgaVar.J0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, que.o(-1, 48));
            a8Var2.j(sc6.M0(2131749054, null), 0, null);
            a8Var2.setChecked(!xgaVar.D2);
            a8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    a8 a8Var3 = a8Var2;
                    a8 a8Var4 = a8Var;
                    xga xgaVar2 = xgaVar;
                    switch (b) {
                        case 0:
                            xgaVar2.D2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!xgaVar2.D2);
                            return;
                        default:
                            xgaVar2.D2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!xgaVar2.D2);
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
                    xga xgaVar2 = xgaVar;
                    switch (b) {
                        case 0:
                            xgaVar2.D2 = true;
                            a8Var4.setChecked(true);
                            a8Var3.setChecked(!xgaVar2.D2);
                            return;
                        default:
                            xgaVar2.D2 = false;
                            a8Var4.setChecked(false);
                            a8Var3.setChecked(!xgaVar2.D2);
                            return;
                    }
                }
            });
            xga.R0(actionBarPopupWindow$ActionBarPopupWindowLayout, pqb.I5, xgaVar.J0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, que.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, xgaVar.J0);
        if (z) {
            nrb.h(pqb.Wg, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new gga(xgaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new sfa(xgaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        a8 a8Var3 = new a8(0, xgaVar.J0, xgaVar.getContext(), true, true);
        if (z) {
            a8Var3.setTextColor(pqb.v0(pqb.eh, xgaVar.J0));
            a8Var3.setIconColor(pqb.v0(pqb.H6, xgaVar.J0));
        }
        a8Var3.j(sc6.M0(2131745303, null), 2131231515, null);
        a8Var3.setMinimumWidth(gl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var3, que.o(-1, 48));
        a8Var3.setOnClickListener(new rfa(xgaVar, (byte) 2));
        a8 a8Var4 = new a8(0, xgaVar.J0, xgaVar.getContext(), true, true);
        if (z) {
            a8Var4.setTextColor(pqb.v0(pqb.eh, xgaVar.J0));
            a8Var4.setIconColor(pqb.v0(pqb.H6, xgaVar.J0));
        }
        a8Var4.j(sc6.M0(2131745321, null), 2131232366, null);
        a8Var4.setMinimumWidth(gl.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(a8Var4, que.o(-1, 48));
        a8Var4.setOnClickListener(new rfa(xgaVar, (byte) 3));
        xga.R0(actionBarPopupWindow$ActionBarPopupWindowLayout2, pqb.I5, xgaVar.J0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, que.o(-1, -2));
        m8 m8Var = new m8(linearLayout, -2, -2);
        xgaVar.E2 = m8Var;
        m8Var.b = false;
        m8Var.setAnimationStyle(2131755193);
        xgaVar.E2.setOutsideTouchable(true);
        xgaVar.E2.setClippingEnabled(true);
        xgaVar.E2.setInputMethodMode(2);
        xgaVar.E2.setSoftInputMode(0);
        xgaVar.E2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = kha.a;
        SharedPreferences.Editor edit = ce7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), Integer.MIN_VALUE));
        xgaVar.E2.setFocusable(true);
        int[] iArr = new int[2];
        mi3Var.getLocationInWindow(iArr);
        if (xgaVar.d && (cv1Var = xgaVar.a2) != null && cv1Var.m1.getMeasuredHeight() > gl.M(58.0f)) {
            measuredHeight = mi3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - gl.M(2.0f);
        }
        xgaVar.E2.showAtLocation(mi3Var, 51, gl.M(8.0f) + ((mi3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        xgaVar.E2.b();
        try {
            mi3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ys.onLongClick(android.view.View):boolean");
    }
}
