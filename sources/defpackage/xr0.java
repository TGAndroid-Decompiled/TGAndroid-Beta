package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class xr0 implements yl5 {
    public final byte a;
    public final Object b;

    public xr0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(ujb ujbVar, RectF rectF) {
        byte b = this.a;
        ujbVar.b = true;
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        float min;
        View view;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                cs0 cs0Var = (cs0) obj;
                RectF rectF2 = cs0Var.E;
                if (cs0Var.s == null) {
                    ds0 ds0Var = cs0Var.d;
                    fl0.a(ds0Var, canvas, rectF, ds0Var, cs0Var.c);
                    return;
                }
                cs0Var.i0(rectF2);
                canvas.save();
                canvas.clipRect(rectF2);
                ds0 ds0Var2 = cs0Var.d;
                rt rtVar = cs0Var.c;
                if (cs0Var.s == null) {
                    min = 1.0f;
                } else {
                    min = Math.min(1.0f, cs0Var.x / 0.22f);
                }
                fl0.b(ds0Var2, canvas, rectF, ds0Var2, rtVar, (int) (min * 255.0f));
                canvas.restore();
                return;
            case 1:
                yx0 yx0Var = (yx0) obj;
                ViewGroup viewGroup = yx0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == yx0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 2:
                ((ig1) obj).X(canvas, rectF);
                return;
            case 3:
                j22 j22Var = (j22) obj;
                Paint paint = j22Var.d4;
                if (j22Var.d != null) {
                    ky kyVar = j22Var.f3;
                    float f = kyVar.h;
                    float f2 = kyVar.u;
                    float f3 = kyVar.i;
                    float max = Math.max(f2, rectF.bottom);
                    if (max > f2 && f3 > f) {
                        paint.setColor(j22Var.f4);
                        paint.setAlpha((int) (Color.alpha(j22Var.f4) * 1.0f));
                        canvas.drawRect(f, f2, f3, max, paint);
                    }
                    int childCount = j22Var.d.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = j22Var.d.getChildAt(i);
                        if (childAt instanceof x12) {
                            x12 x12Var = (x12) childAt;
                            w12 w12Var = x12Var.I;
                            if (x12Var.getVisibility() == 0 && x12Var.getAlpha() > 0.0f) {
                                if (kyVar.m) {
                                    canvas.save();
                                    float f4 = kyVar.u;
                                    canvas.clipRect(kyVar.h, f4, kyVar.i, Math.max(f4, rectF.bottom));
                                    fl0.c(canvas, rectF, x12Var, w12Var);
                                    canvas.restore();
                                } else {
                                    fl0.c(canvas, rectF, x12Var, w12Var);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 4:
                w34 w34Var = (w34) obj;
                j24 j24Var = w34Var.Q;
                fl0.a(j24Var, canvas, rectF, j24Var, w34Var);
                z04 z04Var = w34Var.i0;
                fl0.a(z04Var, canvas, rectF, z04Var, w34Var);
                e14 e14Var = w34Var.E0;
                fl0.a(e14Var, canvas, rectF, e14Var, w34Var);
                return;
            case 5:
                ((ag6) obj).e0(canvas, rectF);
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                ub9 ub9Var = premiumPreviewFragment.a;
                fl0.a(ub9Var, canvas, rectF, ub9Var, premiumPreviewFragment.e0);
                return;
            case 7:
                RectF rectF3 = ProfileActivity.Z6;
                canvas.save();
                canvas.translate(-view.getScrollX(), -view.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                return;
            case 8:
                RectF rectF4 = ProfileActivity.Z6;
                bx8 bx8Var = ((ProfileActivity) obj).d1;
                int i2 = bx8.R;
                bx8Var.P = true;
                bx8Var.draw(canvas);
                bx8Var.P = false;
                return;
            case 9:
                su8 su8Var = (su8) obj;
                kk0 kk0Var = su8Var.S2;
                if (kk0Var != null) {
                    kk0Var.e(canvas, rectF);
                    return;
                }
                gb9 gb9Var = su8Var.H2;
                if (gb9Var != null) {
                    gb9Var.e(canvas, rectF);
                    return;
                }
                return;
            case 10:
                m6a m6aVar = (m6a) obj;
                ub9 ub9Var2 = m6aVar.j1;
                fl0.b(ub9Var2, canvas, rectF, ub9Var2, m6aVar.b, 255);
                return;
            case 11:
                jja jjaVar = (jja) obj;
                jia jiaVar = jjaVar.w1;
                fl0.a(jiaVar, canvas, rectF, jiaVar, jjaVar.b);
                return;
            default:
                dwc dwcVar = (dwc) obj;
                va vaVar = dwcVar.a;
                fl0.a(vaVar, canvas, rectF, vaVar, (ViewGroup) dwcVar.fragmentView);
                rvc rvcVar = dwcVar.e;
                if (rvcVar != null && dwcVar.n != null && rvcVar.getVisibility() == 0 && dwcVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(dwcVar.n.getX() + dwcVar.e.getLeft(), dwcVar.n.getY() + dwcVar.e.getTop());
                    canvas.concat(dwcVar.e.getMatrix());
                    if (dwcVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, dwcVar.e.getWidth(), dwcVar.e.getHeight(), (int) (dwcVar.e.getAlpha() * 255.0f));
                    }
                    dwcVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
        }
    }
}
