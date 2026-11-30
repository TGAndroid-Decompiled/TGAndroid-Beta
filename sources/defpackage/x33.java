package defpackage;

import android.content.SharedPreferences;
import android.view.ScaleGestureDetector;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;
import org.telegram.ui.Components.Crop.CropAreaView;
public final class x33 implements ScaleGestureDetector.OnScaleGestureListener {
    public final byte a;
    public final Object b;

    public x33(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public final void b() {
        float f;
        zm4 zm4Var = (zm4) this.b;
        WindowManager.LayoutParams layoutParams = zm4Var.f;
        int i = (int) (zm4Var.i() * zm4Var.C);
        layoutParams.width = i;
        zm4Var.A = i;
        th8 th8Var = zm4Var.b;
        int T = th8Var.T();
        int o0 = th8Var.o0();
        if (T > 0 && o0 > 0) {
            f = o0 / T;
        } else {
            f = 0.5625f;
        }
        int j = (int) (((int) (zm4.j(f) * f)) * zm4Var.C);
        layoutParams.height = j;
        zm4Var.B = j;
        zm4Var.v();
        zm4Var.a.b.d();
    }

    @Override
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        int i;
        float f;
        int i2;
        float n;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
                    return false;
                }
                m43 m43Var = ((y33) obj).b;
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                CropAreaView cropAreaView = m43Var.a;
                ImageView imageView = m43Var.b;
                if (m43Var.G) {
                    return true;
                }
                float f2 = m43Var.M.e;
                if (f2 * scaleFactor > 30.0f) {
                    scaleFactor = 30.0f / f2;
                }
                if (!m43Var.r) {
                    i = hl.m;
                } else {
                    i = 0;
                }
                m43Var.M.f(scaleFactor, m43Var.M.b() * ((focusX - (imageView.getWidth() / 2)) / cropAreaView.getCropWidth()), m43Var.M.a() * (se4.y((imageView.getHeight() - m43Var.E) - i, m43Var.F, 2.0f, focusY) / cropAreaView.getCropHeight()));
                m43Var.r(false);
                return true;
            default:
                zm4 zm4Var = (zm4) obj;
                zm4Var.C = xxe.a(scaleGestureDetector.getScaleFactor() * zm4Var.C, 0.75f, zm4Var.D);
                zm4Var.A = (int) (zm4Var.i() * zm4Var.C);
                th8 th8Var = zm4Var.b;
                int T = th8Var.T();
                int o0 = th8Var.o0();
                if (T > 0 && o0 > 0) {
                    f = o0 / T;
                } else {
                    f = 0.5625f;
                }
                zm4Var.B = (int) (((int) (zm4.j(f) * f)) * zm4Var.C);
                hl.d3(new qm4(this, (byte) 1));
                if (scaleGestureDetector.getFocusX() >= hl.q.x / 2.0f) {
                    n = (i2 - zm4Var.A) - zm4.n();
                } else {
                    n = zm4.n();
                }
                pta ptaVar = zm4Var.G;
                if (!ptaVar.f) {
                    ptaVar.b = zm4Var.E;
                    ptaVar.c = true;
                    ptaVar.m.i = n;
                } else {
                    ptaVar.m.i = n;
                }
                ptaVar.h();
                float focusY2 = scaleGestureDetector.getFocusY();
                float f3 = zm4Var.B;
                float e = zm4.e(focusY2 - (f3 / 2.0f), f3);
                pta ptaVar2 = zm4Var.H;
                if (!ptaVar2.f) {
                    ptaVar2.b = zm4Var.F;
                    ptaVar2.c = true;
                    ptaVar2.m.i = e;
                } else {
                    ptaVar2.m.i = e;
                }
                ptaVar2.h();
                return true;
        }
    }

    @Override
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        float f;
        switch (this.a) {
            case 0:
                break;
            default:
                zm4 zm4Var = (zm4) this.b;
                WindowManager.LayoutParams layoutParams = zm4Var.f;
                th8 th8Var = zm4Var.b;
                if (zm4Var.u) {
                    zm4Var.u = false;
                    zm4Var.R = false;
                    th8Var.S();
                    hl.r(zm4Var.T);
                }
                zm4Var.v = true;
                layoutParams.width = (int) (zm4Var.i() * zm4Var.D);
                int T = th8Var.T();
                int o0 = th8Var.o0();
                if (T > 0 && o0 > 0) {
                    f = o0 / T;
                } else {
                    f = 0.5625f;
                }
                layoutParams.height = (int) (((int) (zm4.j(f) * f)) * zm4Var.D);
                zm4Var.v();
                break;
        }
        return true;
    }

    @Override
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        switch (this.a) {
            case 0:
                return;
            default:
                zm4 zm4Var = (zm4) this.b;
                zh4 K = zh4.K(zm4Var.d);
                ((SharedPreferences) K.b).edit().putFloat("scale_factor", zm4Var.C).apply();
                if (!zm4Var.G.f && !zm4Var.H.f) {
                    b();
                    return;
                }
                ArrayList arrayList = new ArrayList();
                um4 um4Var = new um4(this, arrayList);
                pta ptaVar = zm4Var.G;
                if (!ptaVar.f) {
                    arrayList.add(ptaVar);
                } else {
                    ptaVar.a(um4Var);
                }
                pta ptaVar2 = zm4Var.H;
                if (!ptaVar2.f) {
                    arrayList.add(ptaVar2);
                    return;
                } else {
                    ptaVar2.a(um4Var);
                    return;
                }
        }
    }

    private final void a(ScaleGestureDetector scaleGestureDetector) {
    }
}
