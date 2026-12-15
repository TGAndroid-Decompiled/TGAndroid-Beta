package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class z34 extends eu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final b44 S;

    public z34(b44 b44Var) {
        this.S = b44Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        boolean z2;
        int i3;
        b44 b44Var = this.S;
        o54 o54Var = b44Var.p3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z3 = true;
        if (arrayList.size() > 4 && goa.o() != 0 && ye6.e(16388)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (o54Var.v2 > 0 && SystemClock.elapsedRealtime() - o54Var.v2 < b44Var.G1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                x44 x44Var = (x44) this.P.get(i4);
                if (x44Var.h != 0.0f || x44Var.n != null || ((i3 = x44Var.a) > o54Var.t2 && i3 < o54Var.u2 && z2)) {
                    break;
                }
            }
        }
        z3 = z;
        if (z3) {
            i(System.currentTimeMillis());
            d(canvas, 1.0f);
            k();
            return;
        }
        super.a(canvas, j, i, i2, 1.0f);
    }

    @Override
    public final void c(Canvas canvas) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size()) {
                x44 x44Var = (x44) arrayList.get(i);
                qm qmVar = x44Var.b;
                if (qmVar != null) {
                    ut5 ut5Var = x44Var.f[this.L];
                    hm hmVar = qmVar.k;
                    if (hmVar != null) {
                        hmVar.setAlpha(qmVar.l);
                        qmVar.k.h(canvas, ut5Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void d(Canvas canvas, float f) {
        int i;
        float f2;
        qm qmVar;
        float f3;
        int i2;
        b44 b44Var = this.S;
        o54 o54Var = b44Var.p3;
        if (this.P != null) {
            canvas.save();
            float f4 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f5 = f;
            while (i3 < this.P.size()) {
                x44 x44Var = (x44) this.P.get(i3);
                if (x44Var.getSpan() == null || (qmVar = (qm) o54Var.e2.get(x44Var.d.getDocumentId())) == null) {
                    i = i3;
                    f2 = f4;
                } else {
                    int height = (int) (x44Var.getHeight() * 0.03f);
                    Rect rect = bm.Q;
                    rect.set(x44Var.getPaddingLeft() + x44Var.getLeft(), height, x44Var.getRight() - x44Var.getPaddingRight(), ((x44Var.getMeasuredHeight() + height) - x44Var.getPaddingBottom()) - x44Var.getPaddingTop());
                    float f6 = x44Var.h;
                    if (f6 != f4) {
                        f3 = (((1.0f - f6) * 0.2f) + 0.8f) * 1.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    if (o54Var.v2 > 0) {
                        i = i3;
                        if (SystemClock.elapsedRealtime() - o54Var.v2 < b44Var.G1() && o54Var.t2 >= 0 && o54Var.u2 >= 0 && o54Var.v2 > 0) {
                            int T = RecyclerView.T(x44Var);
                            int i4 = o54Var.t2;
                            int i5 = T - i4;
                            int i6 = o54Var.u2 - i4;
                            if (i5 >= 0 && i5 < i6) {
                                SystemClock.elapsedRealtime();
                                f73 f73Var = f73.g;
                                float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - o54Var.v2)) / ((float) Math.max(600L, Math.min(55, i2 - i4) * 40));
                                f2 = 0.0f;
                                float interpolation = f73Var.getInterpolation(m4f.a(elapsedRealtime, 0.0f, 1.0f));
                                float f7 = i6;
                                float f8 = f7 / 4.0f;
                                float s = bm.s(interpolation, i5, f7, f8);
                                int i7 = i6 / 4;
                                f3 *= (this.R.getInterpolation(bm.s(interpolation, i5 + i7, i6 + i7, f8)) * 0.5f) + 0.5f;
                                f5 *= s;
                            }
                        }
                        f2 = 0.0f;
                    } else {
                        i = i3;
                        f2 = f4;
                    }
                    qmVar.setAlpha((int) (255.0f * f5));
                    qmVar.setBounds(rect);
                    qmVar.setColorFilter(o54Var.f2);
                    if (f3 != 1.0f) {
                        canvas.save();
                        canvas.scale(f3, f3, rect.centerX(), rect.centerY());
                        qmVar.draw(canvas);
                        canvas.restore();
                    } else {
                        qmVar.draw(canvas);
                    }
                }
                float f9 = f2;
                i3 = i + 1;
                f4 = f9;
            }
            canvas.restore();
        }
    }

    @Override
    public final void g() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.Q;
            if (i < arrayList.size()) {
                ut5[] ut5VarArr = ((x44) arrayList.get(i)).f;
                if (ut5VarArr != null) {
                    ut5VarArr[this.L].c();
                }
                i++;
            } else {
                this.S.p3.Q.invalidate();
                return;
            }
        }
    }

    @Override
    public final void i(long j) {
        qm qmVar;
        PorterDuffColorFilter porterDuffColorFilter;
        o54 o54Var = this.S.p3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            x44 x44Var = (x44) this.P.get(i);
            bn span = x44Var.getSpan();
            ut5[] ut5VarArr = x44Var.f;
            if (span != null && (qmVar = (qm) o54Var.e2.get(x44Var.d.getDocumentId())) != null && qmVar.k != null) {
                qmVar.s(j);
                hm hmVar = qmVar.k;
                int i2 = this.L;
                ut5 Q = hmVar.Q(ut5VarArr[i2], i2);
                ut5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                qmVar.setAlpha(255);
                int height = (int) (x44Var.getHeight() * 0.03f);
                Rect rect = bm.Q;
                rect.set((x44Var.getPaddingLeft() + x44Var.getLeft()) - this.O, height, (x44Var.getRight() - x44Var.getPaddingRight()) - this.O, ((x44Var.getMeasuredHeight() + height) - x44Var.getPaddingTop()) - x44Var.getPaddingBottom());
                ut5VarArr[i2].d(rect);
                x44Var.b = qmVar;
                ut5 ut5Var = ut5VarArr[i2];
                if (qmVar.c()) {
                    porterDuffColorFilter = o54Var.f2;
                } else {
                    porterDuffColorFilter = null;
                }
                ut5Var.z = porterDuffColorFilter;
                arrayList.add(x44Var);
            }
        }
    }
}
