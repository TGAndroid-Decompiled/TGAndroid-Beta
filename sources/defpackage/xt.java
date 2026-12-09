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
        kw1 kw1Var;
        final nma nmaVar = (nma) this.b;
        lk3 lk3Var = nmaVar.k1;
        boolean z = nmaVar.Y1;
        Activity activity = nmaVar.X1;
        if (activity == null) {
            return false;
        }
        LinearLayout linearLayout = new LinearLayout(nmaVar.getContext());
        linearLayout.setOrientation(1);
        if (nmaVar.E1 != null) {
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, nmaVar.H0);
            if (z) {
                lxb.h(nwb.Ug, nmaVar.H0, actionBarPopupWindow$ActionBarPopupWindowLayout);
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.setAnimationEnabled(false);
            actionBarPopupWindow$ActionBarPopupWindowLayout.setOnTouchListener(new vla(nmaVar, (byte) 0));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new hla(nmaVar, (byte) 2));
            actionBarPopupWindow$ActionBarPopupWindowLayout.setShownFromBottom(false);
            final c8 c8Var = new c8(1, nmaVar.H0, nmaVar.getContext(), true, false);
            if (z) {
                c8Var.setTextColor(nwb.w0(nwb.ch, nmaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var, k1f.o(-1, 48));
            c8Var.k(kh6.M0(2131744995, null), 0, null);
            nmaVar.z2 = true;
            c8Var.setChecked(true);
            final c8 c8Var2 = new c8(1, nmaVar.H0, nmaVar.getContext(), false, true);
            if (z) {
                c8Var2.setTextColor(nwb.w0(nwb.ch, nmaVar.H0));
            }
            actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, k1f.o(-1, 48));
            c8Var2.k(kh6.M0(2131749046, null), 0, null);
            c8Var2.setChecked(!nmaVar.z2);
            c8Var.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view2) {
                    byte b = r4;
                    c8 c8Var3 = c8Var2;
                    c8 c8Var4 = c8Var;
                    nma nmaVar2 = nmaVar;
                    switch (b) {
                        case 0:
                            nmaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!nmaVar2.z2);
                            return;
                        default:
                            nmaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!nmaVar2.z2);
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
                    nma nmaVar2 = nmaVar;
                    switch (b) {
                        case 0:
                            nmaVar2.z2 = true;
                            c8Var4.setChecked(true);
                            c8Var3.setChecked(!nmaVar2.z2);
                            return;
                        default:
                            nmaVar2.z2 = false;
                            c8Var4.setChecked(false);
                            c8Var3.setChecked(!nmaVar2.z2);
                            return;
                    }
                }
            });
            nma.L0(actionBarPopupWindow$ActionBarPopupWindowLayout, nwb.I5, nmaVar.H0);
            linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout, k1f.k(0.0f, 0.0f, 0.0f, -8.0f, -1, -2));
        }
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(activity, nmaVar.H0);
        if (z) {
            lxb.h(nwb.Ug, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setAnimationEnabled(false);
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setOnTouchListener(new vla(nmaVar, (byte) 1));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setDispatchKeyEventListener(new hla(nmaVar, (byte) 3));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.setShownFromBottom(false);
        c8 c8Var3 = new c8(0, nmaVar.H0, nmaVar.getContext(), true, true);
        if (z) {
            c8Var3.setTextColor(nwb.w0(nwb.ch, nmaVar.H0));
            c8Var3.setIconColor(nwb.w0(nwb.H6, nmaVar.H0));
        }
        c8Var3.k(kh6.M0(2131745247, null), 2131231515, null);
        c8Var3.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var3, k1f.o(-1, 48));
        c8Var3.setOnClickListener(new gla(nmaVar, (byte) 2));
        c8 c8Var4 = new c8(0, nmaVar.H0, nmaVar.getContext(), true, true);
        if (z) {
            c8Var4.setTextColor(nwb.w0(nwb.ch, nmaVar.H0));
            c8Var4.setIconColor(nwb.w0(nwb.H6, nmaVar.H0));
        }
        c8Var4.k(kh6.M0(2131745265, null), 2131232368, null);
        c8Var4.setMinimumWidth(bm.M(196.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout2.a(c8Var4, k1f.o(-1, 48));
        c8Var4.setOnClickListener(new gla(nmaVar, (byte) 3));
        nma.L0(actionBarPopupWindow$ActionBarPopupWindowLayout2, nwb.I5, nmaVar.H0);
        linearLayout.addView(actionBarPopupWindow$ActionBarPopupWindowLayout2, k1f.o(-1, -2));
        o8 o8Var = new o8(linearLayout, -2, -2);
        nmaVar.A2 = o8Var;
        o8Var.b = false;
        o8Var.setAnimationStyle(2131755193);
        nmaVar.A2.setOutsideTouchable(true);
        nmaVar.A2.setClippingEnabled(true);
        nmaVar.A2.setInputMethodMode(2);
        nmaVar.A2.setSoftInputMode(0);
        nmaVar.A2.getContentView().setFocusableInTouchMode(true);
        boolean z2 = bna.a;
        SharedPreferences.Editor edit = xi7.e1().edit();
        edit.putInt("scheduledOrNoSoundHintShows", 3);
        edit.apply();
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), Integer.MIN_VALUE));
        nmaVar.A2.setFocusable(true);
        int[] iArr = new int[2];
        lk3Var.getLocationInWindow(iArr);
        if (nmaVar.d && (kw1Var = nmaVar.W1) != null && kw1Var.m1.getMeasuredHeight() > bm.M(58.0f)) {
            measuredHeight = lk3Var.getMeasuredHeight() + iArr[1];
        } else {
            measuredHeight = (iArr[1] - linearLayout.getMeasuredHeight()) - bm.M(2.0f);
        }
        nmaVar.A2.showAtLocation(lk3Var, 51, bm.M(8.0f) + ((lk3Var.getMeasuredWidth() + iArr[0]) - linearLayout.getMeasuredWidth()), measuredHeight);
        nmaVar.A2.b();
        try {
            lk3Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        return true;
    }

    @Override
    public final boolean onLongClick(android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt.onLongClick(android.view.View):boolean");
    }
}
