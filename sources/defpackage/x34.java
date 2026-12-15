package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public final class x34 extends cu3 {
    public int N;
    public int O;
    public ArrayList P;
    public final ArrayList Q = new ArrayList();
    public final OvershootInterpolator R = new OvershootInterpolator(3.0f);
    public final z34 S;

    public x34(z34 z34Var) {
        this.S = z34Var;
    }

    @Override
    public final void a(Canvas canvas, long j, int i, int i2, float f) {
        boolean z;
        boolean z2;
        int i3;
        z34 z34Var = this.S;
        m54 m54Var = z34Var.p3;
        ArrayList arrayList = this.P;
        if (arrayList == null) {
            return;
        }
        boolean z3 = true;
        if (arrayList.size() > 4 && doa.o() != 0 && we6.e(16388)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (m54Var.v2 > 0 && SystemClock.elapsedRealtime() - m54Var.v2 < z34Var.G1()) {
                z2 = true;
            } else {
                z2 = false;
            }
            for (int i4 = 0; i4 < this.P.size(); i4++) {
                v44 v44Var = (v44) this.P.get(i4);
                if (v44Var.h != 0.0f || v44Var.n != null || ((i3 = v44Var.a) > m54Var.t2 && i3 < m54Var.u2 && z2)) {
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
                v44 v44Var = (v44) arrayList.get(i);
                qm qmVar = v44Var.b;
                if (qmVar != null) {
                    st5 st5Var = v44Var.f[this.L];
                    hm hmVar = qmVar.k;
                    if (hmVar != null) {
                        hmVar.setAlpha(qmVar.l);
                        qmVar.k.h(canvas, st5Var);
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
        z34 z34Var = this.S;
        m54 m54Var = z34Var.p3;
        if (this.P != null) {
            canvas.save();
            float f4 = 0.0f;
            canvas.translate(-this.O, 0.0f);
            int i3 = 0;
            float f5 = f;
            while (i3 < this.P.size()) {
                v44 v44Var = (v44) this.P.get(i3);
                if (v44Var.getSpan() == null || (qmVar = (qm) m54Var.e2.get(v44Var.d.getDocumentId())) == null) {
                    i = i3;
                    f2 = f4;
                } else {
                    int height = (int) (v44Var.getHeight() * 0.03f);
                    Rect rect = bm.Q;
                    rect.set(v44Var.getPaddingLeft() + v44Var.getLeft(), height, v44Var.getRight() - v44Var.getPaddingRight(), ((v44Var.getMeasuredHeight() + height) - v44Var.getPaddingBottom()) - v44Var.getPaddingTop());
                    float f6 = v44Var.h;
                    if (f6 != f4) {
                        f3 = (((1.0f - f6) * 0.2f) + 0.8f) * 1.0f;
                    } else {
                        f3 = 1.0f;
                    }
                    if (m54Var.v2 > 0) {
                        i = i3;
                        if (SystemClock.elapsedRealtime() - m54Var.v2 < z34Var.G1() && m54Var.t2 >= 0 && m54Var.u2 >= 0 && m54Var.v2 > 0) {
                            int T = RecyclerView.T(v44Var);
                            int i4 = m54Var.t2;
                            int i5 = T - i4;
                            int i6 = m54Var.u2 - i4;
                            if (i5 >= 0 && i5 < i6) {
                                SystemClock.elapsedRealtime();
                                f73 f73Var = f73.g;
                                float elapsedRealtime = ((float) (SystemClock.elapsedRealtime() - m54Var.v2)) / ((float) Math.max(600L, Math.min(55, i2 - i4) * 40));
                                f2 = 0.0f;
                                float interpolation = f73Var.getInterpolation(c4f.a(elapsedRealtime, 0.0f, 1.0f));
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
                    qmVar.setColorFilter(m54Var.f2);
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
                st5[] st5VarArr = ((v44) arrayList.get(i)).f;
                if (st5VarArr != null) {
                    st5VarArr[this.L].c();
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
        m54 m54Var = this.S.p3;
        ArrayList arrayList = this.Q;
        arrayList.clear();
        for (int i = 0; i < this.P.size(); i++) {
            v44 v44Var = (v44) this.P.get(i);
            bn span = v44Var.getSpan();
            st5[] st5VarArr = v44Var.f;
            if (span != null && (qmVar = (qm) m54Var.e2.get(v44Var.d.getDocumentId())) != null && qmVar.k != null) {
                qmVar.s(j);
                hm hmVar = qmVar.k;
                int i2 = this.L;
                st5 Q = hmVar.Q(st5VarArr[i2], i2);
                st5VarArr[i2] = Q;
                Q.c = j;
                Q.b = 1.0f;
                qmVar.setAlpha(255);
                int height = (int) (v44Var.getHeight() * 0.03f);
                Rect rect = bm.Q;
                rect.set((v44Var.getPaddingLeft() + v44Var.getLeft()) - this.O, height, (v44Var.getRight() - v44Var.getPaddingRight()) - this.O, ((v44Var.getMeasuredHeight() + height) - v44Var.getPaddingTop()) - v44Var.getPaddingBottom());
                st5VarArr[i2].d(rect);
                v44Var.b = qmVar;
                st5 st5Var = st5VarArr[i2];
                if (qmVar.c()) {
                    porterDuffColorFilter = m54Var.f2;
                } else {
                    porterDuffColorFilter = null;
                }
                st5Var.z = porterDuffColorFilter;
                arrayList.add(v44Var);
            }
        }
    }
}
