package defpackage;

import android.graphics.Canvas;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;
public final class y99 extends View {
    public static final String[] s = {"🎉", "🎆", "🎈"};
    public final ProfileActivity a;
    public v99 b;
    public v99 c;
    public final PointF d;
    public boolean e;
    public boolean f;
    public float h;
    public long n;
    public boolean r;

    public y99(ProfileActivity profileActivity, v99 v99Var) {
        super(profileActivity.getParentActivity());
        this.d = new PointF();
        this.h = 1.0f;
        this.r = false;
        this.a = profileActivity;
        this.b = v99Var;
    }

    public final boolean a() {
        v99 v99Var = this.b;
        if (!v99Var.b || this.h < 1.0f) {
            return false;
        }
        if (v99Var.c.x() != null) {
            this.b.c.x().J(0, false, false);
            this.b.c.x().D(true);
        }
        this.r = true;
        this.h = 0.0f;
        invalidate();
        return true;
    }

    public final void b(v99 v99Var) {
        if (this.b != v99Var && v99Var != null) {
            ArrayList arrayList = v99Var.e;
            if (this.r) {
                this.c = v99Var;
                return;
            }
            if (this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((x99) this.b.e.get(i)).o0(null);
                }
                this.f = false;
            }
            v99 v99Var2 = this.b;
            ArrayList arrayList2 = v99Var2.j;
            arrayList2.remove(this);
            if (arrayList2.isEmpty() && v99Var2.i) {
                v99Var2.b(true);
                v99Var2.i = false;
            }
            this.b = v99Var;
            if (!this.f) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((x99) arrayList.get(i2)).o0(this);
                }
                this.f = true;
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.j.add(this);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f) {
            for (int i = 0; i < this.b.e.size(); i++) {
                ((x99) this.b.e.get(i)).o0(null);
            }
            this.f = false;
        }
        v99 v99Var = this.b;
        ArrayList arrayList = v99Var.j;
        arrayList.remove(this);
        if (arrayList.isEmpty() && v99Var.i) {
            v99Var.b(true);
            v99Var.i = false;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b.b) {
            boolean z = true;
            if (!this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((x99) this.b.e.get(i)).o0(this);
                }
                this.f = true;
                if (!this.e) {
                    this.e = true;
                    post(new h99(this, (byte) 1));
                }
            }
            if (!this.r) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            this.h = Utilities.i(this.h + (((float) Utilities.k(currentTimeMillis - this.n, 20L, 0L)) / 4200.0f), 1.0f, 0.0f);
            this.n = currentTimeMillis;
            ProfileActivity profileActivity = this.a;
            h79 h79Var = profileActivity.a;
            int i2 = profileActivity.Y2;
            PointF pointF = this.d;
            float f = 2.0f;
            if (i2 >= 0) {
                int i3 = 0;
                while (true) {
                    if (i3 >= h79Var.getChildCount()) {
                        break;
                    }
                    View childAt = h79Var.getChildAt(i3);
                    if (i2 == RecyclerView.U(childAt) && (childAt instanceof m5c)) {
                        e9b e9bVar = ((m5c) childAt).a;
                        pointF.set(e9bVar.getX() + childAt.getX() + h79Var.getX() + cn.M(12.0f), (e9bVar.getMeasuredHeight() / 2.0f) + e9bVar.getY() + childAt.getY() + h79Var.getY());
                        break;
                    }
                    i3++;
                }
            }
            float f2 = y24.f();
            this.b.c.h0((getWidth() - cn.M(f2)) / 2.0f, Math.max(0.0f, pointF.y - (cn.M(f2) * 0.5f)), cn.M(f2), cn.M(f2));
            canvas.save();
            canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, 0.0f);
            this.b.c.g(canvas);
            this.b.c.setAlpha(1.0f - ((this.h - 0.9f) / 0.1f));
            canvas.restore();
            int M = cn.M(110.0f);
            int size = this.b.d.size() - 1;
            while (size >= 0) {
                x99 x99Var = (x99) this.b.d.get(size);
                float f3 = size;
                float s2 = cn.s(this.h, f3, this.b.d.size(), 1.8f);
                float f4 = M;
                float f5 = 0.88f * f4;
                boolean z2 = z;
                float c = y50.c(f5, this.b.d.size() - 1, getWidth(), f);
                float f6 = pointF.x;
                float f7 = f;
                float f8 = pointF.y;
                float f9 = ((c - f6) * s2) + (f5 * f3) + f6;
                float interpolation = m93.h.getInterpolation(Utilities.i(s2 / 0.4f, 1.0f, 0.0f));
                float f10 = (f4 / f7) * interpolation;
                float f11 = f4 * interpolation;
                x99Var.h0(f9 - f10, (f8 - ((f8 + f4) * ((float) Math.pow(this.h, 2.0d)))) - f10, f11, f11);
                x99Var.g(canvas);
                size--;
                z = z2;
                f = f7;
            }
            if (this.h >= 1.0f) {
                this.r = false;
                b(this.c);
                this.c = null;
                return;
            }
            invalidate();
        }
    }
}
