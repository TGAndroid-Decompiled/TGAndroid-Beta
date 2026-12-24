package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ArticleViewer$WindowView;
import org.telegram.ui.o;
public final class zx implements Runnable {
    public final byte a;
    public final o b;

    public zx(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override
    public final void run() {
        ArticleViewer$WindowView articleViewer$WindowView;
        m6c m6cVar;
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                if (oVar.O0 && (articleViewer$WindowView = oVar.j0) != null) {
                    oVar.O0 = false;
                    if (oVar.b != null) {
                        try {
                            articleViewer$WindowView.performHapticFeedback(0, 2);
                        } catch (Exception unused) {
                        }
                        oVar.X(((a6c) oVar.b.i).b);
                        oVar.b = null;
                        oVar.d = null;
                        View view = oVar.f;
                        if (view != null) {
                            view.invalidate();
                            return;
                        }
                        return;
                    }
                    View view2 = oVar.f;
                    if (view2 != null && oVar.T0.e0(view2)) {
                        if (oVar.f.getTag() != null && oVar.f.getTag() == "bottomSheet" && (m6cVar = oVar.U0) != null) {
                            m6cVar.k0();
                        } else {
                            oVar.T0.k0();
                        }
                        if (oVar.T0.w()) {
                            try {
                                oVar.j0.performHapticFeedback(0, 2);
                                return;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                        return;
                    } else if (oVar.d != null && oVar.f != null) {
                        try {
                            oVar.j0.performHapticFeedback(0, 2);
                        } catch (Exception unused3) {
                        }
                        int[] iArr = new int[2];
                        oVar.f.getLocationInWindow(iArr);
                        int M = (iArr[1] + oVar.e) - cn.M(54.0f);
                        if (M < 0) {
                            M = 0;
                        }
                        oVar.f.invalidate();
                        oVar.h = true;
                        View view3 = oVar.f;
                        o8 o8Var = oVar.L;
                        if (o8Var != null && o8Var.isShowing()) {
                            oVar.L.d(true);
                        } else {
                            if (oVar.F0 == null) {
                                oVar.H0 = new Rect();
                                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(oVar.P, null);
                                oVar.F0 = actionBarPopupWindow$ActionBarPopupWindowLayout;
                                actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
                                oVar.F0.setBackgroundDrawable(oVar.P.getResources().getDrawable(2131231794));
                                oVar.F0.setAnimationEnabled(false);
                                oVar.F0.setOnTouchListener(new c7(oVar, (byte) 1));
                                oVar.F0.setDispatchKeyEventListener(new yu(oVar));
                                oVar.F0.setShownFromBottom(false);
                                TextView textView = new TextView(oVar.P);
                                oVar.G0 = textView;
                                int i = l8c.c6;
                                l4a d0 = l8c.d0(l8c.v0(null, i, false), 2, -1);
                                j9c M2 = n9c.M(i);
                                textView.setBackground(d0);
                                n9c.j(textView, d0, null, M2, null);
                                oVar.G0.setGravity(16);
                                oVar.G0.setPadding(cn.M(20.0f), 0, cn.M(20.0f), 0);
                                oVar.G0.setTextSize(1, 15.0f);
                                oVar.G0.setTypeface(cn.o());
                                oVar.G0.setText(xo6.M0(2131751690, null).toUpperCase());
                                oVar.G0.setOnClickListener(new xu(oVar, (byte) 5));
                                oVar.F0.addView(oVar.G0, mgf.c(48.0f, -2));
                                o8 o8Var2 = new o8(oVar.F0, -2, -2);
                                oVar.L = o8Var2;
                                o8Var2.b = false;
                                o8Var2.setAnimationStyle(2131755192);
                                oVar.L.setOutsideTouchable(true);
                                oVar.L.setClippingEnabled(true);
                                oVar.L.setInputMethodMode(2);
                                oVar.L.setSoftInputMode(0);
                                oVar.L.getContentView().setFocusableInTouchMode(true);
                                oVar.L.setOnDismissListener(new z6(oVar, (byte) 1));
                            }
                            n9c.X(oVar.G0, l8c.y8, null);
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = oVar.F0;
                            if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
                                n9c.h(l8c.A8, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                            }
                            oVar.F0.measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), Integer.MIN_VALUE));
                            oVar.L.setFocusable(true);
                            oVar.L.showAtLocation(view3, 48, 0, M);
                            oVar.L.h();
                        }
                        oVar.y0[0].b.setLayoutFrozen(true);
                        oVar.y0[0].b.setLayoutFrozen(false);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                zx zxVar = oVar.P0;
                if (zxVar == null) {
                    zxVar = new zx(oVar, (byte) 0);
                    oVar.P0 = zxVar;
                }
                ArticleViewer$WindowView articleViewer$WindowView2 = oVar.j0;
                if (articleViewer$WindowView2 != null) {
                    articleViewer$WindowView2.postDelayed(zxVar, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                    return;
                }
                return;
        }
    }
}
