package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.view.View;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class yx implements aqd, jw7, hmd {
    public SpannableStringBuilder H;
    public int I = -1;
    public int J = -1;
    public int K = -1;
    public wn L;
    public ArrayList M;
    public Stack N;
    public AtomicReference O;
    public View P;
    public final zu5 a;
    public View b;
    public boolean c;
    public StaticLayout d;
    public fj6 e;
    public fj6 f;
    public fj6 h;
    public TL_iv.PageBlock n;
    public TL_iv.RichText r;
    public int s;
    public int w;
    public int x;
    public CharSequence y;

    public yx(zu5 zu5Var) {
        this.a = zu5Var;
    }

    @Override
    public final Layout a() {
        return this.d;
    }

    @Override
    public final int b() {
        return 0;
    }

    @Override
    public final Rect c() {
        return null;
    }

    @Override
    public final void d(Canvas canvas, View view) {
        float width;
        Object obj;
        TL_iv.RichText richText;
        this.c = true;
        this.b = view;
        zu5 zu5Var = this.a;
        float f = 0.0f;
        if (!zu5Var.I.isEmpty()) {
            my myVar = (my) zu5Var.I.get(zu5Var.K);
            if (myVar.c == this.n && ((obj = myVar.b) == (richText = this.r) || ((obj instanceof String) && richText == null))) {
                if (-1 != myVar.a) {
                    fj6 fj6Var = new fj6(true);
                    this.h = fj6Var;
                    fj6Var.n = false;
                    fj6Var.d(this.d, myVar.a, 0.0f);
                    this.h.o = 0;
                    StaticLayout staticLayout = this.d;
                    int i = myVar.a;
                    staticLayout.getSelectionPath(i, zu5Var.J.length() + i, this.h);
                    this.h.n = true;
                }
            } else {
                this.h = null;
            }
        } else {
            this.h = null;
        }
        fj6 fj6Var2 = this.h;
        if (fj6Var2 != null) {
            canvas.drawPath(fj6Var2, o.D1);
        }
        fj6 fj6Var3 = this.e;
        if (fj6Var3 != null) {
            canvas.drawPath(fj6Var3, o.C1);
        }
        fj6 fj6Var4 = this.f;
        if (fj6Var4 != null) {
            canvas.drawPath(fj6Var4, o.E1);
        }
        if (zu5Var.c.h(canvas, this)) {
            view.invalidate();
        }
        if (zu5Var.d == this && zu5Var.b == null && zu5Var.h) {
            int lineCount = this.d.getLineCount();
            StaticLayout staticLayout2 = this.d;
            if (lineCount == 1) {
                width = staticLayout2.getLineWidth(0);
                f = this.d.getLineLeft(0);
            } else {
                width = staticLayout2.getWidth();
            }
            canvas.drawRect((-an.M(2.0f)) + f, 0.0f, f + width + an.M(2.0f), this.d.getHeight(), o.B1);
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            r8b.g(view, false, this.d.getPaint().getColor(), 0, this.O, 0, this.d, this.M, canvas, false);
        } else {
            this.d.draw(canvas);
        }
        this.c = false;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final View f() {
        View view = this.P;
        if (view != null) {
            return view;
        }
        return this.b;
    }

    @Override
    public final String g() {
        return null;
    }

    @Override
    public final CharSequence getPrefix() {
        return this.y;
    }

    @Override
    public final int getRow() {
        return this.x;
    }

    @Override
    public final CharSequence getText() {
        return this.d.getText();
    }

    @Override
    public final int getX() {
        return this.s;
    }

    @Override
    public final int getY() {
        return this.w;
    }

    @Override
    public final void h(View view) {
        if (view == null) {
            view = this.P;
        }
        ao.release(view, this.L);
        this.P = null;
    }

    @Override
    public final void i(int i) {
        this.x = i;
    }

    @Override
    public final void j(int i) {
        this.w = i;
    }

    @Override
    public final void k(View view) {
        this.P = view;
        StaticLayout staticLayout = this.d;
        if (staticLayout != null) {
            this.L = ao.update(0, view, false, this.L, staticLayout);
        }
    }

    @Override
    public final void l(int i) {
        this.s = i;
    }

    public final int m() {
        int i = this.I;
        if (i != -1) {
            return i;
        }
        this.I = this.d.getWidth();
        int i2 = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            int i3 = this.I;
            if (i2 < lineCount) {
                this.I = Math.min(i3, (int) this.d.getLineLeft(i2));
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int n() {
        int i = this.J;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        this.J = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            int i3 = this.J;
            if (i2 < lineCount) {
                this.J = Math.max(i3, (int) this.d.getLineRight(i2));
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int o() {
        int i = this.K;
        if (i != -1) {
            return i;
        }
        this.K = 0;
        if (this.d.getLineCount() > 0) {
            int i2 = this.K;
            StaticLayout staticLayout = this.d;
            this.K = Math.max(i2, (int) staticLayout.getLineRight(staticLayout.getLineCount() - 1));
        }
        return this.K;
    }
}
