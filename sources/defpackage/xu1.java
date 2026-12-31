package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public final class xu1 extends LinearLayout {
    public final wue a;
    public final sq b;
    public final sq c;
    public Boolean d;
    public boolean e;
    public float f;

    public xu1(en0 en0Var, ar1 ar1Var, wue wueVar, Context context) {
        super(context);
        sq sqVar = new sq(this);
        this.b = sqVar;
        sq sqVar2 = new sq(this);
        this.c = sqVar2;
        this.a = wueVar;
        zu1 c = zu1.c(en0Var, ar1Var, wueVar, context);
        sqVar.a = c;
        c.setOnClickListener(new u20((byte) 1));
        u8i.b((zu1) sqVar.a, 0.065f, 2.0f);
        zu1 c2 = zu1.c(en0Var, ar1Var, wueVar, context);
        sqVar2.a = c2;
        c2.setOnClickListener(new u20((byte) 1));
        u8i.b((zu1) sqVar2.a, 0.065f, 2.0f);
        a(sqVar, rf6.M0(2131745792, null), 2131231520, false);
        a(sqVar2, rf6.M0(2131750505, null), 2131231512, true);
        setOrientation(0);
        setClipChildren(false);
        addView((zu1) sqVar.a, g2i.m(1.0f, 0, 56, 1, -1, 0));
        addView((zu1) sqVar2.a, g2i.m(1.0f, 0, 56, -1, 1, 0));
    }

    public final void a(sq sqVar, String str, int i, boolean z) {
        Drawable drawable;
        Drawable drawable2;
        TextView textView = new TextView(getContext());
        textView.setText(str);
        textView.setGravity(16);
        textView.setTextSize(1, 15.0f);
        textView.setPadding(pm.M(21.0f), 0, pm.M(21.0f), 0);
        textView.setCompoundDrawablePadding(pm.M(6.0f));
        textView.setTypeface(pm.o());
        Drawable mutate = getContext().getResources().getDrawable(i).mutate();
        if (z) {
            drawable2 = mutate;
            drawable = null;
        } else {
            drawable = mutate;
            drawable2 = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
        sqVar.b = textView;
        sqVar.c = mutate;
        b(sqVar);
        ((zu1) sqVar.a).addView(textView, g2i.e(-2, -2, 17));
    }

    public final void b(sq sqVar) {
        int i;
        int i2;
        wue wueVar = this.a;
        boolean h1 = ave.h1(wueVar);
        if (h1) {
            i = ave.A6;
        } else {
            i = ave.Gl;
        }
        int u0 = ave.u0(i, wueVar);
        if (h1) {
            i2 = ave.A6;
        } else {
            i2 = ave.Fl;
        }
        int u02 = ave.u0(i2, wueVar);
        ((TextView) sqVar.b).setTextColor(u0);
        ((Drawable) sqVar.c).setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
    }

    public final void c(sq sqVar) {
        int i;
        float f = this.f * ((zn0) sqVar.d).e;
        float f2 = (1.0f - f) * (-pm.M(54.0f));
        float interpolation = (1.0f - jp.a.getInterpolation(f)) * (getMeasuredWidth() / 2.0f);
        if (sqVar == this.b) {
            interpolation *= -1.0f;
        }
        ((zu1) sqVar.a).setTranslationX(interpolation);
        ((zu1) sqVar.a).setTranslationY(f2);
        ((zu1) sqVar.a).setAlpha(f);
        zu1 zu1Var = (zu1) sqVar.a;
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        zu1Var.setVisibility(i);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean o;
        wue wueVar = this.a;
        if (wueVar != null) {
            o = wueVar.a();
        } else {
            o = ave.I.o();
        }
        Boolean bool = this.d;
        if (bool == null || o != bool.booleanValue() || ave.h1(wueVar) != this.e) {
            this.e = ave.h1(wueVar);
            this.d = Boolean.valueOf(o);
            b(this.b);
            b(this.c);
        }
        super.dispatchDraw(canvas);
    }

    public View getForwardButton() {
        return (zu1) this.c.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        c(this.c);
        c(this.b);
    }

    public void setForwardButtonOnClickListener(View.OnClickListener onClickListener) {
        ((zu1) this.c.a).setOnClickListener(onClickListener);
    }

    public void setReplyButtonOnClickListener(View.OnClickListener onClickListener) {
        ((zu1) this.b.a).setOnClickListener(onClickListener);
    }

    public void setTotalVisibilityFactor(float f) {
        if (this.f != f) {
            this.f = f;
            c(this.c);
            c(this.b);
        }
    }
}
