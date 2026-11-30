package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class z33 extends FrameLayout {
    public final d43 E;
    public boolean F;
    public final ydb a;
    public vb8 b;
    public final lm c;
    public final lm d;
    public final y33 e;
    public final FrameLayout f;
    public final r33 h;
    public final c43 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public z33(Context context, ydb ydbVar) {
        super(context);
        this.s = 0.0f;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.E = new Object();
        this.a = ydbVar;
        y33 y33Var = new y33(this, context);
        this.e = y33Var;
        t43 t43Var = t43.h;
        this.c = new lm(y33Var, 0L, 320L, t43Var);
        this.d = new lm(y33Var, 0L, 320L, t43Var);
        r33 r33Var = new r33(this, context, (byte) 1);
        this.h = r33Var;
        r33Var.setListener(new kp9(this, (byte) 24));
        addView(r33Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, que.e(-1, -1, 119));
        c43 c43Var = new c43(context);
        this.n = c43Var;
        c43Var.setListener(new s33(this, (byte) 1));
        frameLayout.addView(c43Var, que.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, que.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        ks2.t(textView, 1, 14.0f);
        textView.setBackground(pqb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(sc6.M0(2131752562, null));
        textView.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView, que.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final z33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z33 z33Var = this.b;
                switch (b) {
                    case 0:
                        ((vdb) z33Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        z33Var.h.l(true);
                        c43 c43Var2 = z33Var.n;
                        c43Var2.setRotated(false);
                        c43Var2.setMirrored(false);
                        c43Var2.b(0.0f);
                        return;
                    default:
                        vb8 vb8Var = z33Var.b;
                        if (vb8Var != null) {
                            vb8Var.J0 = new jp6();
                            z33Var.h.a(z33Var.b.J0);
                            vb8 vb8Var2 = z33Var.b;
                            vb8Var2.J0.z = vb8Var2.getOrientation();
                            z33Var.b.k();
                            z33Var.b.requestLayout();
                            z33Var.b.B0.requestLayout();
                            z33Var.b.B0.invalidate();
                            z33Var.b.B0.post(new ee2(z33Var, (byte) 21));
                        }
                        ((vdb) z33Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(gl.o());
        textView2.setBackground(pqb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(sc6.M0(2131751653, null));
        textView2.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView2, que.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final z33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z33 z33Var = this.b;
                switch (b) {
                    case 0:
                        ((vdb) z33Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        z33Var.h.l(true);
                        c43 c43Var2 = z33Var.n;
                        c43Var2.setRotated(false);
                        c43Var2.setMirrored(false);
                        c43Var2.b(0.0f);
                        return;
                    default:
                        vb8 vb8Var = z33Var.b;
                        if (vb8Var != null) {
                            vb8Var.J0 = new jp6();
                            z33Var.h.a(z33Var.b.J0);
                            vb8 vb8Var2 = z33Var.b;
                            vb8Var2.J0.z = vb8Var2.getOrientation();
                            z33Var.b.k();
                            z33Var.b.requestLayout();
                            z33Var.b.B0.requestLayout();
                            z33Var.b.B0.invalidate();
                            z33Var.b.B0.post(new ee2(z33Var, (byte) 21));
                        }
                        ((vdb) z33Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(gl.o());
        textView3.setBackground(pqb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(sc6.M0(2131744334, null));
        textView3.setPadding(gl.M(12.0f), 0, gl.M(12.0f), 0);
        frameLayout2.addView(textView3, que.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final z33 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                z33 z33Var = this.b;
                switch (b) {
                    case 0:
                        ((vdb) z33Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        z33Var.h.l(true);
                        c43 c43Var2 = z33Var.n;
                        c43Var2.setRotated(false);
                        c43Var2.setMirrored(false);
                        c43Var2.b(0.0f);
                        return;
                    default:
                        vb8 vb8Var = z33Var.b;
                        if (vb8Var != null) {
                            vb8Var.J0 = new jp6();
                            z33Var.h.a(z33Var.b.J0);
                            vb8 vb8Var2 = z33Var.b;
                            vb8Var2.J0.z = vb8Var2.getOrientation();
                            z33Var.b.k();
                            z33Var.b.requestLayout();
                            z33Var.b.B0.requestLayout();
                            z33Var.b.B0.invalidate();
                            z33Var.b.B0.post(new ee2(z33Var, (byte) 21));
                        }
                        ((vdb) z33Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        new LinearLayout(context);
    }

    public int getCurrentHeight() {
        vb8 vb8Var = this.b;
        if (vb8Var == null) {
            return 1;
        }
        if (vb8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
            return this.b.getContentHeight();
        }
        return this.b.getContentWidth();
    }

    public int getCurrentWidth() {
        vb8 vb8Var = this.b;
        if (vb8Var == null) {
            return 1;
        }
        if (vb8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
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
        r33 r33Var = this.h;
        r33Var.setTopPadding(gl.M(52.0f));
        r33Var.setBottomPadding(gl.M(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(vb8 vb8Var) {
        if (vb8Var == null) {
            return;
        }
        this.b = vb8Var;
        setVisibility(0);
        this.F = false;
        r33 r33Var = this.h;
        boolean z = true;
        r33Var.K = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        vb8Var.getLocationOnScreen(this.y);
        jp6 jp6Var = vb8Var.J0;
        if (jp6Var == null) {
            jp6Var = null;
        }
        r33Var.p(vb8Var.getOrientation(), this.E, jp6Var);
        float rotation = r33Var.getRotation();
        c43 c43Var = this.n;
        c43Var.setRotation(rotation);
        lm lmVar = this.c;
        if (jp6Var != null) {
            c43Var.b(jp6Var.d);
            if (jp6Var.k == 0) {
                z = false;
            }
            c43Var.setRotated(z);
            c43Var.setMirrored(jp6Var.l);
            lmVar.f(jp6Var.l, false);
        } else {
            c43Var.b(0.0f);
            c43Var.setRotated(false);
            c43Var.setMirrored(false);
            lmVar.getClass();
            lmVar.e(false, 0.0f);
        }
        r33Var.r(false);
        y33 y33Var = this.e;
        y33Var.setVisibility(0);
        y33Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        r33 r33Var = this.h;
        CropAreaView cropAreaView = r33Var.a;
        CropAreaView cropAreaView2 = r33Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
