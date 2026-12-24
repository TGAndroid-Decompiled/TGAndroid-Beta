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
public final class vvb extends TableLayout implements h0c {
    public final k0c a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public vvb(Context context, k0c k0cVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, bm.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = k0cVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public static Path a(vvb vvbVar) {
        return vvbVar.b;
    }

    public final tvb b(CharSequence charSequence) {
        j1b j1bVar = new j1b(getContext());
        int i = p0c.A6;
        k0c k0cVar = this.a;
        r1c.X(j1bVar, i, k0cVar);
        r1c.G(j1bVar, p0c.Rc, k0cVar);
        j1bVar.setTextSize(1, 14.0f);
        j1bVar.setText(sy3.m(charSequence, j1bVar.getPaint().getFontMetricsInt(), false, null, 0));
        xw7.i(j1bVar);
        j1bVar.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tvb tvbVar = new tvb(this, j1bVar, true);
        tableRow.addView(tvbVar, layoutParams);
        addView(tableRow);
        return tvbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        an anVar = new an(getContext());
        r1c.X(anVar, p0c.A6, this.a);
        anVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        fc7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        anVar.setText(fc7.M5(sy3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, anVar.getPaint().getFontMetricsInt(), false));
        xw7.i(anVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new tvb(this, anVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new uvb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new svb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        h61 h61Var = new h61(getContext());
        int i = p0c.A6;
        k0c k0cVar = this.a;
        r1c.X(h61Var, i, k0cVar);
        h61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sy3.m(charSequence, h61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) i61.b(str2, runnable, k0cVar, num));
        }
        h61Var.setText(spannableStringBuilder);
        xw7.i(h61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new uvb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new svb(this, h61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, uvb[] uvbVarArr, h61[] h61VarArr) {
        h61 h61Var = new h61(getContext());
        r1c.X(h61Var, p0c.A6, this.a);
        h61Var.setTextSize(1, 14.0f);
        h61Var.setText(sy3.m(charSequence, h61Var.getPaint().getFontMetricsInt(), false, null, 0));
        xw7.i(h61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        uvb uvbVar = new uvb(this, str);
        if (uvbVarArr != null) {
            uvbVarArr[0] = uvbVar;
        }
        tableRow.addView(uvbVar, layoutParams);
        tableRow.addView(new svb(this, h61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (h61VarArr != null) {
            h61VarArr[0] = h61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, wi6.a0(null, null, 2131742157, wi6.D0().r0().format(new Date(j)), wi6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, l3d l3dVar) {
        Context context = getContext();
        k0c k0cVar = this.a;
        h61 h61Var = new h61(context, k0cVar);
        h61Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        h61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = p0c.Rc;
        r1c.X(h61Var, i, k0cVar);
        r1c.G(h61Var, i, k0cVar);
        h61Var.setTextSize(1, 14.0f);
        h61Var.setSingleLine(true);
        h61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new ql(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        h61Var.setText(spannableStringBuilder);
        if (str2 != null) {
            h61Var.P = new i61(str2, l3dVar, k0cVar);
        }
        return m(h61Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, c7b c7bVar, String str2, k3d k3dVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ud6 ud6Var = new ud6(getContext(), null);
        ud6Var.setTypeface(bm.r1("fonts/rmono.ttf"));
        float f = i;
        ud6Var.setTextSize(1, f);
        int i2 = p0c.d5;
        k0c k0cVar = this.a;
        r1c.X(ud6Var, i2, k0cVar);
        ud6Var.setMaxLines(4);
        int i3 = 0;
        ud6Var.setSingleLine(false);
        ud6Var.setText(charSequence);
        ud6Var.setDisablePaddingsOffsetY(true);
        ud6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(10.66f), bm.M(9.33f));
        frameLayout.addView(ud6Var, o6f.d(-1, -1.0f, 119, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            i61 i61Var = new i61(str2, k3dVar, k0cVar);
            h61 h61Var = new h61(getContext(), k0cVar);
            h61Var.setTextSize(1, f);
            h61Var.setPadding(0, bm.M(9.33f), 0, bm.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(i61Var, 0, spannableString.length(), 33);
            h61Var.setText(spannableString);
            if (c7bVar != null) {
                i3 = 34;
            }
            float f2 = i3 + 12.66f;
            ((FrameLayout.LayoutParams) ud6Var.getLayoutParams()).rightMargin = bm.M(f2) + i61Var.a();
            frameLayout.addView(h61Var, o6f.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new z3b(ud6Var, h61Var, (byte) 1));
        }
        if (c7bVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131232117);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = p0c.p6;
            r1c.s(imageView, i4, k0cVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new sub(charSequence, c7bVar, (byte) 2));
            cdf.a(imageView);
            tx9 d0 = p0c.d0(p0c.p1(0.1f, p0c.u0(i4, k0cVar)), 7, -1);
            n1c K = r1c.K(0.1f, i4);
            imageView.setBackground(d0);
            r1c.j(imageView, d0, null, K, k0cVar);
            frameLayout.addView(imageView, o6f.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, c7b c7bVar) {
        k(str, charSequence, i, c7bVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new uvb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new svb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        k0c k0cVar = this.a;
        h61 h61Var = new h61(context, k0cVar);
        h61Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        h61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = p0c.xi;
        r1c.X(h61Var, i2, k0cVar);
        r1c.G(h61Var, i2, k0cVar);
        h61Var.setTextSize(1, 14.0f);
        h61Var.setSingleLine(true);
        h61Var.setDisablePaddingsOffsetY(true);
        pd0 pd0Var = new pd0(24.0f, i, h61Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = pd0Var.b;
        if (i3 == 0) {
            str4 = wi6.M0(2131744430, null);
            jp2 a = zab.a(44, "anonymous");
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.e0(a);
            z2 = false;
            z3 = false;
        } else if (moc.C(j)) {
            str4 = wi6.M0(2131744406, null);
            jp2 a2 = zab.a(44, "fragment");
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.e0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
                if (Z1 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String r = moc.r(Z1);
                pd0Var.e(Z1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                pd0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new ql(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            h61Var.P = new i61(str2, runnable2, k0cVar);
        }
        h61Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(h61Var, str);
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
        int i5 = p0c.Zh;
        k0c k0cVar = this.a;
        paint.setColor(p0c.u0(i5, k0cVar));
        paint2.setColor(p0c.u0(p0c.Yh, k0cVar));
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt = tableRow.getChildAt(i7);
                    boolean z7 = true;
                    if (childAt instanceof uvb) {
                        uvb uvbVar = (uvb) childAt;
                        if (i6 == 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (uvbVar.b != z6 || uvbVar.c != z7) {
                            uvbVar.b = z6;
                            uvbVar.c = z7;
                            uvbVar.invalidate();
                        }
                    } else if (childAt instanceof svb) {
                        svb svbVar = (svb) childAt;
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
                        if (svbVar.b != z3 || svbVar.c != z4) {
                            svbVar.b = z3;
                            svbVar.c = z4;
                            svbVar.invalidate();
                        }
                        if (i7 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i7 != childCount2 - 1) {
                            z7 = false;
                        }
                        if (svbVar.d != z5 || svbVar.e != z7) {
                            svbVar.d = z5;
                            svbVar.e = z7;
                            svbVar.invalidate();
                        }
                    } else if (childAt instanceof tvb) {
                        tvb tvbVar = (tvb) childAt;
                        if (i6 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (tvbVar.c != z2 || tvbVar.d != z7) {
                            tvbVar.c = z2;
                            tvbVar.d = z7;
                            tvbVar.invalidate();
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
        k0c k0cVar = this.a;
        final sd6 sd6Var = new sd6(context, k0cVar);
        sd6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        int i2 = p0c.xi;
        r1c.W(sd6Var, i2, k0cVar);
        sd6Var.setLinkTextColor(p0c.u0(i2, k0cVar));
        sd6Var.setTextSize(14);
        pd0 pd0Var = new pd0(24.0f, i, sd6Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = pd0Var.b;
        if (i3 == 0) {
            str3 = wi6.M0(2131744430, null);
            jp2 a = zab.a(44, "anonymous");
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.e0(a);
            z = false;
        } else {
            if (moc.C(j)) {
                str3 = wi6.M0(2131744406, null);
                jp2 a2 = zab.a(44, "fragment");
                int M3 = bm.M(16.0f);
                int M4 = bm.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.e0(a2);
            } else if (j >= 0) {
                TLRPC.User Z1 = pk7.u1(i).Z1(Long.valueOf(j));
                String r = moc.r(Z1);
                pd0Var.e(Z1);
                str3 = r;
            } else {
                TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                pd0Var.b(M0);
                str3 = str2;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str3));
        spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
        if (z) {
            sd6Var.setClickable(true);
            spannableStringBuilder.setSpan(new ql(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = p0c.u0(i2, k0cVar);
        final om omVar = new om(bm.M(20.0f), sd6Var);
        omVar.k(Integer.valueOf(u0));
        omVar.J = bm.M(12.0f);
        omVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(sd6Var);
        this.r.add(omVar);
        sd6Var.addOnAttachStateChangeListener(new lq1(omVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(2131232321).mutate();
        r1c.x(this, mutate, i2, k0cVar, PorterDuff.Mode.SRC_IN);
        cqc cqcVar = new cqc() {
            @Override
            public final void a(java.lang.Object r10) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.rvb.a(java.lang.Object):void");
            }
        };
        cqcVar.a(null);
        sd6Var.i(omVar);
        xw7.f(i).h(sd6Var, 2, cqcVar);
        xw7.f(i).h(sd6Var, xw7.u5, cqcVar);
        sd6Var.l(spannableStringBuilder, false);
        return m(sd6Var, str);
    }

    @Override
    public final void updateColors() {
        int i = p0c.Zh;
        k0c k0cVar = this.a;
        this.e.setColor(p0c.u0(i, k0cVar));
        this.d.setColor(p0c.u0(p0c.Yh, k0cVar));
        try {
            if (this.n != null && this.r != null) {
                int u0 = p0c.u0(p0c.xi, k0cVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    sd6 sd6Var = (sd6) this.n.get(i2);
                    if (sd6Var != null) {
                        sd6Var.setLinkTextColor(u0);
                        sd6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    om omVar = (om) this.r.get(i3);
                    if (omVar != null) {
                        omVar.k(Integer.valueOf(u0));
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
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
