package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;
public final class wd9 {
    public final ImageReceiver a;
    public cn b;
    public af9 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = t9f.w0;
    public float h = 1.0f;

    public wd9(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.C1 = true;
    }

    public final void a(Canvas canvas) {
        cn cnVar = this.b;
        Rect rect = this.c;
        if (cnVar != null) {
            tm tmVar = cnVar.k;
            if (tmVar != null) {
                tmVar.o0((int) (rect.width() * 0.1f));
            }
            this.b.setColorFilter(this.k);
            this.b.setBounds(rect);
            this.b.setAlpha((int) (this.h * 255.0f));
            this.b.draw(canvas);
            return;
        }
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(rect.left, rect.top, rect.width(), rect.height());
        imageReceiver.setAlpha(this.h);
        imageReceiver.g(canvas);
    }

    public final void b(boolean z) {
        this.g = z;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.H();
            cn cnVar = this.b;
            if (cnVar != null) {
                cnVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.J();
        cn cnVar2 = this.b;
        if (cnVar2 != null) {
            cnVar2.o(this.f);
        }
    }

    public final void c(Rect rect) {
        this.c.set(rect);
    }

    public final void d(int i) {
        if (this.j != i) {
            this.j = i;
            this.k = new PorterDuffColorFilter(this.j, PorterDuff.Mode.SRC_ATOP);
            View view = this.f;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public final void e(af9 af9Var) {
        String str;
        int i;
        if (!Objects.equals(this.e, af9Var)) {
            ImageReceiver imageReceiver = this.a;
            imageReceiver.f();
            cn cnVar = this.b;
            if (cnVar != null) {
                cnVar.o(this.f);
                this.b = null;
            }
            this.e = af9Var;
            boolean z = this.i;
            if (z) {
                str = "60_60_firstframe";
            } else {
                str = "60_60";
            }
            if (af9Var.f != null) {
                lsb lsbVar = (lsb) zz6.e0(this.d).r.get(af9Var.f);
                if (lsbVar != null) {
                    imageReceiver.X(au5.b(lsbVar.select_animation), str, null, null, bt3.f(lsbVar.select_animation, yle.g6, 0.2f, null), 0L, "tgs", af9Var, 0);
                    return;
                }
                return;
            }
            if (z) {
                i = 13;
            } else {
                i = 1;
            }
            cn cnVar2 = new cn(i, t9f.w0, af9Var.g);
            this.b = cnVar2;
            if (this.g) {
                cnVar2.b(this.f);
            }
            cn cnVar3 = this.b;
            this.j = -16777216;
            PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
            this.k = porterDuffColorFilter;
            cnVar3.setColorFilter(porterDuffColorFilter);
        }
    }
}
