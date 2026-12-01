package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class w43 extends FrameLayout {
    public final a53 E;
    public boolean F;
    public final jgb a;
    public fe8 b;
    public final lm c;
    public final lm d;
    public final v43 e;
    public final FrameLayout f;
    public final o43 h;
    public final z43 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public w43(Context context, jgb jgbVar) {
        super(context);
        this.s = 0.0f;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.E = new Object();
        this.a = jgbVar;
        v43 v43Var = new v43(this, context);
        this.e = v43Var;
        q53 q53Var = q53.h;
        this.c = new lm(v43Var, 0L, 320L, q53Var);
        this.d = new lm(v43Var, 0L, 320L, q53Var);
        o43 o43Var = new o43(this, context, (byte) 1);
        this.h = o43Var;
        o43Var.setListener(new yl6(this, (byte) 23));
        addView(o43Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, uxe.e(-1, -1, 119));
        z43 z43Var = new z43(context);
        this.n = z43Var;
        z43Var.setListener(new p43(this, (byte) 1));
        frameLayout.addView(z43Var, uxe.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, uxe.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        et2.s(textView, 1, 14.0f);
        textView.setBackground(ctb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(ve6.M0(2131752562, null));
        textView.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView, uxe.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final w43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w43 w43Var = this.b;
                switch (b) {
                    case 0:
                        ((ggb) w43Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        w43Var.h.l(true);
                        z43 z43Var2 = w43Var.n;
                        z43Var2.setRotated(false);
                        z43Var2.setMirrored(false);
                        z43Var2.b(0.0f);
                        return;
                    default:
                        fe8 fe8Var = w43Var.b;
                        if (fe8Var != null) {
                            fe8Var.J0 = new kr6();
                            w43Var.h.a(w43Var.b.J0);
                            fe8 fe8Var2 = w43Var.b;
                            fe8Var2.J0.z = fe8Var2.getOrientation();
                            w43Var.b.k();
                            w43Var.b.requestLayout();
                            w43Var.b.B0.requestLayout();
                            w43Var.b.B0.invalidate();
                            w43Var.b.B0.post(new od2(w43Var, (byte) 23));
                        }
                        ((ggb) w43Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setBackground(ctb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(ve6.M0(2131751653, null));
        textView2.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView2, uxe.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final w43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w43 w43Var = this.b;
                switch (b) {
                    case 0:
                        ((ggb) w43Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        w43Var.h.l(true);
                        z43 z43Var2 = w43Var.n;
                        z43Var2.setRotated(false);
                        z43Var2.setMirrored(false);
                        z43Var2.b(0.0f);
                        return;
                    default:
                        fe8 fe8Var = w43Var.b;
                        if (fe8Var != null) {
                            fe8Var.J0 = new kr6();
                            w43Var.h.a(w43Var.b.J0);
                            fe8 fe8Var2 = w43Var.b;
                            fe8Var2.J0.z = fe8Var2.getOrientation();
                            w43Var.b.k();
                            w43Var.b.requestLayout();
                            w43Var.b.B0.requestLayout();
                            w43Var.b.B0.invalidate();
                            w43Var.b.B0.post(new od2(w43Var, (byte) 23));
                        }
                        ((ggb) w43Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o());
        textView3.setBackground(ctb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(ve6.M0(2131744334, null));
        textView3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView3, uxe.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final w43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                w43 w43Var = this.b;
                switch (b) {
                    case 0:
                        ((ggb) w43Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        w43Var.h.l(true);
                        z43 z43Var2 = w43Var.n;
                        z43Var2.setRotated(false);
                        z43Var2.setMirrored(false);
                        z43Var2.b(0.0f);
                        return;
                    default:
                        fe8 fe8Var = w43Var.b;
                        if (fe8Var != null) {
                            fe8Var.J0 = new kr6();
                            w43Var.h.a(w43Var.b.J0);
                            fe8 fe8Var2 = w43Var.b;
                            fe8Var2.J0.z = fe8Var2.getOrientation();
                            w43Var.b.k();
                            w43Var.b.requestLayout();
                            w43Var.b.B0.requestLayout();
                            w43Var.b.B0.invalidate();
                            w43Var.b.B0.post(new od2(w43Var, (byte) 23));
                        }
                        ((ggb) w43Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        new LinearLayout(context);
    }

    public int getCurrentHeight() {
        fe8 fe8Var = this.b;
        if (fe8Var == null) {
            return 1;
        }
        if (fe8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
            return this.b.getContentHeight();
        }
        return this.b.getContentWidth();
    }

    public int getCurrentWidth() {
        fe8 fe8Var = this.b;
        if (fe8Var == null) {
            return 1;
        }
        if (fe8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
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
        o43 o43Var = this.h;
        o43Var.setTopPadding(gl.M(52.0f));
        o43Var.setBottomPadding(gl.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(fe8 fe8Var) {
        if (fe8Var == null) {
            return;
        }
        this.b = fe8Var;
        setVisibility(0);
        this.F = false;
        o43 o43Var = this.h;
        boolean z = true;
        o43Var.K = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        fe8Var.getLocationOnScreen(this.y);
        kr6 kr6Var = fe8Var.J0;
        if (kr6Var == null) {
            kr6Var = null;
        }
        o43Var.p(fe8Var.getOrientation(), this.E, kr6Var);
        float rotation = o43Var.getRotation();
        z43 z43Var = this.n;
        z43Var.setRotation(rotation);
        lm lmVar = this.c;
        if (kr6Var != null) {
            z43Var.b(kr6Var.d);
            if (kr6Var.k == 0) {
                z = false;
            }
            z43Var.setRotated(z);
            z43Var.setMirrored(kr6Var.l);
            lmVar.f(kr6Var.l, false);
        } else {
            z43Var.b(0.0f);
            z43Var.setRotated(false);
            z43Var.setMirrored(false);
            lmVar.getClass();
            lmVar.e(false, 0.0f);
        }
        o43Var.r(false);
        v43 v43Var = this.e;
        v43Var.setVisibility(0);
        v43Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        o43 o43Var = this.h;
        CropAreaView cropAreaView = o43Var.a;
        CropAreaView cropAreaView2 = o43Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
