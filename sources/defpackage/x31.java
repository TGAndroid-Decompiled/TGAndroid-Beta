package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class x31 extends t21 implements kvb {
    public final nvb a;
    public Runnable b;
    public Runnable c;
    public z31 d;
    public final TextView e;
    public boolean f;
    public final Drawable h;
    public final Drawable n;

    public x31(nvb nvbVar, Context context, boolean z, boolean z2) {
        super(context);
        int x0;
        float f;
        float f2;
        this.a = nvbVar;
        int i = svb.vj;
        if (nvbVar != null) {
            x0 = nvbVar.j(i);
        } else {
            x0 = svb.x0(null, i, false);
        }
        if (z) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setBackground(svb.f0((x0 & 16777215) | 419430400, 7, -1));
            this.h = textView.getBackground();
            gu2.s(textView, 1, 14.0f);
            er8.x(textView, i, nvbVar, null, 2131743482);
            textView.setGravity(16);
            if (z2) {
                f = 34.0f;
            } else {
                f = 12.0f;
            }
            if (fg6.a0) {
                f2 = 12.0f;
            } else {
                f2 = f;
                f = 12.0f;
            }
            gbf.a(textView, f2, 8.0f, f, 8.0f);
            addView(textView, n0f.i(-2.0f, -2.0f, 16, 8.0f, 0.0f, 8.0f, 0.0f));
        }
        if (z2) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131231006);
            qwb.s(imageView, i, nvbVar, PorterDuff.Mode.MULTIPLY);
            if (!z) {
                imageView.setBackground(svb.f0((x0 & 16777215) | 419430400, 1, -1));
                this.n = imageView.getBackground();
            }
            gbf.a(imageView, 0.0f, 12.0f, 0.0f, 12.0f);
            addView(imageView, n0f.h(56.0f, 48.0f, 16));
        }
        setOnClickListener(new k1(this, (byte) 24));
    }

    @Override
    public final void c() {
        this.d = null;
        Runnable runnable = this.c;
        if (runnable != null && !this.f) {
            runnable.run();
        }
    }

    @Override
    public final void d(z31 z31Var) {
        this.d = z31Var;
    }

    public final void e(String str) {
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void f() {
        if (this.d != null) {
            this.f = true;
            Runnable runnable = this.b;
            if (runnable != null) {
                runnable.run();
            }
            z31 z31Var = this.d;
            if (z31Var != null) {
                z31Var.b();
            }
        }
    }

    @Override
    public final void updateColors() {
        int x0;
        Drawable drawable;
        try {
            int i = svb.vj;
            nvb nvbVar = this.a;
            if (nvbVar != null) {
                x0 = nvbVar.j(i);
            } else {
                x0 = svb.x0(null, i, false);
            }
            int i2 = (x0 & 16777215) | 419430400;
            TextView textView = this.e;
            if (textView != null && (drawable = this.h) != null && textView.getBackground() == drawable) {
                svb.H1(drawable, i2, true);
            }
            Drawable drawable2 = this.n;
            if (drawable2 != null) {
                svb.H1(drawable2, i2, true);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public x31(nvb nvbVar, Context context, boolean z) {
        this(nvbVar, context, z, !z);
    }
}
