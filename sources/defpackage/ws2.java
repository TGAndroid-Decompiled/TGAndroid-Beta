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
public final class ws2 extends FrameLayout implements w6c {
    public static final int L = 0;
    public int H;
    public ts2 I;
    public long J;
    public long K;
    public final z6c a;
    public final int b;
    public final yg0 c;
    public final TextView d;
    public final yg0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final d81 r;
    public final nr2 s;
    public final jb5 w;
    public final ho0 x;
    public boolean y;

    public ws2(int i, z6c z6cVar, Context context) {
        super(context);
        jo0 jo0Var;
        this.H = f8c.b;
        this.a = z6cVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            jb5 jb5Var = new jb5(null);
            this.w = jb5Var;
            jb5Var.n(cn.M(7.0f), m00.g());
            jb5Var.n = true;
            jo0Var = new jo0(jb5Var, jb5Var, jb5Var);
        } else {
            this.w = null;
            fb5 fb5Var = new fb5();
            fb5Var.a(-16777216);
            jo0Var = new jo0(fb5Var, fb5Var, fb5Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(52.0f) / 2);
        addView(yg0Var, eff.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        nr2 nr2Var = new nr2(2131231992, 0);
        this.s = nr2Var;
        nr2Var.r = cn.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(cn.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(cn.M(1.0f), 0, cn.M(5.0f), 0);
        frameLayout.addView(textView, eff.e(-2, -1, 81));
        addView(frameLayout, eff.n(14.33f, 52, 48, 11, 48, 0, 0));
        ho0 c = jo0Var.c(textView, null, false);
        mo0 mo0Var = new mo0(z6cVar);
        mo0Var.e = new a00((byte) 24);
        mo0Var.f(1627389951, 1358954495);
        mo0Var.e(603979776, 603979776);
        mo0Var.d(0, 0);
        mo0Var.n = 0.0f;
        mo0Var.r = 0.0f;
        float O = cn.O(0.43f);
        float O2 = cn.O(0.43f);
        mo0Var.f = O;
        mo0Var.h = O2;
        c.q(mo0Var);
        c.s(cn.M(7.0f));
        this.x = c;
        textView.setBackground(c);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTypeface(cn.o());
        textView2.setTextSize(1, 16.0f);
        textView2.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        linearLayout.addView(textView2, eff.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        yg0 yg0Var2 = new yg0(context);
        this.e = yg0Var2;
        yg0Var2.setRoundRadius(cn.M(8.0f));
        yg0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ws2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ws2 ws2Var = this.b;
                switch (b) {
                    case 0:
                        ts2 ts2Var = ws2Var.I;
                        if (ts2Var != null) {
                            long j = ws2Var.K;
                            vt2 vt2Var = ((wt2) ts2Var).h;
                            if (vt2Var != null) {
                                vt2Var.q(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ts2 ts2Var2 = ws2Var.I;
                        if (ts2Var2 != null) {
                            long j2 = ws2Var.K;
                            vt2 vt2Var2 = ((wt2) ts2Var2).h;
                            if (vt2Var2 != null) {
                                vt2Var2.q(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ts2 ts2Var3 = ws2Var.I;
                        if (ts2Var3 != null) {
                            ((wt2) ts2Var3).g(ws2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        ts2 ts2Var4 = ws2Var.I;
                        if (ts2Var4 != null) {
                            ((wt2) ts2Var4).g(ws2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(yg0Var2, eff.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final ws2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ws2 ws2Var = this.b;
                switch (b) {
                    case 0:
                        ts2 ts2Var = ws2Var.I;
                        if (ts2Var != null) {
                            long j = ws2Var.K;
                            vt2 vt2Var = ((wt2) ts2Var).h;
                            if (vt2Var != null) {
                                vt2Var.q(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ts2 ts2Var2 = ws2Var.I;
                        if (ts2Var2 != null) {
                            long j2 = ws2Var.K;
                            vt2 vt2Var2 = ((wt2) ts2Var2).h;
                            if (vt2Var2 != null) {
                                vt2Var2.q(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ts2 ts2Var3 = ws2Var.I;
                        if (ts2Var3 != null) {
                            ((wt2) ts2Var3).g(ws2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        ts2 ts2Var4 = ws2Var.I;
                        if (ts2Var4 != null) {
                            ((wt2) ts2Var4).g(ws2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView l = hd9.l(linearLayout, textView3, eff.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = l;
        l.setTextSize(1, 13.0f);
        int M = cn.M(12.0f);
        int i2 = d7c.x6;
        ShapeDrawable Z = d7c.Z(M, d7c.q1(0.14f, d7c.u0(i2, z6cVar)));
        b8c K = f8c.K(0.14f, i2);
        l.setBackground(Z);
        f8c.j(l, Z, K, null, z6cVar);
        l.setPadding(cn.M(4.0f), cn.M(1.0f), cn.M(8.0f), cn.M(1.66f));
        l.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new nr2(2131231955, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) uo6.M0(2131751822, null));
        l.setText(spannableStringBuilder);
        l.setVisibility(8);
        linearLayout.addView(l, eff.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        d81 d81Var = new d81(z6cVar, context, true);
        this.r = d81Var;
        d81Var.setUseWrapContent(true);
        d81Var.setPadding(cn.M(15.0f), 0, cn.M(15.0f), 0);
        d81Var.f();
        d81Var.e();
        int i3 = d7c.t6;
        d81Var.setColor(d7c.q1(0.14f, d7c.u0(i3, z6cVar)));
        d81Var.setTextColor(d7c.v0(null, d7c.A6, false));
        if (d81Var.getBackground() != null) {
            Drawable background = d81Var.getBackground();
            b8c K2 = f8c.K(0.14f, i3);
            d81Var.setBackground(background);
            f8c.j(d81Var, background, K2, null, z6cVar);
        }
        d81Var.i(uo6.M0(2131751527, null), false, true);
        d81Var.setOnClickListener(new View.OnClickListener(this) {
            public final ws2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ws2 ws2Var = this.b;
                switch (b) {
                    case 0:
                        ts2 ts2Var = ws2Var.I;
                        if (ts2Var != null) {
                            long j = ws2Var.K;
                            vt2 vt2Var = ((wt2) ts2Var).h;
                            if (vt2Var != null) {
                                vt2Var.q(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ts2 ts2Var2 = ws2Var.I;
                        if (ts2Var2 != null) {
                            long j2 = ws2Var.K;
                            vt2 vt2Var2 = ((wt2) ts2Var2).h;
                            if (vt2Var2 != null) {
                                vt2Var2.q(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ts2 ts2Var3 = ws2Var.I;
                        if (ts2Var3 != null) {
                            ((wt2) ts2Var3).g(ws2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        ts2 ts2Var4 = ws2Var.I;
                        if (ts2Var4 != null) {
                            ((wt2) ts2Var4).g(ws2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(d81Var, eff.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        d81 d81Var2 = new d81(z6cVar, context, true);
        d81Var2.setUseWrapContent(true);
        d81Var2.setPadding(cn.M(15.0f), 0, cn.M(15.0f), 0);
        d81Var2.f();
        d81Var2.i(uo6.M0(2131754479, null), false, true);
        d81Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ws2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ws2 ws2Var = this.b;
                switch (b) {
                    case 0:
                        ts2 ts2Var = ws2Var.I;
                        if (ts2Var != null) {
                            long j = ws2Var.K;
                            vt2 vt2Var = ((wt2) ts2Var).h;
                            if (vt2Var != null) {
                                vt2Var.q(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        ts2 ts2Var2 = ws2Var.I;
                        if (ts2Var2 != null) {
                            long j2 = ws2Var.K;
                            vt2 vt2Var2 = ((wt2) ts2Var2).h;
                            if (vt2Var2 != null) {
                                vt2Var2.q(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        ts2 ts2Var3 = ws2Var.I;
                        if (ts2Var3 != null) {
                            ((wt2) ts2Var3).g(ws2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        ts2 ts2Var4 = ws2Var.I;
                        if (ts2Var4 != null) {
                            ((wt2) ts2Var4).g(ws2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(d81Var2, eff.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, eff.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, eff.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.H;
        int i2 = f8c.b;
        if (i != i2) {
            this.H = i2;
            try {
                d81 d81Var = this.r;
                if (d81Var != null) {
                    d81Var.setTextColor(d7c.v0(null, d7c.A6, false));
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(cn.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, d7c.h0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jb5 jb5Var;
        yg0 yg0Var;
        if (Build.VERSION.SDK_INT >= 31 && (jb5Var = this.w) != null && view == (yg0Var = this.c)) {
            int M = cn.M(9.0f);
            int left = yg0Var.getLeft() - M;
            int top = yg0Var.getTop() - M;
            int M2 = cn.M(52.0f) + (M << 1);
            RecordingCanvas j2 = jb5Var.j(M2, M2);
            j2.translate(-left, -top);
            j2.drawColor(d7c.u0(d7c.X5, this.a));
            j2.save();
            float f = M2 / 2.0f;
            j2.scale(1.125f, 1.125f, f, f);
            super.drawChild(j2, view, j);
            j2.restore();
            j2.drawColor(536870912);
            jb5Var.k();
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int left = this.d.getLeft();
        this.x.i(cn.M(9.0f) + left, cn.M(48.0f));
    }

    @Override
    public final void updateColors() {
        int i = d7c.A6;
        z6c z6cVar = this.a;
        this.f.setTextColor(d7c.u0(i, z6cVar));
        int i2 = d7c.t6;
        this.h.setTextColor(d7c.u0(i2, z6cVar));
        this.n.setTextColor(d7c.u0(i2, z6cVar));
    }
}
