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
public final class wmd extends TableLayout implements hrd {
    public final krd a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public float n;
    public ArrayList r;
    public ArrayList s;

    public wmd(Context context, krd krdVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, an.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = krdVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public static Path a(wmd wmdVar) {
        return wmdVar.b;
    }

    public final umd b(CharSequence charSequence) {
        x8b x8bVar = new x8b(getContext());
        int i = ord.A6;
        krd krdVar = this.a;
        qsd.X(x8bVar, i, krdVar);
        qsd.G(x8bVar, ord.Rc, krdVar);
        x8bVar.setTextSize(1, 14.0f);
        x8bVar.setText(p24.m(charSequence, x8bVar.getPaint().getFontMetricsInt(), false, null, 0));
        e38.i(x8bVar);
        x8bVar.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        umd umdVar = new umd(this, x8bVar, true);
        tableRow.addView(umdVar, layoutParams);
        addView(tableRow);
        return umdVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        zn znVar = new zn(getContext());
        qsd.X(znVar, ord.A6, this.a);
        znVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        vh7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        znVar.setText(vh7.O5(p24.m(spannableStringBuilder, znVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, znVar.getPaint().getFontMetricsInt(), false));
        e38.i(znVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new umd(this, znVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new vmd(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new tmd(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        v71 v71Var = new v71(getContext());
        int i = ord.A6;
        krd krdVar = this.a;
        qsd.X(v71Var, i, krdVar);
        v71Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(p24.m(charSequence, v71Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) w71.b(str2, runnable, krdVar, num));
        }
        v71Var.setText(spannableStringBuilder);
        e38.i(v71Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new vmd(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new tmd(this, v71Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, vmd[] vmdVarArr, v71[] v71VarArr) {
        v71 v71Var = new v71(getContext());
        qsd.X(v71Var, ord.A6, this.a);
        v71Var.setTextSize(1, 14.0f);
        v71Var.setText(p24.m(charSequence, v71Var.getPaint().getFontMetricsInt(), false, null, 0));
        e38.i(v71Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        vmd vmdVar = new vmd(this, str);
        if (vmdVarArr != null) {
            vmdVarArr[0] = vmdVar;
        }
        tableRow.addView(vmdVar, layoutParams);
        tableRow.addView(new tmd(this, v71Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (v71VarArr != null) {
            v71VarArr[0] = v71Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, qo6.a0(null, null, 2131742129, qo6.D0().r0().format(new Date(j)), qo6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, jwe jweVar) {
        Context context = getContext();
        krd krdVar = this.a;
        v71 v71Var = new v71(context, krdVar);
        v71Var.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
        v71Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = ord.Rc;
        qsd.X(v71Var, i, krdVar);
        qsd.G(v71Var, i, krdVar);
        v71Var.setTextSize(1, 14.0f);
        v71Var.setSingleLine(true);
        v71Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new pm(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        v71Var.setText(spannableStringBuilder);
        if (str2 != null) {
            v71Var.S = new w71(str2, jweVar, krdVar);
        }
        return m(v71Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, jbb jbbVar, String str2, iwe iweVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        pj6 pj6Var = new pj6(getContext(), null);
        pj6Var.setTypeface(an.r1("fonts/rmono.ttf"));
        float f = i;
        pj6Var.setTextSize(1, f);
        int i2 = ord.d5;
        krd krdVar = this.a;
        qsd.X(pj6Var, i2, krdVar);
        pj6Var.setMaxLines(4);
        int i3 = 0;
        pj6Var.setSingleLine(false);
        pj6Var.setText(charSequence);
        pj6Var.setDisablePaddingsOffsetY(true);
        pj6Var.setPadding(an.M(12.66f), an.M(9.33f), an.M(10.66f), an.M(9.33f));
        frameLayout.addView(pj6Var, tzg.d(-1, -1.0f, 119, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            w71 w71Var = new w71(str2, iweVar, krdVar);
            v71 v71Var = new v71(getContext(), krdVar);
            v71Var.setTextSize(1, f);
            v71Var.setPadding(0, an.M(9.33f), 0, an.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(w71Var, 0, spannableString.length(), 33);
            v71Var.setText(spannableString);
            if (jbbVar != null) {
                i3 = 34;
            }
            float f2 = i3 + 12.66f;
            ((FrameLayout.LayoutParams) pj6Var.getLayoutParams()).rightMargin = an.M(f2) + w71Var.a();
            frameLayout.addView(v71Var, tzg.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new obb(pj6Var, v71Var, (byte) 1));
        }
        if (jbbVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131232118);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = ord.p6;
            qsd.s(imageView, i4, krdVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new tld(charSequence, jbbVar, (byte) 2));
            m6h.a(imageView);
            e4a d0 = ord.d0(ord.q1(0.1f, ord.u0(i4, krdVar)), 7, -1);
            msd K = qsd.K(0.1f, i4);
            imageView.setBackground(d0);
            qsd.j(imageView, d0, null, K, krdVar);
            frameLayout.addView(imageView, tzg.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, jbb jbbVar) {
        k(str, charSequence, i, jbbVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new vmd(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new tmd(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        krd krdVar = this.a;
        v71 v71Var = new v71(context, krdVar);
        v71Var.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
        v71Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = ord.xi;
        qsd.X(v71Var, i2, krdVar);
        qsd.G(v71Var, i2, krdVar);
        v71Var.setTextSize(1, 14.0f);
        v71Var.setSingleLine(true);
        v71Var.setDisablePaddingsOffsetY(true);
        ye0 ye0Var = new ye0(24.0f, i, v71Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = ye0Var.b;
        if (i3 == 0) {
            str4 = qo6.M0(2131744402, null);
            kr2 a = qib.a(44, "anonymous");
            int M = an.M(16.0f);
            int M2 = an.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.f0(a);
            z2 = false;
            z3 = false;
        } else if (zfe.C(j)) {
            str4 = qo6.M0(2131744378, null);
            kr2 a2 = qib.a(44, "fragment");
            int M3 = an.M(16.0f);
            int M4 = an.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.f0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
                if (b2 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String r = zfe.r(b2);
                ye0Var.e(b2);
                str4 = r;
            } else {
                TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
                if (O0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = O0.title;
                    z = false;
                }
                ye0Var.b(O0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(ye0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new pm(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            v71Var.S = new w71(str2, runnable2, krdVar);
        }
        v71Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(v71Var, str);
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
        int i5 = ord.Zh;
        krd krdVar = this.a;
        paint.setColor(ord.u0(i5, krdVar));
        paint2.setColor(ord.u0(ord.Yh, krdVar));
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt = tableRow.getChildAt(i7);
                    boolean z7 = true;
                    if (childAt instanceof vmd) {
                        vmd vmdVar = (vmd) childAt;
                        if (i6 == 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (vmdVar.b != z6 || vmdVar.c != z7) {
                            vmdVar.b = z6;
                            vmdVar.c = z7;
                            vmdVar.invalidate();
                        }
                    } else if (childAt instanceof tmd) {
                        tmd tmdVar = (tmd) childAt;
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
                        if (tmdVar.b != z3 || tmdVar.c != z4) {
                            tmdVar.b = z3;
                            tmdVar.c = z4;
                            tmdVar.invalidate();
                        }
                        if (i7 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i7 != childCount2 - 1) {
                            z7 = false;
                        }
                        if (tmdVar.d != z5 || tmdVar.e != z7) {
                            tmdVar.d = z5;
                            tmdVar.e = z7;
                            tmdVar.invalidate();
                        }
                    } else if (childAt instanceof umd) {
                        umd umdVar = (umd) childAt;
                        if (i6 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (umdVar.c != z2 || umdVar.d != z7) {
                            umdVar.c = z2;
                            umdVar.d = z7;
                            umdVar.invalidate();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view;
        if (this.n > 0.0f) {
            int size = (int) (View.MeasureSpec.getSize(i) * this.n);
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if (getChildAt(i3) instanceof TableRow) {
                    view = ((TableRow) getChildAt(i3)).getChildAt(0);
                } else {
                    view = null;
                }
                if (view instanceof vmd) {
                    vmd vmdVar = (vmd) view;
                    int i4 = vmd.d;
                    float f = 0.0f;
                    for (String str : vmdVar.getText().toString().split("\\s+")) {
                        f = Math.max(f, vmdVar.getPaint().measureText(str));
                    }
                    int max = Math.max(size, vmdVar.getPaddingRight() + vmdVar.getPaddingLeft() + ((int) Math.ceil(f)));
                    if (vmdVar.getMaxWidth() != max) {
                        vmdVar.setMaxWidth(max);
                    }
                }
            }
        }
        super.onMeasure(i, i2);
    }

    public final TableRow p(String str, final int i, final long j, Runnable runnable) {
        String str2;
        String str3;
        boolean z;
        Context context = getContext();
        krd krdVar = this.a;
        final nj6 nj6Var = new nj6(context, krdVar);
        nj6Var.setPadding(an.M(12.66f), an.M(9.33f), an.M(12.66f), an.M(9.33f));
        int i2 = ord.xi;
        qsd.W(nj6Var, i2, krdVar);
        nj6Var.setLinkTextColor(ord.u0(i2, krdVar));
        nj6Var.setTextSize(14);
        ye0 ye0Var = new ye0(24.0f, i, nj6Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = ye0Var.b;
        if (i3 == 0) {
            str3 = qo6.M0(2131744402, null);
            kr2 a = qib.a(44, "anonymous");
            int M = an.M(16.0f);
            int M2 = an.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.f0(a);
            z = false;
        } else {
            if (zfe.C(j)) {
                str3 = qo6.M0(2131744378, null);
                kr2 a2 = qib.a(44, "fragment");
                int M3 = an.M(16.0f);
                int M4 = an.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.f0(a2);
            } else if (j >= 0) {
                TLRPC.User b2 = kq7.w1(i).b2(Long.valueOf(j));
                String r = zfe.r(b2);
                ye0Var.e(b2);
                str3 = r;
            } else {
                TLRPC.Chat O0 = kq7.w1(i).O0(Long.valueOf(-j));
                if (O0 == null) {
                    str2 = "";
                } else {
                    str2 = O0.title;
                }
                ye0Var.b(O0);
                str3 = str2;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str3));
        spannableStringBuilder.setSpan(ye0Var, 0, 1, 33);
        if (z) {
            nj6Var.setClickable(true);
            spannableStringBuilder.setSpan(new pm(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = ord.u0(i2, krdVar);
        final nn nnVar = new nn(an.M(20.0f), nj6Var);
        nnVar.k(Integer.valueOf(u0));
        nnVar.M = an.M(12.0f);
        nnVar.N = 0;
        if (this.r == null) {
            this.r = new ArrayList();
            this.s = new ArrayList();
        }
        this.r.add(nj6Var);
        this.s.add(nnVar);
        nj6Var.addOnAttachStateChangeListener(new ds1(nnVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(2131232322).mutate();
        qsd.x(this, mutate, i2, krdVar, PorterDuff.Mode.SRC_IN);
        qhe qheVar = new qhe() {
            @Override
            public final void a(java.lang.Object r10) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.smd.a(java.lang.Object):void");
            }
        };
        qheVar.a(null);
        nj6Var.i(nnVar);
        e38.f(i).h(nj6Var, 2, qheVar);
        e38.f(i).h(nj6Var, e38.v5, qheVar);
        nj6Var.l(spannableStringBuilder, false);
        return m(nj6Var, str);
    }

    @Override
    public final void updateColors() {
        int i = ord.Zh;
        krd krdVar = this.a;
        this.e.setColor(ord.u0(i, krdVar));
        this.d.setColor(ord.u0(ord.Yh, krdVar));
        try {
            if (this.r != null && this.s != null) {
                int u0 = ord.u0(ord.xi, krdVar);
                for (int i2 = 0; i2 < this.r.size(); i2++) {
                    nj6 nj6Var = (nj6) this.r.get(i2);
                    if (nj6Var != null) {
                        nj6Var.setLinkTextColor(u0);
                        nj6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.s.size(); i3++) {
                    nn nnVar = (nn) this.s.get(i3);
                    if (nnVar != null) {
                        nnVar.k(Integer.valueOf(u0));
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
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
