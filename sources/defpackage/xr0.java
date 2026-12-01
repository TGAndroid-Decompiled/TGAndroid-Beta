package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class xr0 implements zl5 {
    public final byte a;
    public final Object b;

    public xr0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(tjb tjbVar, RectF rectF) {
        byte b = this.a;
        tjbVar.b = true;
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
                cs0Var.h0(rectF2);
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
                x34 x34Var = (x34) obj;
                k24 k24Var = x34Var.Q;
                fl0.a(k24Var, canvas, rectF, k24Var, x34Var);
                a14 a14Var = x34Var.i0;
                fl0.a(a14Var, canvas, rectF, a14Var, x34Var);
                f14 f14Var = x34Var.E0;
                fl0.a(f14Var, canvas, rectF, f14Var, x34Var);
                return;
            case 5:
                ((bg6) obj).d0(canvas, rectF);
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                tb9 tb9Var = premiumPreviewFragment.a;
                fl0.a(tb9Var, canvas, rectF, tb9Var, premiumPreviewFragment.e0);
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
                ax8 ax8Var = ((ProfileActivity) obj).d1;
                int i2 = ax8.R;
                ax8Var.P = true;
                ax8Var.draw(canvas);
                ax8Var.P = false;
                return;
            case 9:
                ru8 ru8Var = (ru8) obj;
                kk0 kk0Var = ru8Var.S2;
                if (kk0Var != null) {
                    kk0Var.e(canvas, rectF);
                    return;
                }
                fb9 fb9Var = ru8Var.H2;
                if (fb9Var != null) {
                    fb9Var.e(canvas, rectF);
                    return;
                }
                return;
            case 10:
                l6a l6aVar = (l6a) obj;
                tb9 tb9Var2 = l6aVar.j1;
                fl0.b(tb9Var2, canvas, rectF, tb9Var2, l6aVar.b, 255);
                return;
            case 11:
                ija ijaVar = (ija) obj;
                iia iiaVar = ijaVar.w1;
                fl0.a(iiaVar, canvas, rectF, iiaVar, ijaVar.b);
                return;
            default:
                cwc cwcVar = (cwc) obj;
                va vaVar = cwcVar.a;
                fl0.a(vaVar, canvas, rectF, vaVar, (ViewGroup) cwcVar.fragmentView);
                qvc qvcVar = cwcVar.e;
                if (qvcVar != null && cwcVar.n != null && qvcVar.getVisibility() == 0 && cwcVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(cwcVar.n.getX() + cwcVar.e.getLeft(), cwcVar.n.getY() + cwcVar.e.getTop());
                    canvas.concat(cwcVar.e.getMatrix());
                    if (cwcVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, cwcVar.e.getWidth(), cwcVar.e.getHeight(), (int) (cwcVar.e.getAlpha() * 255.0f));
                    }
                    cwcVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
        }
    }
}
