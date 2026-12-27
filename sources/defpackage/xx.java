package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ArticleViewer$WindowView;
import org.telegram.ui.o;
public final class xx implements Runnable {
    public final byte a;
    public final o b;

    public xx(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override
    public final void run() {
        ArticleViewer$WindowView articleViewer$WindowView;
        qpd qpdVar;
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
                        oVar.X(((epd) oVar.b.i).b);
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
                        if (oVar.f.getTag() != null && oVar.f.getTag() == "bottomSheet" && (qpdVar = oVar.U0) != null) {
                            qpdVar.k0();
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
                        int M = (iArr[1] + oVar.e) - an.M(54.0f);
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
                                actionBarPopupWindow$ActionBarPopupWindowLayout.setPadding(an.M(1.0f), an.M(1.0f), an.M(1.0f), an.M(1.0f));
                                oVar.F0.setBackgroundDrawable(oVar.P.getResources().getDrawable(2131231794));
                                oVar.F0.setAnimationEnabled(false);
                                oVar.F0.setOnTouchListener(new c7(oVar, (byte) 1));
                                oVar.F0.setDispatchKeyEventListener(new wu(oVar));
                                oVar.F0.setShownFromBottom(false);
                                TextView textView = new TextView(oVar.P);
                                oVar.G0 = textView;
                                int i = ord.c6;
                                e4a d0 = ord.d0(ord.v0(null, i, false), 2, -1);
                                msd M2 = qsd.M(i);
                                textView.setBackground(d0);
                                qsd.j(textView, d0, null, M2, null);
                                oVar.G0.setGravity(16);
                                oVar.G0.setPadding(an.M(20.0f), 0, an.M(20.0f), 0);
                                oVar.G0.setTextSize(1, 15.0f);
                                oVar.G0.setTypeface(an.o());
                                oVar.G0.setText(qo6.M0(2131751690, null).toUpperCase());
                                oVar.G0.setOnClickListener(new vu(oVar, (byte) 5));
                                oVar.F0.addView(oVar.G0, tzg.c(48.0f, -2));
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
                            qsd.X(oVar.G0, ord.y8, null);
                            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = oVar.F0;
                            if (actionBarPopupWindow$ActionBarPopupWindowLayout2 != null) {
                                qsd.h(ord.A8, null, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                            }
                            oVar.F0.measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), Integer.MIN_VALUE));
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
                xx xxVar = oVar.P0;
                if (xxVar == null) {
                    xxVar = new xx(oVar, (byte) 0);
                    oVar.P0 = xxVar;
                }
                ArticleViewer$WindowView articleViewer$WindowView2 = oVar.j0;
                if (articleViewer$WindowView2 != null) {
                    articleViewer$WindowView2.postDelayed(xxVar, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                    return;
                }
                return;
        }
    }
}
