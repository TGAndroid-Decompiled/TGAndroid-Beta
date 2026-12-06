package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class zqb extends TableLayout implements kvb {
    public final nvb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public zqb(Context context, nvb nvbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, ul.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = nvbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public static Path a(zqb zqbVar) {
        return zqbVar.b;
    }

    public final xqb b(CharSequence charSequence) {
        hxa hxaVar = new hxa(getContext());
        int i = svb.G6;
        nvb nvbVar = this.a;
        qwb.X(hxaVar, i, nvbVar);
        qwb.G(hxaVar, svb.Xc, nvbVar);
        hxaVar.setTextSize(1, 14.0f);
        hxaVar.setText(yx3.m(charSequence, hxaVar.getPaint().getFontMetricsInt(), false, null, 0));
        yt7.i(hxaVar);
        hxaVar.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        xqb xqbVar = new xqb(this, hxaVar, true);
        tableRow.addView(xqbVar, layoutParams);
        addView(tableRow);
        return xqbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        tm tmVar = new tm(getContext());
        qwb.X(tmVar, svb.G6, this.a);
        tmVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        k97.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        tmVar.setText(k97.C5(yx3.m(spannableStringBuilder, tmVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, tmVar.getPaint().getFontMetricsInt(), false));
        yt7.i(tmVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new xqb(this, tmVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new yqb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new wqb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        c61 c61Var = new c61(getContext());
        int i = svb.G6;
        nvb nvbVar = this.a;
        qwb.X(c61Var, i, nvbVar);
        c61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yx3.m(charSequence, c61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) d61.b(str2, runnable, nvbVar, num));
        }
        c61Var.setText(spannableStringBuilder);
        yt7.i(c61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new yqb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new wqb(this, c61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, yqb[] yqbVarArr, c61[] c61VarArr) {
        c61 c61Var = new c61(getContext());
        qwb.X(c61Var, svb.G6, this.a);
        c61Var.setTextSize(1, 14.0f);
        c61Var.setText(yx3.m(charSequence, c61Var.getPaint().getFontMetricsInt(), false, null, 0));
        yt7.i(c61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        yqb yqbVar = new yqb(this, str);
        if (yqbVarArr != null) {
            yqbVarArr[0] = yqbVar;
        }
        tableRow.addView(yqbVar, layoutParams);
        tableRow.addView(new wqb(this, c61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (c61VarArr != null) {
            c61VarArr[0] = c61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, fg6.a0(null, null, 2131742283, fg6.D0().r0().format(new Date(j)), fg6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, qxc qxcVar) {
        Context context = getContext();
        nvb nvbVar = this.a;
        c61 c61Var = new c61(context, nvbVar);
        c61Var.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
        c61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = svb.Xc;
        qwb.X(c61Var, i, nvbVar);
        qwb.G(c61Var, i, nvbVar);
        c61Var.setTextSize(1, 14.0f);
        c61Var.setSingleLine(true);
        c61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new jl(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        c61Var.setText(spannableStringBuilder);
        if (str2 != null) {
            c61Var.P = new d61(str2, qxcVar, nvbVar);
        }
        return m(c61Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, yza yzaVar, String str2, oxc oxcVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        final db6 db6Var = new db6(getContext(), null);
        db6Var.setTypeface(ul.p1("fonts/rmono.ttf"));
        float f = i;
        db6Var.setTextSize(1, f);
        int i2 = svb.j5;
        nvb nvbVar = this.a;
        qwb.X(db6Var, i2, nvbVar);
        db6Var.setMaxLines(4);
        int i3 = 0;
        db6Var.setSingleLine(false);
        db6Var.setText(charSequence);
        db6Var.setDisablePaddingsOffsetY(true);
        db6Var.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(10.66f), ul.M(9.33f));
        frameLayout.addView(db6Var, n0f.d(-1, -1.0f, 119, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            d61 d61Var = new d61(str2, oxcVar, nvbVar);
            final c61 c61Var = new c61(getContext(), nvbVar);
            c61Var.setTextSize(1, f);
            c61Var.setPadding(0, ul.M(9.33f), 0, ul.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(d61Var, 0, spannableString.length(), 33);
            c61Var.setText(spannableString);
            if (yzaVar != null) {
                i3 = 34;
            }
            float f2 = i3 + 12.66f;
            ((FrameLayout.LayoutParams) db6Var.getLayoutParams()).rightMargin = ul.M(f2) + d61Var.a();
            frameLayout.addView(c61Var, n0f.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                @Override
                public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                    db6 db6Var2 = db6.this;
                    if (db6Var2.getLayout() != null && db6Var2.getLayout().getLineCount() > 0) {
                        int left = db6Var2.getLeft();
                        float lineRight = db6Var2.getLayout().getLineRight(0);
                        c61 c61Var2 = c61Var;
                        c61Var2.setTranslationX(Math.min(0.0f, ((lineRight + (db6Var2.getPaddingLeft() + left)) + ul.M(6.0f)) - c61Var2.getLeft()));
                    }
                }
            });
        }
        if (yzaVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131232111);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = svb.v6;
            qwb.s(imageView, i4, nvbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new vpb(charSequence, yzaVar, (byte) 2));
            b7f.a(imageView);
            kg0 f0 = svb.f0(svb.r1(0.1f, svb.w0(i4, nvbVar)), 7, -1);
            mwb K = qwb.K(0.1f, i4);
            imageView.setBackground(f0);
            qwb.j(imageView, f0, null, K, nvbVar);
            frameLayout.addView(imageView, n0f.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, yza yzaVar) {
        k(str, charSequence, i, yzaVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new yqb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new wqb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow n(String str, int i, long j, Runnable runnable, String str2, Runnable runnable2) {
        String str3;
        boolean z;
        String str4;
        boolean z2;
        boolean z3;
        Context context = getContext();
        nvb nvbVar = this.a;
        c61 c61Var = new c61(context, nvbVar);
        c61Var.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
        c61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = svb.Di;
        qwb.X(c61Var, i2, nvbVar);
        qwb.G(c61Var, i2, nvbVar);
        c61Var.setTextSize(1, 14.0f);
        c61Var.setSingleLine(true);
        c61Var.setDisablePaddingsOffsetY(true);
        jd0 jd0Var = new jd0(24.0f, i, c61Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = jd0Var.b;
        if (i3 == 0) {
            str4 = fg6.M0(2131744548, null);
            uo2 a = v6b.a(44, "anonymous");
            int M = ul.M(16.0f);
            int M2 = ul.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (ijc.C(j)) {
            str4 = fg6.M0(2131744524, null);
            uo2 a2 = v6b.a(44, "fragment");
            int M3 = ul.M(16.0f);
            int M4 = ul.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
                if (X1 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String r = ijc.r(X1);
                jd0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                jd0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(jd0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new jl(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            c61Var.P = new d61(str2, runnable2, nvbVar);
        }
        c61Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(c61Var, str);
    }

    public final void o(String str, int i, long j, Runnable runnable) {
        n(str, i, j, runnable, null, null);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        super.onLayout(z, i, i2, i3, i4);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.e;
        paint.setStyle(style);
        paint.setStrokeWidth(this.f);
        Paint.Style style2 = Paint.Style.FILL;
        Paint paint2 = this.d;
        paint2.setStyle(style2);
        int i5 = svb.fi;
        nvb nvbVar = this.a;
        paint.setColor(svb.w0(i5, nvbVar));
        paint2.setColor(svb.w0(svb.ei, nvbVar));
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt = tableRow.getChildAt(i7);
                    boolean z7 = true;
                    if (childAt instanceof yqb) {
                        yqb yqbVar = (yqb) childAt;
                        if (i6 == 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (yqbVar.b != z6 || yqbVar.c != z7) {
                            yqbVar.b = z6;
                            yqbVar.c = z7;
                            yqbVar.invalidate();
                        }
                    } else if (childAt instanceof wqb) {
                        wqb wqbVar = (wqb) childAt;
                        if (i6 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i6 == childCount - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (wqbVar.b != z3 || wqbVar.c != z4) {
                            wqbVar.b = z3;
                            wqbVar.c = z4;
                            wqbVar.invalidate();
                        }
                        if (i7 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i7 != childCount2 - 1) {
                            z7 = false;
                        }
                        if (wqbVar.d != z5 || wqbVar.e != z7) {
                            wqbVar.d = z5;
                            wqbVar.e = z7;
                            wqbVar.invalidate();
                        }
                    } else if (childAt instanceof xqb) {
                        xqb xqbVar = (xqb) childAt;
                        if (i6 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (xqbVar.c != z2 || xqbVar.d != z7) {
                            xqbVar.c = z2;
                            xqbVar.d = z7;
                            xqbVar.invalidate();
                        }
                    }
                }
            }
        }
    }

    public final TableRow p(String str, final int i, final long j, Runnable runnable) {
        String str2;
        String str3;
        boolean z;
        Context context = getContext();
        nvb nvbVar = this.a;
        final bb6 bb6Var = new bb6(context, nvbVar);
        bb6Var.setPadding(ul.M(12.66f), ul.M(9.33f), ul.M(12.66f), ul.M(9.33f));
        int i2 = svb.Di;
        qwb.W(bb6Var, i2, nvbVar);
        bb6Var.setLinkTextColor(svb.w0(i2, nvbVar));
        bb6Var.setTextSize(14);
        jd0 jd0Var = new jd0(24.0f, i, bb6Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = jd0Var.b;
        if (i3 == 0) {
            str3 = fg6.M0(2131744548, null);
            uo2 a = v6b.a(44, "anonymous");
            int M = ul.M(16.0f);
            int M2 = ul.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (ijc.C(j)) {
                str3 = fg6.M0(2131744524, null);
                uo2 a2 = v6b.a(44, "fragment");
                int M3 = ul.M(16.0f);
                int M4 = ul.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
                String r = ijc.r(X1);
                jd0Var.e(X1);
                str3 = r;
            } else {
                TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                jd0Var.b(M0);
                str3 = str2;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str3));
        spannableStringBuilder.setSpan(jd0Var, 0, 1, 33);
        if (z) {
            bb6Var.setClickable(true);
            spannableStringBuilder.setSpan(new jl(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int w0 = svb.w0(i2, nvbVar);
        final hm hmVar = new hm(ul.M(20.0f), bb6Var);
        hmVar.k(Integer.valueOf(w0));
        hmVar.J = ul.M(12.0f);
        hmVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(bb6Var);
        this.r.add(hmVar);
        bb6Var.addOnAttachStateChangeListener(new mq1(hmVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(2131232315).mutate();
        qwb.x(this, mutate, i2, nvbVar, PorterDuff.Mode.SRC_IN);
        mkc mkcVar = new mkc() {
            @Override
            public final void a(java.lang.Object r10) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.vqb.a(java.lang.Object):void");
            }
        };
        mkcVar.a(null);
        bb6Var.i(hmVar);
        yt7.f(i).h(bb6Var, 2, mkcVar);
        yt7.f(i).h(bb6Var, yt7.r5, mkcVar);
        bb6Var.l(spannableStringBuilder, false);
        return m(bb6Var, str);
    }

    @Override
    public final void updateColors() {
        int i = svb.fi;
        nvb nvbVar = this.a;
        this.e.setColor(svb.w0(i, nvbVar));
        this.d.setColor(svb.w0(svb.ei, nvbVar));
        try {
            if (this.n != null && this.r != null) {
                int w0 = svb.w0(svb.Di, nvbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    bb6 bb6Var = (bb6) this.n.get(i2);
                    if (bb6Var != null) {
                        bb6Var.setLinkTextColor(w0);
                        bb6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    hm hmVar = (hm) this.r.get(i3);
                    if (hmVar != null) {
                        hmVar.k(Integer.valueOf(w0));
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            childAt.invalidate();
            if (childAt instanceof ViewGroup) {
                int i5 = 0;
                while (true) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    if (i5 < viewGroup.getChildCount()) {
                        viewGroup.getChildAt(i5).invalidate();
                        i5++;
                    }
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
