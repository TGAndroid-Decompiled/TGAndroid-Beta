package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class zx1 extends LinearLayout {
    public final h8c a;
    public final fr b;
    public final fr c;
    public Boolean d;
    public boolean e;
    public float f;

    public zx1(ko0 ko0Var, kt1 kt1Var, h8c h8cVar, Context context) {
        super(context);
        fr frVar = new fr(this);
        this.b = frVar;
        fr frVar2 = new fr(this);
        this.c = frVar2;
        this.a = h8cVar;
        by1 c = by1.c(ko0Var, kt1Var, h8cVar, context);
        frVar.a = c;
        c.setOnClickListener(new q30((byte) 1));
        anf.b((by1) frVar.a, 0.065f, 2.0f);
        by1 c2 = by1.c(ko0Var, kt1Var, h8cVar, context);
        frVar2.a = c2;
        c2.setOnClickListener(new q30((byte) 1));
        anf.b((by1) frVar2.a, 0.065f, 2.0f);
        a(frVar, xo6.M0(2131745822, null), 2131231520, false);
        a(frVar2, xo6.M0(2131750505, null), 2131231512, true);
        setOrientation(0);
        setClipChildren(false);
        addView((by1) frVar.a, mgf.m(1.0f, 0, 56, 1, -1, 0));
        addView((by1) frVar2.a, mgf.m(1.0f, 0, 56, -1, 1, 0));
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
        ((by1) frVar.a).addView(textView, mgf.e(-2, -2, 17));
    }

    public final void b(fr frVar) {
        int i;
        int i2;
        h8c h8cVar = this.a;
        boolean h1 = l8c.h1(h8cVar);
        if (h1) {
            i = l8c.A6;
        } else {
            i = l8c.Gl;
        }
        int u0 = l8c.u0(i, h8cVar);
        if (h1) {
            i2 = l8c.A6;
        } else {
            i2 = l8c.Fl;
        }
        int u02 = l8c.u0(i2, h8cVar);
        ((TextView) frVar.b).setTextColor(u0);
        ((Drawable) frVar.c).setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(fr frVar) {
        int i;
        float f = this.f * ((fp0) frVar.d).e;
        float f2 = (1.0f - f) * (-cn.M(54.0f));
        float interpolation = (1.0f - wp.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (frVar == this.b) {
            interpolation *= -1.0f;
        }
        ((by1) frVar.a).setTranslationX(interpolation);
        ((by1) frVar.a).setTranslationY(f2);
        ((by1) frVar.a).setAlpha(f);
        by1 by1Var = (by1) frVar.a;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        by1Var.setVisibility(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean o;
        h8c h8cVar = this.a;
        if (h8cVar != null) {
            o = h8cVar.a();
        } else {
            o = l8c.I.o();
        }
        Boolean bool = this.d;
        if (bool == null || o != bool.booleanValue() || l8c.h1(h8cVar) != this.e) {
            this.e = l8c.h1(h8cVar);
            this.d = Boolean.valueOf(o);
            b(this.b);
            b(this.c);
        }
        super.dispatchDraw(canvas);
    }

    public View getForwardButton() {
        return (by1) this.c.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c(this.c);
        c(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((by1) this.c.a).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((by1) this.b.a).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.f != f) {
            this.f = f;
            c(this.c);
            c(this.b);
        }
    }
}
