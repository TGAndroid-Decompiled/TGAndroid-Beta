package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class x53 extends FrameLayout {
    public final b63 E;
    public boolean F;
    public final qjb a;
    public hh8 b;
    public final fn c;
    public final fn d;
    public final w53 e;
    public final FrameLayout f;
    public final p53 h;
    public final a63 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public x53(Context context, qjb qjbVar) {
        super(context);
        this.s = 0.0f;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.E = new Object();
        this.a = qjbVar;
        w53 w53Var = new w53(this, context);
        this.e = w53Var;
        r63 r63Var = r63.h;
        this.c = new fn(w53Var, 0L, 320L, r63Var);
        this.d = new fn(w53Var, 0L, 320L, r63Var);
        p53 p53Var = new p53(this, context, (byte) 1);
        this.h = p53Var;
        p53Var.setListener(new no6(this));
        addView(p53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, b1f.e(-1, -1, 119));
        a63 a63Var = new a63(context);
        this.n = a63Var;
        a63Var.setListener(new q53(this, (byte) 1));
        frameLayout.addView(a63Var, b1f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, b1f.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        ku2.s(textView, 1, 14.0f);
        textView.setBackground(jwb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(jh6.M0(2131752564, null));
        textView.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        frameLayout2.addView(textView, b1f.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final x53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x53 x53Var = this.b;
                switch (b) {
                    case 0:
                        ((njb) x53Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        x53Var.h.l(true);
                        a63 a63Var2 = x53Var.n;
                        a63Var2.setRotated(false);
                        a63Var2.setMirrored(false);
                        a63Var2.b(0.0f);
                        return;
                    default:
                        hh8 hh8Var = x53Var.b;
                        if (hh8Var != null) {
                            hh8Var.J0 = new nt6();
                            x53Var.h.a(x53Var.b.J0);
                            hh8 hh8Var2 = x53Var.b;
                            hh8Var2.J0.z = hh8Var2.getOrientation();
                            x53Var.b.k();
                            x53Var.b.requestLayout();
                            x53Var.b.B0.requestLayout();
                            x53Var.b.B0.invalidate();
                            x53Var.b.B0.post(new je2(x53Var, (byte) 23));
                        }
                        ((njb) x53Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(am.o());
        textView2.setBackground(jwb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(jh6.M0(2131751655, null));
        textView2.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        frameLayout2.addView(textView2, b1f.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final x53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x53 x53Var = this.b;
                switch (b) {
                    case 0:
                        ((njb) x53Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        x53Var.h.l(true);
                        a63 a63Var2 = x53Var.n;
                        a63Var2.setRotated(false);
                        a63Var2.setMirrored(false);
                        a63Var2.b(0.0f);
                        return;
                    default:
                        hh8 hh8Var = x53Var.b;
                        if (hh8Var != null) {
                            hh8Var.J0 = new nt6();
                            x53Var.h.a(x53Var.b.J0);
                            hh8 hh8Var2 = x53Var.b;
                            hh8Var2.J0.z = hh8Var2.getOrientation();
                            x53Var.b.k();
                            x53Var.b.requestLayout();
                            x53Var.b.B0.requestLayout();
                            x53Var.b.B0.invalidate();
                            x53Var.b.B0.post(new je2(x53Var, (byte) 23));
                        }
                        ((njb) x53Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(am.o());
        textView3.setBackground(jwb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(jh6.M0(2131744261, null));
        textView3.setPadding(am.M(12.0f), 0, am.M(12.0f), 0);
        frameLayout2.addView(textView3, b1f.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final x53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x53 x53Var = this.b;
                switch (b) {
                    case 0:
                        ((njb) x53Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        x53Var.h.l(true);
                        a63 a63Var2 = x53Var.n;
                        a63Var2.setRotated(false);
                        a63Var2.setMirrored(false);
                        a63Var2.b(0.0f);
                        return;
                    default:
                        hh8 hh8Var = x53Var.b;
                        if (hh8Var != null) {
                            hh8Var.J0 = new nt6();
                            x53Var.h.a(x53Var.b.J0);
                            hh8 hh8Var2 = x53Var.b;
                            hh8Var2.J0.z = hh8Var2.getOrientation();
                            x53Var.b.k();
                            x53Var.b.requestLayout();
                            x53Var.b.B0.requestLayout();
                            x53Var.b.B0.invalidate();
                            x53Var.b.B0.post(new je2(x53Var, (byte) 23));
                        }
                        ((njb) x53Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        new LinearLayout(context);
    }

    public int getCurrentHeight() {
        hh8 hh8Var = this.b;
        if (hh8Var == null) {
            return 1;
        }
        if (hh8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
            return this.b.getContentHeight();
        }
        return this.b.getContentWidth();
    }

    public int getCurrentWidth() {
        hh8 hh8Var = this.b;
        if (hh8Var == null) {
            return 1;
        }
        if (hh8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
            return this.b.getContentWidth();
        }
        return this.b.getContentHeight();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public float getAppearProgress() {
        return this.s;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p53 p53Var = this.h;
        p53Var.setTopPadding(am.M(52.0f));
        p53Var.setBottomPadding(am.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(hh8 hh8Var) {
        if (hh8Var == null) {
            return;
        }
        this.b = hh8Var;
        setVisibility(0);
        this.F = false;
        p53 p53Var = this.h;
        boolean z = true;
        p53Var.K = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        hh8Var.getLocationOnScreen(this.y);
        nt6 nt6Var = hh8Var.J0;
        if (nt6Var == null) {
            nt6Var = null;
        }
        p53Var.p(hh8Var.getOrientation(), this.E, nt6Var);
        float rotation = p53Var.getRotation();
        a63 a63Var = this.n;
        a63Var.setRotation(rotation);
        fn fnVar = this.c;
        if (nt6Var != null) {
            a63Var.b(nt6Var.d);
            if (nt6Var.k == 0) {
                z = false;
            }
            a63Var.setRotated(z);
            a63Var.setMirrored(nt6Var.l);
            fnVar.f(nt6Var.l, false);
        } else {
            a63Var.b(0.0f);
            a63Var.setRotated(false);
            a63Var.setMirrored(false);
            fnVar.getClass();
            fnVar.e(false, 0.0f);
        }
        p53Var.r(false);
        w53 w53Var = this.e;
        w53Var.setVisibility(0);
        w53Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        p53 p53Var = this.h;
        CropAreaView cropAreaView = p53Var.a;
        CropAreaView cropAreaView2 = p53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
