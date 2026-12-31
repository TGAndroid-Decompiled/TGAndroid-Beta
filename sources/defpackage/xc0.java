package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.ProfileActivity;
public final class xc0 implements hm5 {
    public final byte a;
    public final Object b;

    public xc0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(thb thbVar, RectF rectF) {
        byte b = this.a;
        thbVar.b = true;
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        int i;
        float f;
        View view;
        byte b = this.a;
        float f2 = 1.0f;
        Object obj = this.b;
        switch (b) {
            case 0:
                ld0 ld0Var = (ld0) obj;
                Paint paint = ld0Var.b0;
                paint.setColor(ld0Var.getThemedColor(ave.U6));
                canvas.drawRect(rectF, paint);
                if (!ld0Var.W) {
                    cd0 cd0Var = ld0Var.a;
                    g65 g65Var = cd0Var.d;
                    g65 g65Var2 = cd0Var.e;
                    ld0 ld0Var2 = cd0Var.S;
                    if (cd0Var.h != null && !Float.isNaN(cd0Var.L)) {
                        canvas.save();
                        canvas.translate(cd0Var.J, cd0Var.K);
                        canvas.clipRect(0.0f, (-i) / 2.0f, cd0Var.getMeasuredWidth(), (((ld0Var2.d - ld0Var2.c) / 2.0f) * ld0Var2.I) + cd0Var.getMeasuredHeight());
                        float M = pm.M(50.0f);
                        if (cd0Var.f != 1.0f) {
                            g65Var2.c.setAlpha(255);
                            f = M;
                            cd0Var.a(canvas, cd0Var.H, cd0Var.I, f, cd0Var.y, g65Var2.c);
                        } else {
                            f = M;
                        }
                        g65Var.c.setAlpha((int) (cd0Var.f * 255.0f));
                        cd0Var.a(canvas, cd0Var.H, cd0Var.I, f, cd0Var.y, g65Var.c);
                        canvas.restore();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                zs0 zs0Var = (zs0) obj;
                RectF rectF2 = zs0Var.H;
                if (zs0Var.s == null) {
                    at0 at0Var = zs0Var.d;
                    pm0.a(at0Var, canvas, rectF, at0Var, zs0Var.c);
                    return;
                }
                zs0Var.p0(rectF2);
                canvas.save();
                canvas.clipRect(rectF2);
                at0 at0Var2 = zs0Var.d;
                o2a o2aVar = zs0Var.c;
                if (zs0Var.s != null) {
                    f2 = Math.min(1.0f, zs0Var.x / 0.22f);
                }
                pm0.b(at0Var2, canvas, rectF, at0Var2, o2aVar, (int) (f2 * 255.0f));
                canvas.restore();
                return;
            case 2:
                sy0 sy0Var = (sy0) obj;
                ViewGroup viewGroup = sy0Var.b;
                if (viewGroup != null && viewGroup.getVisibility() == 0 && viewGroup.getParent() == sy0Var.c) {
                    canvas.save();
                    canvas.translate(viewGroup.getX(), viewGroup.getY());
                    viewGroup.draw(canvas);
                    canvas.restore();
                    return;
                }
                return;
            case 3:
                ((ng1) obj).R(canvas, rectF);
                return;
            case 4:
                s12 s12Var = (s12) obj;
                Paint paint2 = s12Var.g4;
                if (s12Var.d != null) {
                    uz uzVar = s12Var.i3;
                    float f3 = uzVar.h;
                    float f4 = uzVar.u;
                    float f5 = uzVar.i;
                    float max = Math.max(f4, rectF.bottom);
                    if (max > f4 && f5 > f3) {
                        paint2.setColor(s12Var.i4);
                        paint2.setAlpha((int) (Color.alpha(s12Var.i4) * 1.0f));
                        canvas.drawRect(f3, f4, f5, max, paint2);
                    }
                    int childCount = s12Var.d.getChildCount();
                    for (int i2 = 0; i2 < childCount; i2++) {
                        View childAt = s12Var.d.getChildAt(i2);
                        if (childAt instanceof g12) {
                            g12 g12Var = (g12) childAt;
                            f12 f12Var = g12Var.L;
                            if (g12Var.getVisibility() == 0 && g12Var.getAlpha() > 0.0f) {
                                if (uzVar.m) {
                                    canvas.save();
                                    float f6 = uzVar.u;
                                    canvas.clipRect(uzVar.h, f6, uzVar.i, Math.max(f6, rectF.bottom));
                                    pm0.c(canvas, rectF, g12Var, f12Var);
                                    canvas.restore();
                                } else {
                                    pm0.c(canvas, rectF, g12Var, f12Var);
                                }
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                w34 w34Var = (w34) obj;
                n24 n24Var = w34Var.T;
                pm0.a(n24Var, canvas, rectF, n24Var, w34Var);
                q14 q14Var = w34Var.l0;
                pm0.a(q14Var, canvas, rectF, q14Var, w34Var);
                q14 q14Var2 = w34Var.H0;
                pm0.a(q14Var2, canvas, rectF, q14Var2, w34Var);
                return;
            case 6:
                ((vg6) obj).l0(canvas, rectF);
                return;
            case 7:
                PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) obj;
                rb9 rb9Var = premiumPreviewFragment.a;
                pm0.a(rb9Var, canvas, rectF, rb9Var, premiumPreviewFragment.h0);
                return;
            case 8:
                RectF rectF3 = ProfileActivity.o7;
                canvas.save();
                canvas.translate(-view.getScrollX(), -view.getScrollY());
                ((View) obj).draw(canvas);
                canvas.restore();
                return;
            case 9:
                RectF rectF4 = ProfileActivity.o7;
                jx8 jx8Var = ((ProfileActivity) obj).g1;
                int i3 = jx8.V;
                jx8Var.S = true;
                jx8Var.draw(canvas);
                jx8Var.S = false;
                return;
            case 10:
                fv8 fv8Var = (fv8) obj;
                pl0 pl0Var = fv8Var.V2;
                if (pl0Var != null) {
                    pl0Var.e(canvas, rectF);
                    return;
                }
                db9 db9Var = fv8Var.K2;
                if (db9Var != null) {
                    db9Var.e(canvas, rectF);
                    return;
                }
                return;
            case 11:
                u5a u5aVar = (u5a) obj;
                rb9 rb9Var2 = u5aVar.m1;
                pm0.b(rb9Var2, canvas, rectF, rb9Var2, u5aVar.b, 255);
                return;
            case 12:
                bia biaVar = (bia) obj;
                dha dhaVar = biaVar.z1;
                pm0.a(dhaVar, canvas, rectF, dhaVar, biaVar.b);
                return;
            case 13:
                wzf wzfVar = (wzf) obj;
                za zaVar = wzfVar.a;
                pm0.a(zaVar, canvas, rectF, zaVar, (ViewGroup) wzfVar.fragmentView);
                jzf jzfVar = wzfVar.e;
                if (jzfVar != null && wzfVar.n != null && jzfVar.getVisibility() == 0 && wzfVar.e.getAlpha() > 0.0f) {
                    int save = canvas.save();
                    canvas.translate(wzfVar.n.getX() + wzfVar.e.getLeft(), wzfVar.n.getY() + wzfVar.e.getTop());
                    canvas.concat(wzfVar.e.getMatrix());
                    if (wzfVar.e.getAlpha() < 1.0f) {
                        canvas.saveLayerAlpha(0.0f, 0.0f, wzfVar.e.getWidth(), wzfVar.e.getHeight(), (int) (wzfVar.e.getAlpha() * 255.0f));
                    }
                    wzfVar.e.draw(canvas);
                    canvas.restoreToCount(save);
                    return;
                }
                return;
            case 14:
                ((e3g) obj).w.draw(canvas);
                return;
            default:
                ((t3g) obj).r.draw(canvas);
                return;
        }
    }
}
