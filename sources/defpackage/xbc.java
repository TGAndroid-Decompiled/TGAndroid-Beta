package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
public abstract class xbc extends FrameLayout implements kvb {
    public final int a;
    public final long b;
    public final e c;
    public final nvb d;
    public final gj e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public xbc(gw1 gw1Var, nvb nvbVar, Activity activity) {
        super(activity);
        final int currentAccount = gw1Var.getCurrentAccount();
        final long a = gw1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = gw1Var;
        this.d = nvbVar;
        gj gjVar = new gj(activity, true, true, false, (byte) 4);
        this.e = gjVar;
        gjVar.b(0.3f, 450L, n63.h);
        gjVar.setTextSize(ul.M(14.0f));
        gjVar.setTypeface(ul.o());
        gjVar.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
        gjVar.setGravity(1);
        gjVar.setIgnoreRTL(!fg6.a0);
        gjVar.n = false;
        final gt1 gt1Var = (gt1) this;
        gjVar.setOnClickListener(new mya(gt1Var, (byte) 24));
        addView(gjVar, n0f.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232416).mutate();
        this.f = mutate;
        mutate.setBounds(0, ul.M(-6.0f), ul.M(20.0f), ul.M(14.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new ImageSpan(mutate, 0), 0, 1, 33);
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232245);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                String a0;
                int i;
                int i2 = currentAccount;
                TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-a));
                boolean p = uic.h(i2).p();
                gt1 gt1Var2 = gt1.this;
                if (!p && (M0 == null || !M0.autotranslation)) {
                    gw1 gw1Var2 = gt1Var2.E;
                    i = ((e) gw1Var2).currentAccount;
                    SharedPreferences.Editor edit = qh7.s1(i).Z3.edit();
                    edit.putInt("dialog_show_translate_count" + gw1Var2.a(), 140).commit();
                    gw1Var2.Bd(true);
                    return;
                }
                int i3 = gt1Var2.a;
                tcc tccVar = qh7.s1(i3).l4;
                Context context = gt1Var2.getContext();
                nvb nvbVar2 = gt1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232591, 1, nvbVar2, context);
                o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                qwb.h(svb.G8, nvbVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(gt1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(gt1Var2.getContext());
                scrollView.b = new zm(350L, (View) scrollView, n63.h);
                LinearLayout linearLayout2 = new LinearLayout(gt1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                c8 c8Var = new c8(0, gt1Var2.d, gt1Var2.getContext(), true, false);
                c8Var.k(fg6.M0(2131743550, null), 2131232416, null);
                long j = gt1Var2.b;
                c8Var.setSubtext(jbc.A0(jbc.F0(tccVar.m(j), null, null, false)));
                c8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                c8 c8Var2 = new c8(0, gt1Var2.d, gt1Var2.getContext(), true, false);
                c8Var2.k(fg6.M0(2131753741, null), 2131231246, null);
                c8Var2.setOnClickListener(new mp1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(c8Var2);
                linearLayout.addView((View) scrollView, n0f.o(-1, 420));
                String str = (String) tccVar.e.get(Long.valueOf(j));
                jbc.F0(str, null, null, false);
                boolean[] zArr = gt1Var2.r;
                String F0 = jbc.F0(str, zArr, null, false);
                String m = tccVar.m(j);
                ArrayList o = tcc.o(m);
                ArrayList n = tcc.n();
                linearLayout2.addView(new l8(gt1Var2.getContext(), nvbVar2), n0f.o(-1, 8));
                c8Var.setOnClickListener(new oe(new e85(gt1Var2, new boolean[1], m, linearLayout2, o, str, tccVar, o8Var, n), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                if (uic.h(i3).p() && F0 != null) {
                    c8 c8Var3 = new c8(0, gt1Var2.d, gt1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = fg6.a0(null, null, 2131751315, F0);
                    } else {
                        a0 = fg6.a0(null, null, 2131751314, F0);
                    }
                    c8Var3.setMultiline(false);
                    c8Var3.k(uk5.b(a0, c8Var3.getTextView().getPaint()), 2131232076, null);
                    c8Var3.setOnClickListener(new bi(gt1Var2, str, tccVar, F0, o8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var3);
                }
                c8 c8Var4 = new c8(0, gt1Var2.d, gt1Var2.getContext(), false, false);
                c8Var4.k(fg6.M0(2131749072, null), 2131232095, null);
                c8Var4.setOnClickListener(new j05(gt1Var2, tccVar, o8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new l8(gt1Var2.getContext(), nvbVar2), n0f.o(-1, 8));
                db6 db6Var = new db6(gt1Var2.getContext(), null);
                db6Var.setPadding(ul.M(13.0f), ul.M(8.33f), ul.M(13.0f), ul.M(8.33f));
                db6Var.setDisablePaddingsOffsetY(true);
                int i4 = svb.j5;
                qwb.X(db6Var, i4, nvbVar2);
                qwb.G(db6Var, svb.Xc, nvbVar2);
                db6Var.setEmojiColor(svb.w0(i4, nvbVar2));
                CharSequence concat = TextUtils.concat(ul.U2(fg6.M0(2131751984, null)), " ", ul.P2(fg6.M0(2131751983, null), -1, 2, new x0c(gt1Var2, o8Var, (byte) 10), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new um(5197252827247841976L, db6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                db6Var.setText(uk5.b(ul.I2(ul.I2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), db6Var.getPaint()));
                int i5 = svb.i6;
                kg0 Y = svb.Y(svb.w0(i5, nvbVar2), 0, 12);
                mwb M = qwb.M(i5);
                db6Var.setBackground(Y);
                qwb.j(db6Var, Y, null, M, nvbVar2);
                db6Var.setOnClickListener(new vpb(gt1Var2, o8Var, (byte) 8));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(db6Var);
                o8Var.e = true;
                o8Var.c = (short) 220;
                o8Var.setOutsideTouchable(true);
                o8Var.setClippingEnabled(true);
                o8Var.setAnimationStyle(2131755192);
                o8Var.setFocusable(true);
                o8Var.setInputMethodMode(2);
                o8Var.setSoftInputMode(0);
                ImageView imageView2 = gt1Var2.n;
                o8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - ul.M(8.0f));
            }
        });
        addView(imageView, n0f.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, nvb nvbVar) {
        qy0 h = to9.h(1, nvbVar, context, false);
        h.u0 = false;
        h.t0 = false;
        qy0[] qy0VarArr = new qy0[1];
        LinearLayout j = to9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(ul.M(150.0f));
        float M = ul.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, n0f.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, n0f.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, n0f.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder U2 = ul.U2(fg6.M0(2131751982, null));
        vfc[] vfcVarArr = (vfc[]) U2.getSpans(0, U2.length(), vfc.class);
        for (int i = 0; i < vfcVarArr.length; i++) {
            U2.setSpan(new ForegroundColorSpan(-1), U2.getSpanStart(vfcVarArr[i]), U2.getSpanEnd(vfcVarArr[i]), U2.getSpanFlags(vfcVarArr[i]));
        }
        textView.setText(U2);
        linearLayout.addView(textView, n0f.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        j.addView(frameLayout, n0f.c(-2.0f, -1));
        j.addView(new b6(context, 2131231867, fg6.M0(2131751992, null), ul.P2(fg6.M0(2131751994, null), -1, 0, new j5b(qy0VarArr, context, (byte) 1), null), nvbVar), n0f.t(-1, -2, 49, 32, 16, 32, 16));
        j.addView(new b6(context, 2131232386, fg6.M0(2131751990, null), fg6.M0(2131751991, null), nvbVar), n0f.t(-1, -2, 49, 32, 0, 32, 16));
        j.addView(new b6(context, 2131231834, fg6.M0(2131751987, null), ul.P2(fg6.M0(2131751989, null), -1, 0, new j5b(qy0VarArr, context, (byte) 2), null), nvbVar), n0f.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        qwb.h(svb.d7, nvbVar, view);
        j.addView(view, n0f.n(1.0f / ul.p, -1, 7, 24, 0, 24, 0));
        db6 db6Var = new db6(context, null);
        db6Var.setTextSize(1, 12.0f);
        qwb.X(db6Var, svb.y6, nvbVar);
        qwb.G(db6Var, svb.Xc, nvbVar);
        db6Var.setGravity(17);
        db6Var.setText(ul.P2(fg6.M0(2131751986, null), -1, 0, new j5b(qy0VarArr, context, (byte) 3), null));
        db6Var.setPadding(0, ul.M(18.0f), 0, ul.M(18.0f));
        db6Var.setDisablePaddingsOffsetY(true);
        j.addView(db6Var, n0f.t(-1, -2, 7, 32, 0, 32, 0));
        g61 i2 = pvb.i(24, nvbVar, context, true);
        i2.setText(m2b.f2(fg6.M0(2131743485, null)));
        i2.setOnClickListener(new g5(qy0VarArr, (byte) 7));
        j.addView(i2, n0f.t(-1, 48, 7, 16, 0, 16, 16));
        h.N = j;
        qy0VarArr[0] = h;
        h.F();
        qy0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.Ye));
        hashSet.add(Integer.valueOf(svb.Ue));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        tcc tccVar = qh7.s1(i2).l4;
        qh7 s1 = qh7.s1(i2);
        long j = this.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        boolean B = tccVar.B(j);
        gj gjVar = this.e;
        SpannableString spannableString = this.h;
        if (B) {
            String F0 = jbc.F0((String) tccVar.e.get(Long.valueOf(j)), null, null, false);
            if (!TextUtils.isEmpty(F0)) {
                gjVar.setText(TextUtils.concat(spannableString, " ", fg6.a0(null, null, 2131745006, F0)));
            } else {
                gjVar.setText(TextUtils.concat(spannableString, " ", fg6.M0(2131745007, null)));
            }
        } else {
            String m = tccVar.m(j);
            if (m == null) {
                m = "en";
            }
            boolean[] zArr = this.r;
            String F02 = jbc.F0(m, zArr, null, false);
            if (zArr[0]) {
                a0 = fg6.a0(null, null, 2131743549, F02);
            } else {
                a0 = fg6.a0(null, null, 2131743548, F02);
            }
            gjVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!uic.h(i2).p() && (M0 == null || !M0.autotranslation)) {
            i = 2131232104;
        } else {
            i = 2131232245;
        }
        this.n.setImageResource(i);
    }

    public void setLeftMargin(float f) {
        this.e.setTranslationX(f / 2.0f);
    }

    @Override
    public final void updateColors() {
        int i = svb.Ye;
        nvb nvbVar = this.d;
        int w0 = svb.w0(i, nvbVar);
        int i2 = svb.i6;
        int w02 = svb.w0(i2, nvbVar);
        int i3 = svb.Ue;
        int w03 = svb.w0(i3, nvbVar);
        if (this.y && w0 == this.s && w02 == this.w && w03 == this.x) {
            return;
        }
        this.y = true;
        this.s = w0;
        this.w = w02;
        this.x = w03;
        int w04 = svb.w0(i, nvbVar);
        gj gjVar = this.e;
        gjVar.setTextColor(w04);
        int w05 = svb.w0(i, nvbVar) & 436207615;
        int M = ul.M(3.0f);
        gjVar.setBackground(svb.W(ul.M(15.0f), w05, M, M, M, M));
        kg0 N = svb.N(svb.w0(i2, nvbVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(N);
        int w06 = svb.w0(i3, nvbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(w06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(svb.w0(i, nvbVar), mode));
    }
}
