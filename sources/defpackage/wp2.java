package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RecordingCanvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class wp2 extends FrameLayout implements ptb {
    public static final int I = 0;
    public int E;
    public tp2 F;
    public long G;
    public long H;
    public final stb a;
    public final int b;
    public final bf0 c;
    public final TextView d;
    public final bf0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final b61 r;
    public final no2 s;
    public final c35 w;
    public final hm0 x;
    public boolean y;

    public wp2(int i, stb stbVar, Context context) {
        super(context);
        jm0 jm0Var;
        this.E = uub.b;
        this.a = stbVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            c35 c35Var = new c35(null);
            this.w = c35Var;
            c35Var.m(pl.M(7.0f), vy.g());
            c35Var.n = true;
            jm0Var = new jm0(c35Var, c35Var, c35Var);
        } else {
            this.w = null;
            z25 z25Var = new z25();
            z25Var.a(-16777216);
            jm0Var = new jm0(z25Var, z25Var, z25Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        bf0 bf0Var = new bf0(context);
        this.c = bf0Var;
        bf0Var.setRoundRadius(pl.M(52.0f) / 2);
        addView(bf0Var, sye.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        no2 no2Var = new no2(2131231985, 0);
        this.s = no2Var;
        no2Var.r = pl.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(pl.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(pl.M(1.0f), 0, pl.M(5.0f), 0);
        frameLayout.addView(textView, sye.e(-2, -1, 81));
        addView(frameLayout, sye.n(14.33f, 52, 48, 11, 48, 0, 0));
        hm0 c = jm0Var.c(textView, null, false);
        mm0 mm0Var = new mm0(stbVar);
        mm0Var.e = new w00((byte) 22);
        mm0Var.f(1627389951, 1358954495);
        mm0Var.e(603979776, 603979776);
        mm0Var.d(0, 0);
        mm0Var.n = 0.0f;
        mm0Var.r = 0.0f;
        float O = pl.O(0.43f);
        float O2 = pl.O(0.43f);
        mm0Var.f = O;
        mm0Var.h = O2;
        c.q(mm0Var);
        c.s(pl.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(pl.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, sye.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        bf0 bf0Var2 = new bf0(context);
        this.e = bf0Var2;
        bf0Var2.setRoundRadius(pl.M(8.0f));
        bf0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final wp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wp2 wp2Var = this.b;
                switch (b) {
                    case 0:
                        tp2 tp2Var = wp2Var.F;
                        if (tp2Var != null) {
                            long j = wp2Var.H;
                            vq2 vq2Var = ((wq2) tp2Var).h;
                            if (vq2Var != null) {
                                vq2Var.E(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        tp2 tp2Var2 = wp2Var.F;
                        if (tp2Var2 != null) {
                            long j2 = wp2Var.H;
                            vq2 vq2Var2 = ((wq2) tp2Var2).h;
                            if (vq2Var2 != null) {
                                vq2Var2.E(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        tp2 tp2Var3 = wp2Var.F;
                        if (tp2Var3 != null) {
                            ((wq2) tp2Var3).g(wp2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        tp2 tp2Var4 = wp2Var.F;
                        if (tp2Var4 != null) {
                            ((wq2) tp2Var4).g(wp2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(bf0Var2, sye.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final wp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wp2 wp2Var = this.b;
                switch (b) {
                    case 0:
                        tp2 tp2Var = wp2Var.F;
                        if (tp2Var != null) {
                            long j = wp2Var.H;
                            vq2 vq2Var = ((wq2) tp2Var).h;
                            if (vq2Var != null) {
                                vq2Var.E(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        tp2 tp2Var2 = wp2Var.F;
                        if (tp2Var2 != null) {
                            long j2 = wp2Var.H;
                            vq2 vq2Var2 = ((wq2) tp2Var2).h;
                            if (vq2Var2 != null) {
                                vq2Var2.E(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        tp2 tp2Var3 = wp2Var.F;
                        if (tp2Var3 != null) {
                            ((wq2) tp2Var3).g(wp2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        tp2 tp2Var4 = wp2Var.F;
                        if (tp2Var4 != null) {
                            ((wq2) tp2Var4).g(wp2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView m = op8.m(linearLayout, textView3, sye.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = m;
        m.setTextSize(1, 13.0f);
        int M = pl.M(12.0f);
        int i2 = wtb.D6;
        ShapeDrawable b0 = wtb.b0(M, wtb.p1(0.14f, wtb.v0(i2, stbVar)));
        qub K = uub.K(0.14f, i2);
        m.setBackground(b0);
        uub.j(m, b0, K, null, stbVar);
        m.setPadding(pl.M(4.0f), pl.M(1.0f), pl.M(8.0f), pl.M(1.66f));
        m.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new no2(2131231949, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) qf6.M0(2131751856, null));
        m.setText(spannableStringBuilder);
        m.setVisibility(8);
        linearLayout.addView(m, sye.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        b61 b61Var = new b61(stbVar, context, true);
        this.r = b61Var;
        b61Var.setUseWrapContent(true);
        b61Var.setPadding(pl.M(15.0f), 0, pl.M(15.0f), 0);
        b61Var.f();
        b61Var.e();
        int i3 = wtb.z6;
        b61Var.setColor(wtb.p1(0.14f, wtb.v0(i3, stbVar)));
        b61Var.setTextColor(wtb.w0(null, wtb.G6, false));
        if (b61Var.getBackground() != null) {
            Drawable background = b61Var.getBackground();
            qub K2 = uub.K(0.14f, i3);
            b61Var.setBackground(background);
            uub.j(b61Var, background, K2, null, stbVar);
        }
        b61Var.i(qf6.M0(2131751561, null), false, true);
        b61Var.setOnClickListener(new View.OnClickListener(this) {
            public final wp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wp2 wp2Var = this.b;
                switch (b) {
                    case 0:
                        tp2 tp2Var = wp2Var.F;
                        if (tp2Var != null) {
                            long j = wp2Var.H;
                            vq2 vq2Var = ((wq2) tp2Var).h;
                            if (vq2Var != null) {
                                vq2Var.E(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        tp2 tp2Var2 = wp2Var.F;
                        if (tp2Var2 != null) {
                            long j2 = wp2Var.H;
                            vq2 vq2Var2 = ((wq2) tp2Var2).h;
                            if (vq2Var2 != null) {
                                vq2Var2.E(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        tp2 tp2Var3 = wp2Var.F;
                        if (tp2Var3 != null) {
                            ((wq2) tp2Var3).g(wp2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        tp2 tp2Var4 = wp2Var.F;
                        if (tp2Var4 != null) {
                            ((wq2) tp2Var4).g(wp2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(b61Var, sye.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        b61 b61Var2 = new b61(stbVar, context, true);
        b61Var2.setUseWrapContent(true);
        b61Var2.setPadding(pl.M(15.0f), 0, pl.M(15.0f), 0);
        b61Var2.f();
        b61Var2.i(qf6.M0(2131754479, null), false, true);
        b61Var2.setOnClickListener(new View.OnClickListener(this) {
            public final wp2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                wp2 wp2Var = this.b;
                switch (b) {
                    case 0:
                        tp2 tp2Var = wp2Var.F;
                        if (tp2Var != null) {
                            long j = wp2Var.H;
                            vq2 vq2Var = ((wq2) tp2Var).h;
                            if (vq2Var != null) {
                                vq2Var.E(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        tp2 tp2Var2 = wp2Var.F;
                        if (tp2Var2 != null) {
                            long j2 = wp2Var.H;
                            vq2 vq2Var2 = ((wq2) tp2Var2).h;
                            if (vq2Var2 != null) {
                                vq2Var2.E(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        tp2 tp2Var3 = wp2Var.F;
                        if (tp2Var3 != null) {
                            ((wq2) tp2Var3).g(wp2Var.G, false);
                            return;
                        }
                        return;
                    default:
                        tp2 tp2Var4 = wp2Var.F;
                        if (tp2Var4 != null) {
                            ((wq2) tp2Var4).g(wp2Var.G, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(b61Var2, sye.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, sye.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, sye.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.E;
        int i2 = uub.b;
        if (i != i2) {
            this.E = i2;
            try {
                b61 b61Var = this.r;
                if (b61Var != null) {
                    b61Var.setTextColor(wtb.w0(null, wtb.G6, false));
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(pl.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, wtb.j0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        c35 c35Var;
        bf0 bf0Var;
        if (Build.VERSION.SDK_INT >= 31 && (c35Var = this.w) != null && view == (bf0Var = this.c)) {
            int M = pl.M(9.0f);
            int left = bf0Var.getLeft() - M;
            int top = bf0Var.getTop() - M;
            int M2 = pl.M(52.0f) + (M << 1);
            RecordingCanvas i = c35Var.i(M2, M2);
            i.translate(-left, -top);
            i.drawColor(wtb.v0(wtb.d6, this.a));
            i.save();
            float f = M2 / 2.0f;
            i.scale(1.125f, 1.125f, f, f);
            super.drawChild(i, view, j);
            i.restore();
            i.drawColor(536870912);
            c35Var.j();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int left = this.d.getLeft();
        this.x.i(pl.M(9.0f) + left, pl.M(48.0f));
    }

    @Override
    public final void updateColors() {
        int i = wtb.G6;
        stb stbVar = this.a;
        this.f.setTextColor(wtb.v0(i, stbVar));
        int i2 = wtb.z6;
        this.h.setTextColor(wtb.v0(i2, stbVar));
        this.n.setTextColor(wtb.v0(i2, stbVar));
    }
}
