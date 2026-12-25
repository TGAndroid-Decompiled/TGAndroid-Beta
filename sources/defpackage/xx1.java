package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class xx1 extends LinearLayout {
    public final z6c a;
    public final fr b;
    public final fr c;
    public Boolean d;
    public boolean e;
    public float f;

    public xx1(jo0 jo0Var, it1 it1Var, z6c z6cVar, Context context) {
        super(context);
        fr frVar = new fr(this);
        this.b = frVar;
        fr frVar2 = new fr(this);
        this.c = frVar2;
        this.a = z6cVar;
        zx1 c = zx1.c(jo0Var, it1Var, z6cVar, context);
        frVar.a = c;
        c.setOnClickListener(new q30((byte) 1));
        slf.b((zx1) frVar.a, 0.065f, 2.0f);
        zx1 c2 = zx1.c(jo0Var, it1Var, z6cVar, context);
        frVar2.a = c2;
        c2.setOnClickListener(new q30((byte) 1));
        slf.b((zx1) frVar2.a, 0.065f, 2.0f);
        a(frVar, uo6.M0(2131745825, null), 2131231520, false);
        a(frVar2, uo6.M0(2131750505, null), 2131231512, true);
        setOrientation(0);
        setClipChildren(false);
        addView((zx1) frVar.a, eff.m(1.0f, 0, 56, 1, -1, 0));
        addView((zx1) frVar2.a, eff.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(fr frVar, String str, int i, boolean z) {
        Drawable drawable;
        Drawable drawable2;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(cn.M(21.0f), 0, cn.M(21.0f), 0);
        textView.setCompoundDrawablePadding(cn.M(6.0f));
        textView.setTypeface(cn.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        if (z) {
            drawable2 = mutate;
            drawable = null;
        } else {
            drawable = mutate;
            drawable2 = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
        frVar.b = textView;
        frVar.c = mutate;
        b(frVar);
        ((zx1) frVar.a).addView(textView, eff.e(-2, -2, 17));
    }

    public final void b(fr frVar) {
        int i;
        int i2;
        z6c z6cVar = this.a;
        boolean h1 = d7c.h1(z6cVar);
        if (h1) {
            i = d7c.A6;
        } else {
            i = d7c.Gl;
        }
        int u0 = d7c.u0(i, z6cVar);
        if (h1) {
            i2 = d7c.A6;
        } else {
            i2 = d7c.Fl;
        }
        int u02 = d7c.u0(i2, z6cVar);
        ((TextView) frVar.b).setTextColor(u0);
        ((Drawable) frVar.c).setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(fr frVar) {
        int i;
        float f = this.f * ((ep0) frVar.d).e;
        float f2 = (1.0f - f) * (-cn.M(54.0f));
        float interpolation = (1.0f - wp.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (frVar == this.b) {
            interpolation *= -1.0f;
        }
        ((zx1) frVar.a).setTranslationX(interpolation);
        ((zx1) frVar.a).setTranslationY(f2);
        ((zx1) frVar.a).setAlpha(f);
        zx1 zx1Var = (zx1) frVar.a;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        zx1Var.setVisibility(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean o;
        z6c z6cVar = this.a;
        if (z6cVar != null) {
            o = z6cVar.a();
        } else {
            o = d7c.I.o();
        }
        Boolean bool = this.d;
        if (bool == null || o != bool.booleanValue() || d7c.h1(z6cVar) != this.e) {
            this.e = d7c.h1(z6cVar);
            this.d = Boolean.valueOf(o);
            b(this.b);
            b(this.c);
        }
        super.dispatchDraw(canvas);
    }

    public View getForwardButton() {
        return (zx1) this.c.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c(this.c);
        c(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((zx1) this.c.a).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((zx1) this.b.a).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.f != f) {
            this.f = f;
            c(this.c);
            c(this.b);
        }
    }
}
