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
    public final void a(qjb qjbVar, RectF rectF) {
        byte b = this.a;
        qjbVar.b = true;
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
                w34 w34Var = (w34) obj;
                j24 j24Var = w34Var.Q;
                fl0.a(j24Var, canvas, rectF, j24Var, w34Var);
                z04 z04Var = w34Var.i0;
                fl0.a(z04Var, canvas, rectF, z04Var, w34Var);
                e14 e14Var = w34Var.E0;
                fl0.a(e14Var, canvas, rectF, e14Var, w34Var);
                return;
            case 5:
                ((ag6) obj).d0(canvas, rectF);
                return;
            case 6:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                qb9 qb9Var = premiumPreviewFragment.a;
                fl0.a(qb9Var, canvas, rectF, qb9Var, premiumPreviewFragment.e0);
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
                xw8 xw8Var = ((ProfileActivity) obj).d1;
                int i2 = xw8.R;
                xw8Var.P = true;
                xw8Var.draw(canvas);
                xw8Var.P = false;
                return;
            case 9:
                ou8 ou8Var = (ou8) obj;
                kk0 kk0Var = ou8Var.S2;
                if (kk0Var != null) {
                    kk0Var.e(canvas, rectF);
                    return;
                }
                cb9 cb9Var = ou8Var.H2;
                if (cb9Var != null) {
                    cb9Var.e(canvas, rectF);
                    return;
                }
                return;
            case 10:
                i6a i6aVar = (i6a) obj;
                qb9 qb9Var2 = i6aVar.j1;
                fl0.b(qb9Var2, canvas, rectF, qb9Var2, i6aVar.b, 255);
                return;
            case 11:
                fja fjaVar = (fja) obj;
                fia fiaVar = fjaVar.w1;
                fl0.a(fiaVar, canvas, rectF, fiaVar, fjaVar.b);
                return;
            default:
                zvc zvcVar = (zvc) obj;
                va vaVar = zvcVar.a;
                fl0.a(vaVar, canvas, rectF, vaVar, (ViewGroup) zvcVar.fragmentView);
                nvc nvcVar = zvcVar.e;
                if (nvcVar != null && zvcVar.n != null && nvcVar.getVisibility() == 0 && zvcVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(zvcVar.n.getX() + zvcVar.e.getLeft(), zvcVar.n.getY() + zvcVar.e.getTop());
                    canvas.concat(zvcVar.e.getMatrix());
                    if (zvcVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, zvcVar.e.getWidth(), zvcVar.e.getHeight(), (int) (zvcVar.e.getAlpha() * 255.0f));
                    }
                    zvcVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
        }
    }
}
