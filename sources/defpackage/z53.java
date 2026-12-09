package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class z53 extends FrameLayout {
    public final d63 E;
    public boolean F;
    public final vjb a;
    public qh8 b;
    public final gn c;
    public final gn d;
    public final y53 e;
    public final FrameLayout f;
    public final r53 h;
    public final c63 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public z53(Context context, vjb vjbVar) {
        super(context);
        this.s = 0.0f;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.E = new Object();
        this.a = vjbVar;
        y53 y53Var = new y53(this, context);
        this.e = y53Var;
        t63 t63Var = t63.h;
        this.c = new gn(y53Var, 0L, 320L, t63Var);
        this.d = new gn(y53Var, 0L, 320L, t63Var);
        r53 r53Var = new r53(this, context, (byte) 1);
        this.h = r53Var;
        r53Var.setListener(new a55(this, (byte) 21));
        addView(r53Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, k1f.e(-1, -1, 119));
        c63 c63Var = new c63(context);
        this.n = c63Var;
        c63Var.setListener(new s53(this, (byte) 1));
        frameLayout.addView(c63Var, k1f.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, k1f.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        lu2.s(textView, 1, 14.0f);
        textView.setBackground(nwb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(kh6.M0(2131752563, null));
        textView.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView, k1f.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final z53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z53 z53Var = this.b;
                switch (b) {
                    case 0:
                        ((sjb) z53Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        z53Var.h.l(true);
                        c63 c63Var2 = z53Var.n;
                        c63Var2.setRotated(false);
                        c63Var2.setMirrored(false);
                        c63Var2.b(0.0f);
                        return;
                    default:
                        qh8 qh8Var = z53Var.b;
                        if (qh8Var != null) {
                            qh8Var.J0 = new zt6();
                            z53Var.h.a(z53Var.b.J0);
                            qh8 qh8Var2 = z53Var.b;
                            qh8Var2.J0.z = qh8Var2.getOrientation();
                            z53Var.b.k();
                            z53Var.b.requestLayout();
                            z53Var.b.B0.requestLayout();
                            z53Var.b.B0.invalidate();
                            z53Var.b.B0.post(new ab2(z53Var, (byte) 25));
                        }
                        ((sjb) z53Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(bm.o());
        textView2.setBackground(nwb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(kh6.M0(2131751654, null));
        textView2.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView2, k1f.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final z53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z53 z53Var = this.b;
                switch (b) {
                    case 0:
                        ((sjb) z53Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        z53Var.h.l(true);
                        c63 c63Var2 = z53Var.n;
                        c63Var2.setRotated(false);
                        c63Var2.setMirrored(false);
                        c63Var2.b(0.0f);
                        return;
                    default:
                        qh8 qh8Var = z53Var.b;
                        if (qh8Var != null) {
                            qh8Var.J0 = new zt6();
                            z53Var.h.a(z53Var.b.J0);
                            qh8 qh8Var2 = z53Var.b;
                            qh8Var2.J0.z = qh8Var2.getOrientation();
                            z53Var.b.k();
                            z53Var.b.requestLayout();
                            z53Var.b.B0.requestLayout();
                            z53Var.b.B0.invalidate();
                            z53Var.b.B0.post(new ab2(z53Var, (byte) 25));
                        }
                        ((sjb) z53Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(bm.o());
        textView3.setBackground(nwb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(kh6.M0(2131744275, null));
        textView3.setPadding(bm.M(12.0f), 0, bm.M(12.0f), 0);
        frameLayout2.addView(textView3, k1f.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final z53 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z53 z53Var = this.b;
                switch (b) {
                    case 0:
                        ((sjb) z53Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        z53Var.h.l(true);
                        c63 c63Var2 = z53Var.n;
                        c63Var2.setRotated(false);
                        c63Var2.setMirrored(false);
                        c63Var2.b(0.0f);
                        return;
                    default:
                        qh8 qh8Var = z53Var.b;
                        if (qh8Var != null) {
                            qh8Var.J0 = new zt6();
                            z53Var.h.a(z53Var.b.J0);
                            qh8 qh8Var2 = z53Var.b;
                            qh8Var2.J0.z = qh8Var2.getOrientation();
                            z53Var.b.k();
                            z53Var.b.requestLayout();
                            z53Var.b.B0.requestLayout();
                            z53Var.b.B0.invalidate();
                            z53Var.b.B0.post(new ab2(z53Var, (byte) 25));
                        }
                        ((sjb) z53Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        new LinearLayout(context);
    }

    public int getCurrentHeight() {
        qh8 qh8Var = this.b;
        if (qh8Var == null) {
            return 1;
        }
        if (qh8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
            return this.b.getContentHeight();
        }
        return this.b.getContentWidth();
    }

    public int getCurrentWidth() {
        qh8 qh8Var = this.b;
        if (qh8Var == null) {
            return 1;
        }
        if (qh8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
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
        r53 r53Var = this.h;
        r53Var.setTopPadding(bm.M(52.0f));
        r53Var.setBottomPadding(bm.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(qh8 qh8Var) {
        if (qh8Var == null) {
            return;
        }
        this.b = qh8Var;
        setVisibility(0);
        this.F = false;
        r53 r53Var = this.h;
        boolean z = true;
        r53Var.K = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        qh8Var.getLocationOnScreen(this.y);
        zt6 zt6Var = qh8Var.J0;
        if (zt6Var == null) {
            zt6Var = null;
        }
        r53Var.p(qh8Var.getOrientation(), this.E, zt6Var);
        float rotation = r53Var.getRotation();
        c63 c63Var = this.n;
        c63Var.setRotation(rotation);
        gn gnVar = this.c;
        if (zt6Var != null) {
            c63Var.b(zt6Var.d);
            if (zt6Var.k == 0) {
                z = false;
            }
            c63Var.setRotated(z);
            c63Var.setMirrored(zt6Var.l);
            gnVar.f(zt6Var.l, false);
        } else {
            c63Var.b(0.0f);
            c63Var.setRotated(false);
            c63Var.setMirrored(false);
            gnVar.getClass();
            gnVar.e(false, 0.0f);
        }
        r53Var.r(false);
        y53 y53Var = this.e;
        y53Var.setVisibility(0);
        y53Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        r53 r53Var = this.h;
        CropAreaView cropAreaView = r53Var.a;
        CropAreaView cropAreaView2 = r53Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
