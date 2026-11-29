package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.Crop.CropAreaView;
public abstract class x43 extends FrameLayout {
    public final b53 E;
    public boolean F;
    public final heb a;
    public ec8 b;
    public final mn c;
    public final mn d;
    public final w43 e;
    public final FrameLayout f;
    public final p43 h;
    public final a53 n;
    public final FrameLayout r;
    public float s;
    public final int[] w;
    public final int[] x;
    public final int[] y;

    public x43(Context context, heb hebVar) {
        super(context);
        this.s = 0.0f;
        this.w = new int[2];
        this.x = new int[2];
        this.y = new int[2];
        this.E = new Object();
        this.a = hebVar;
        w43 w43Var = new w43(this, context);
        this.e = w43Var;
        r53 r53Var = r53.h;
        this.c = new mn(w43Var, 0L, 320L, r53Var);
        this.d = new mn(w43Var, 0L, 320L, r53Var);
        p43 p43Var = new p43(this, context, (byte) 1);
        this.h = p43Var;
        p43Var.setListener(new tp9(this, (byte) 24));
        addView(p43Var);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, dve.e(-1, -1, 119));
        a53 a53Var = new a53(context);
        this.n = a53Var;
        a53Var.setListener(new q43(this, (byte) 1));
        frameLayout.addView(a53Var, dve.d(-1, -2.0f, 81, 0.0f, 0.0f, 0.0f, 52.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.r = frameLayout2;
        frameLayout.addView(frameLayout2, dve.d(-1, 52.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        ht2.t(textView, 1, 14.0f);
        textView.setBackground(brb.f0(-12763843, 0, -1));
        textView.setTextColor(-1);
        textView.setText(nd6.M0(2131752538, null));
        textView.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        frameLayout2.addView(textView, dve.e(-2, -1, 115));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final x43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x43 x43Var = this.b;
                switch (b) {
                    case 0:
                        ((eeb) x43Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        x43Var.h.l(true);
                        a53 a53Var2 = x43Var.n;
                        a53Var2.setRotated(false);
                        a53Var2.setMirrored(false);
                        a53Var2.b(0.0f);
                        return;
                    default:
                        ec8 ec8Var = x43Var.b;
                        if (ec8Var != null) {
                            ec8Var.J0 = new dq6();
                            x43Var.h.a(x43Var.b.J0);
                            ec8 ec8Var2 = x43Var.b;
                            ec8Var2.J0.z = ec8Var2.getOrientation();
                            x43Var.b.k();
                            x43Var.b.requestLayout();
                            x43Var.b.B0.requestLayout();
                            x43Var.b.B0.invalidate();
                            x43Var.b.B0.post(new rd2(x43Var, (byte) 23));
                        }
                        ((eeb) x43Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTypeface(hm.o());
        textView2.setBackground(brb.f0(-12763843, 0, -1));
        textView2.setTextColor(-1);
        textView2.setText(nd6.M0(2131751629, null));
        textView2.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        frameLayout2.addView(textView2, dve.e(-2, -1, 113));
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final x43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x43 x43Var = this.b;
                switch (b) {
                    case 0:
                        ((eeb) x43Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        x43Var.h.l(true);
                        a53 a53Var2 = x43Var.n;
                        a53Var2.setRotated(false);
                        a53Var2.setMirrored(false);
                        a53Var2.b(0.0f);
                        return;
                    default:
                        ec8 ec8Var = x43Var.b;
                        if (ec8Var != null) {
                            ec8Var.J0 = new dq6();
                            x43Var.h.a(x43Var.b.J0);
                            ec8 ec8Var2 = x43Var.b;
                            ec8Var2.J0.z = ec8Var2.getOrientation();
                            x43Var.b.k();
                            x43Var.b.requestLayout();
                            x43Var.b.B0.requestLayout();
                            x43Var.b.B0.invalidate();
                            x43Var.b.B0.post(new rd2(x43Var, (byte) 23));
                        }
                        ((eeb) x43Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        TextView textView3 = new TextView(context);
        textView3.setTextSize(1, 14.0f);
        textView3.setTypeface(hm.o());
        textView3.setBackground(brb.f0(-12763843, 0, -1));
        textView3.setTextColor(-15098625);
        textView3.setText(nd6.M0(2131744310, null));
        textView3.setPadding(hm.L(12.0f), 0, hm.L(12.0f), 0);
        frameLayout2.addView(textView3, dve.e(-2, -1, 117));
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final x43 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                x43 x43Var = this.b;
                switch (b) {
                    case 0:
                        ((eeb) x43Var).G.l0(-1, false, true);
                        return;
                    case 1:
                        x43Var.h.l(true);
                        a53 a53Var2 = x43Var.n;
                        a53Var2.setRotated(false);
                        a53Var2.setMirrored(false);
                        a53Var2.b(0.0f);
                        return;
                    default:
                        ec8 ec8Var = x43Var.b;
                        if (ec8Var != null) {
                            ec8Var.J0 = new dq6();
                            x43Var.h.a(x43Var.b.J0);
                            ec8 ec8Var2 = x43Var.b;
                            ec8Var2.J0.z = ec8Var2.getOrientation();
                            x43Var.b.k();
                            x43Var.b.requestLayout();
                            x43Var.b.B0.requestLayout();
                            x43Var.b.B0.invalidate();
                            x43Var.b.B0.post(new rd2(x43Var, (byte) 23));
                        }
                        ((eeb) x43Var).G.l0(-1, false, true);
                        return;
                }
            }
        });
        new LinearLayout(context);
    }

    public int getCurrentHeight() {
        ec8 ec8Var = this.b;
        if (ec8Var == null) {
            return 1;
        }
        if (ec8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
            return this.b.getContentHeight();
        }
        return this.b.getContentWidth();
    }

    public int getCurrentWidth() {
        ec8 ec8Var = this.b;
        if (ec8Var == null) {
            return 1;
        }
        if (ec8Var.getOrientation() != 90 && this.b.getOrientation() != 270) {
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
        p43 p43Var = this.h;
        p43Var.setTopPadding(hm.L(52.0f));
        p43Var.setBottomPadding(hm.L(116.0f) + this.f.getPaddingBottom());
        super.onLayout(z, i, i2, i3, i4);
    }

    public void set(ec8 ec8Var) {
        if (ec8Var == null) {
            return;
        }
        this.b = ec8Var;
        setVisibility(0);
        this.F = false;
        p43 p43Var = this.h;
        boolean z = true;
        p43Var.K = true;
        getLocationOnScreen(this.w);
        this.a.getLocationOnScreen(this.x);
        ec8Var.getLocationOnScreen(this.y);
        dq6 dq6Var = ec8Var.J0;
        if (dq6Var == null) {
            dq6Var = null;
        }
        p43Var.p(ec8Var.getOrientation(), this.E, dq6Var);
        float rotation = p43Var.getRotation();
        a53 a53Var = this.n;
        a53Var.setRotation(rotation);
        mn mnVar = this.c;
        if (dq6Var != null) {
            a53Var.b(dq6Var.d);
            if (dq6Var.k == 0) {
                z = false;
            }
            a53Var.setRotated(z);
            a53Var.setMirrored(dq6Var.l);
            mnVar.f(dq6Var.l, false);
        } else {
            a53Var.b(0.0f);
            a53Var.setRotated(false);
            a53Var.setMirrored(false);
            mnVar.getClass();
            mnVar.e(false, 0.0f);
        }
        p43Var.r(false);
        w43 w43Var = this.e;
        w43Var.setVisibility(0);
        w43Var.invalidate();
    }

    public void setAppearProgress(float f) {
        if (Math.abs(this.s - f) < 0.001f) {
            return;
        }
        this.s = f;
        this.e.invalidate();
        p43 p43Var = this.h;
        CropAreaView cropAreaView = p43Var.a;
        CropAreaView cropAreaView2 = p43Var.a;
        cropAreaView.setDimAlpha(0.5f * f);
        cropAreaView2.setFrameAlpha(f);
        cropAreaView2.invalidate();
    }
}
