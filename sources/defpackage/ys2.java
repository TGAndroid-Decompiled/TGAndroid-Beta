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
public final class ys2 extends FrameLayout implements e8c {
    public static final int L = 0;
    public int H;
    public vs2 I;
    public long J;
    public long K;
    public final h8c a;
    public final int b;
    public final yg0 c;
    public final TextView d;
    public final yg0 e;
    public final TextView f;
    public final TextView h;
    public final TextView n;
    public final f81 r;
    public final pr2 s;
    public final lb5 w;
    public final io0 x;
    public boolean y;

    public ys2(int i, h8c h8cVar, Context context) {
        super(context);
        ko0 ko0Var;
        this.H = n9c.b;
        this.a = h8cVar;
        this.b = i;
        if (Build.VERSION.SDK_INT >= 31) {
            lb5 lb5Var = new lb5(null);
            this.w = lb5Var;
            lb5Var.n(cn.M(7.0f), m00.g());
            lb5Var.n = true;
            ko0Var = new ko0(lb5Var, lb5Var, lb5Var);
        } else {
            this.w = null;
            hb5 hb5Var = new hb5();
            hb5Var.a(-16777216);
            ko0Var = new ko0(hb5Var, hb5Var, hb5Var);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(52.0f) / 2);
        addView(yg0Var, mgf.d(52, 52.0f, 51, 11.0f, 9.0f, 0.0f, 0.0f));
        pr2 pr2Var = new pr2(2131231992, 0);
        this.s = pr2Var;
        pr2Var.r = cn.M(2.0f);
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTypeface(cn.o());
        textView.setVisibility(8);
        textView.setTextSize(1, 9.33f);
        textView.setTextColor(-1);
        textView.setGravity(17);
        textView.setPadding(cn.M(1.0f), 0, cn.M(5.0f), 0);
        frameLayout.addView(textView, mgf.e(-2, -1, 81));
        addView(frameLayout, mgf.n(14.33f, 52, 48, 11, 48, 0, 0));
        io0 c = ko0Var.c(textView, null, false);
        no0 no0Var = new no0(h8cVar);
        no0Var.e = new a00((byte) 24);
        no0Var.f(1627389951, 1358954495);
        no0Var.e(603979776, 603979776);
        no0Var.d(0, 0);
        no0Var.n = 0.0f;
        no0Var.r = 0.0f;
        float O = cn.O(0.43f);
        float O2 = cn.O(0.43f);
        no0Var.f = O;
        no0Var.h = O2;
        c.q(no0Var);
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
        linearLayout.addView(textView2, mgf.k(0.0f, 10.0f, 0.0f, 1.33f, -1, -2));
        yg0 yg0Var2 = new yg0(context);
        this.e = yg0Var2;
        yg0Var2.setRoundRadius(cn.M(8.0f));
        yg0Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ys2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ys2 ys2Var = this.b;
                switch (b) {
                    case 0:
                        vs2 vs2Var = ys2Var.I;
                        if (vs2Var != null) {
                            long j = ys2Var.K;
                            xt2 xt2Var = ((yt2) vs2Var).h;
                            if (xt2Var != null) {
                                xt2Var.q(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        vs2 vs2Var2 = ys2Var.I;
                        if (vs2Var2 != null) {
                            long j2 = ys2Var.K;
                            xt2 xt2Var2 = ((yt2) vs2Var2).h;
                            if (xt2Var2 != null) {
                                xt2Var2.q(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        vs2 vs2Var3 = ys2Var.I;
                        if (vs2Var3 != null) {
                            ((yt2) vs2Var3).g(ys2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        vs2 vs2Var4 = ys2Var.I;
                        if (vs2Var4 != null) {
                            ((yt2) vs2Var4).g(ys2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        addView(yg0Var2, mgf.d(16, 16.0f, 51, 75.0f, 35.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.h = textView3;
        textView3.setTextSize(1, 13.0f);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        textView3.setOnClickListener(new View.OnClickListener(this) {
            public final ys2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ys2 ys2Var = this.b;
                switch (b) {
                    case 0:
                        vs2 vs2Var = ys2Var.I;
                        if (vs2Var != null) {
                            long j = ys2Var.K;
                            xt2 xt2Var = ((yt2) vs2Var).h;
                            if (xt2Var != null) {
                                xt2Var.q(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        vs2 vs2Var2 = ys2Var.I;
                        if (vs2Var2 != null) {
                            long j2 = ys2Var.K;
                            xt2 xt2Var2 = ((yt2) vs2Var2).h;
                            if (xt2Var2 != null) {
                                xt2Var2.q(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        vs2 vs2Var3 = ys2Var.I;
                        if (vs2Var3 != null) {
                            ((yt2) vs2Var3).g(ys2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        vs2 vs2Var4 = ys2Var.I;
                        if (vs2Var4 != null) {
                            ((yt2) vs2Var4).g(ys2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        TextView l = dg9.l(linearLayout, textView3, mgf.k(20.0f, 0.0f, 0.0f, 1.33f, -1, -2), context);
        this.n = l;
        l.setTextSize(1, 13.0f);
        int M = cn.M(12.0f);
        int i2 = l8c.x6;
        ShapeDrawable Z = l8c.Z(M, l8c.q1(0.14f, l8c.u0(i2, h8cVar)));
        j9c K = n9c.K(0.14f, i2);
        l.setBackground(Z);
        n9c.j(l, Z, K, null, h8cVar);
        l.setPadding(cn.M(4.0f), cn.M(1.0f), cn.M(8.0f), cn.M(1.66f));
        l.setSingleLine(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "* ");
        spannableStringBuilder.setSpan(new pr2(2131231955, 0), 0, 1, 33);
        spannableStringBuilder.append((CharSequence) xo6.M0(2131751822, null));
        l.setText(spannableStringBuilder);
        l.setVisibility(8);
        linearLayout.addView(l, mgf.k(0.0f, 7.0f, 0.0f, 1.33f, -2, -2));
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setClipChildren(false);
        f81 f81Var = new f81(h8cVar, context, true);
        this.r = f81Var;
        f81Var.setUseWrapContent(true);
        f81Var.setPadding(cn.M(15.0f), 0, cn.M(15.0f), 0);
        f81Var.f();
        f81Var.e();
        int i3 = l8c.t6;
        f81Var.setColor(l8c.q1(0.14f, l8c.u0(i3, h8cVar)));
        f81Var.setTextColor(l8c.v0(null, l8c.A6, false));
        if (f81Var.getBackground() != null) {
            Drawable background = f81Var.getBackground();
            j9c K2 = n9c.K(0.14f, i3);
            f81Var.setBackground(background);
            n9c.j(f81Var, background, K2, null, h8cVar);
        }
        f81Var.i(xo6.M0(2131751527, null), false, true);
        f81Var.setOnClickListener(new View.OnClickListener(this) {
            public final ys2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ys2 ys2Var = this.b;
                switch (b) {
                    case 0:
                        vs2 vs2Var = ys2Var.I;
                        if (vs2Var != null) {
                            long j = ys2Var.K;
                            xt2 xt2Var = ((yt2) vs2Var).h;
                            if (xt2Var != null) {
                                xt2Var.q(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        vs2 vs2Var2 = ys2Var.I;
                        if (vs2Var2 != null) {
                            long j2 = ys2Var.K;
                            xt2 xt2Var2 = ((yt2) vs2Var2).h;
                            if (xt2Var2 != null) {
                                xt2Var2.q(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        vs2 vs2Var3 = ys2Var.I;
                        if (vs2Var3 != null) {
                            ((yt2) vs2Var3).g(ys2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        vs2 vs2Var4 = ys2Var.I;
                        if (vs2Var4 != null) {
                            ((yt2) vs2Var4).g(ys2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(f81Var, mgf.q(-2, 30, 0.0f, 16, 0, 0, 4, 0));
        f81 f81Var2 = new f81(h8cVar, context, true);
        f81Var2.setUseWrapContent(true);
        f81Var2.setPadding(cn.M(15.0f), 0, cn.M(15.0f), 0);
        f81Var2.f();
        f81Var2.i(xo6.M0(2131754479, null), false, true);
        f81Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ys2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ys2 ys2Var = this.b;
                switch (b) {
                    case 0:
                        vs2 vs2Var = ys2Var.I;
                        if (vs2Var != null) {
                            long j = ys2Var.K;
                            xt2 xt2Var = ((yt2) vs2Var).h;
                            if (xt2Var != null) {
                                xt2Var.q(j);
                                return;
                            }
                            return;
                        }
                        return;
                    case 1:
                        vs2 vs2Var2 = ys2Var.I;
                        if (vs2Var2 != null) {
                            long j2 = ys2Var.K;
                            xt2 xt2Var2 = ((yt2) vs2Var2).h;
                            if (xt2Var2 != null) {
                                xt2Var2.q(j2);
                                return;
                            }
                            return;
                        }
                        return;
                    case 2:
                        vs2 vs2Var3 = ys2Var.I;
                        if (vs2Var3 != null) {
                            ((yt2) vs2Var3).g(ys2Var.J, false);
                            return;
                        }
                        return;
                    default:
                        vs2 vs2Var4 = ys2Var.I;
                        if (vs2Var4 != null) {
                            ((yt2) vs2Var4).g(ys2Var.J, true);
                            return;
                        }
                        return;
                }
            }
        });
        linearLayout2.addView(f81Var2, mgf.q(-2, 30, 0.0f, 16, 4, 0, 0, 0));
        linearLayout.addView(linearLayout2, mgf.t(-1, -2, 0, 0, 10, 0, 0));
        addView(linearLayout, mgf.d(-1, -2.0f, 48, 75.0f, 0.0f, 0.0f, 13.0f));
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int i = this.H;
        int i2 = n9c.b;
        if (i != i2) {
            this.H = i2;
            try {
                f81 f81Var = this.r;
                if (f81Var != null) {
                    f81Var.setTextColor(l8c.v0(null, l8c.A6, false));
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
        if (this.y) {
            canvas2 = canvas;
            canvas2.drawLine(cn.M(76.0f), getHeight() - 1, getMeasuredWidth(), getHeight() - 1, l8c.h0);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lb5 lb5Var;
        yg0 yg0Var;
        if (Build.VERSION.SDK_INT >= 31 && (lb5Var = this.w) != null && view == (yg0Var = this.c)) {
            int M = cn.M(9.0f);
            int left = yg0Var.getLeft() - M;
            int top = yg0Var.getTop() - M;
            int M2 = cn.M(52.0f) + (M << 1);
            RecordingCanvas j2 = lb5Var.j(M2, M2);
            j2.translate(-left, -top);
            j2.drawColor(l8c.u0(l8c.X5, this.a));
            j2.save();
            float f = M2 / 2.0f;
            j2.scale(1.125f, 1.125f, f, f);
            super.drawChild(j2, view, j);
            j2.restore();
            j2.drawColor(536870912);
            lb5Var.k();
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
        int i = l8c.A6;
        h8c h8cVar = this.a;
        this.f.setTextColor(l8c.u0(i, h8cVar));
        int i2 = l8c.t6;
        this.h.setTextColor(l8c.u0(i2, h8cVar));
        this.n.setTextColor(l8c.u0(i2, h8cVar));
    }
}
