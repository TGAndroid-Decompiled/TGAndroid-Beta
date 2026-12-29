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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public abstract class w2f extends FrameLayout implements rle {
    public final int a;
    public final long b;
    public final e c;
    public final ule d;
    public final ck e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public w2f(yv1 yv1Var, ule uleVar, Activity activity) {
        super(activity);
        final int currentAccount = yv1Var.getCurrentAccount();
        final long a = yv1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = yv1Var;
        this.d = uleVar;
        ck ckVar = new ck(activity, true, true, false, (byte) 4);
        this.e = ckVar;
        ckVar.b(0.3f, 450L, i63.h);
        ckVar.setTextSize(nm.M(14.0f));
        ckVar.setTypeface(nm.o());
        ckVar.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
        ckVar.setGravity(1);
        ckVar.setIgnoreRTL(!fj6.a0);
        ckVar.n = false;
        final et1 et1Var = (et1) this;
        ckVar.setOnClickListener(new tve(et1Var, (byte) 2));
        addView(ckVar, euh.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232423).mutate();
        this.f = mutate;
        mutate.setBounds(0, nm.M(-6.0f), nm.M(20.0f), nm.M(14.0f));
        SpannableString spannableString = new SpannableString("x");
        this.h = spannableString;
        spannableString.setSpan(new ImageSpan(mutate, 0), 0, 1, 33);
        ImageView imageView = new ImageView(activity);
        this.n = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131232252);
        imageView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                int i;
                String a0;
                boolean s = mk7.w1(currentAccount).o4.s(a);
                final et1 et1Var2 = et1.this;
                if (s) {
                    int i2 = et1Var2.a;
                    x3f x3fVar = mk7.w1(i2).o4;
                    Context context = et1Var2.getContext();
                    ule uleVar2 = et1Var2.d;
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232598, 1, uleVar2, context);
                    final m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                    ane.h(yle.A8, uleVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                    LinearLayout linearLayout = new LinearLayout(et1Var2.getContext());
                    linearLayout.setOrientation(1);
                    ?? scrollView = new ScrollView(et1Var2.getContext());
                    scrollView.b = new sn(350L, (View) scrollView, i63.h);
                    LinearLayout linearLayout2 = new LinearLayout(et1Var2.getContext());
                    scrollView.addView(linearLayout2);
                    linearLayout2.setOrientation(1);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                    int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                    a8 a8Var = new a8(0, et1Var2.d, et1Var2.getContext(), true, false);
                    a8Var.k(fj6.M0(2131743368, null), 2131232423, null);
                    long j = et1Var2.b;
                    a8Var.setSubtext(h2f.B0(h2f.H0(x3fVar.o(j), null, null)));
                    a8Var.setItemHeight(56);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                    a8 a8Var2 = new a8(0, et1Var2.d, et1Var2.getContext(), true, false);
                    a8Var2.k(fj6.M0(2131753710, null), 2131231249, null);
                    a8Var2.setOnClickListener(new sp1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                    linearLayout.addView(a8Var2);
                    linearLayout.addView((View) scrollView, euh.o(-1, 420));
                    String str = (String) x3fVar.e.get(Long.valueOf(j));
                    h2f.H0(str, null, null);
                    boolean[] zArr = et1Var2.r;
                    String H0 = h2f.H0(str, zArr, null);
                    String o = x3fVar.o(j);
                    ArrayList q = x3f.q(o);
                    ArrayList p = x3f.p();
                    linearLayout2.addView(new j8(et1Var2.getContext(), uleVar2), euh.o(-1, 8));
                    a8Var.setOnClickListener(new yf(new sb5(et1Var2, new boolean[1], o, linearLayout2, q, str, x3fVar, m8Var, p), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 19));
                    if ((t9f.h(i2).p() || LocalTranslate.g()) && H0 != null) {
                        a8 a8Var3 = new a8(0, et1Var2.d, et1Var2.getContext(), false, false);
                        if (zArr[0]) {
                            a0 = fj6.a0(null, null, 2131751280, H0);
                        } else {
                            a0 = fj6.a0(null, null, 2131751279, H0);
                        }
                        a8Var3.setMultiline(false);
                        a8Var3.k(an5.b(a0, a8Var3.getTextView().getPaint()), 2131232083, null);
                        a8Var3.setOnClickListener(new yi(et1Var2, str, x3fVar, H0, m8Var, (byte) 15));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
                    }
                    a8 a8Var4 = new a8(0, et1Var2.d, et1Var2.getContext(), false, false);
                    a8Var4.k(fj6.M0(2131745018, null), 2131232376, null);
                    a8Var4.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r3;
                            m8 m8Var2 = m8Var;
                            et1 et1Var3 = et1Var2;
                            switch (b2) {
                                case 0:
                                    m8Var2.d(true);
                                    e eVar = et1Var3.c;
                                    if (eVar != null) {
                                        eVar.presentFragment(new ske());
                                        return;
                                    }
                                    return;
                                default:
                                    m8Var2.d(true);
                                    w2f.a(et1Var3.getContext(), et1Var3.d);
                                    return;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var4);
                    a8 a8Var5 = new a8(0, et1Var2.d, et1Var2.getContext(), false, false);
                    a8Var5.k(fj6.M0(2131748967, null), 2131232102, null);
                    a8Var5.setOnClickListener(new l35(et1Var2, x3fVar, m8Var, (byte) 24));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var5);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(et1Var2.getContext(), uleVar2), euh.o(-1, 8));
                    od6 od6Var = new od6(et1Var2.getContext(), null);
                    od6Var.setPadding(nm.M(13.0f), nm.M(8.33f), nm.M(13.0f), nm.M(8.33f));
                    od6Var.setDisablePaddingsOffsetY(true);
                    int i3 = yle.d5;
                    ane.X(od6Var, i3, uleVar2);
                    ane.G(od6Var, yle.Rc, uleVar2);
                    od6Var.setEmojiColor(yle.u0(i3, uleVar2));
                    CharSequence concat = TextUtils.concat(nm.X2(fj6.M0(2131751949, null)), " ", nm.S2(fj6.M0(2131751948, null), -1, 2, new lne(et1Var2, m8Var, (byte) 18), null));
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                    spannableStringBuilder.setSpan(new nn(5197252827247841976L, od6Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                    spannableStringBuilder2.append((CharSequence) " ");
                    od6Var.setText(an5.b(nm.L2(nm.L2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), od6Var.getPaint()));
                    int i4 = yle.c6;
                    qw9 W = yle.W(yle.u0(i4, uleVar2), 0, 12);
                    wme M = ane.M(i4);
                    od6Var.setBackground(W);
                    ane.j(od6Var, W, null, M, uleVar2);
                    od6Var.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public final void onClick(View view2) {
                            byte b2 = r3;
                            m8 m8Var2 = m8Var;
                            et1 et1Var3 = et1Var2;
                            switch (b2) {
                                case 0:
                                    m8Var2.d(true);
                                    e eVar = et1Var3.c;
                                    if (eVar != null) {
                                        eVar.presentFragment(new ske());
                                        return;
                                    }
                                    return;
                                default:
                                    m8Var2.d(true);
                                    w2f.a(et1Var3.getContext(), et1Var3.d);
                                    return;
                            }
                        }
                    });
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(od6Var);
                    m8Var.e = true;
                    m8Var.c = (short) 220;
                    m8Var.setOutsideTouchable(true);
                    m8Var.setClippingEnabled(true);
                    m8Var.setAnimationStyle(2131755192);
                    m8Var.setFocusable(true);
                    m8Var.setInputMethodMode(2);
                    m8Var.setSoftInputMode(0);
                    ImageView imageView2 = et1Var2.n;
                    m8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - nm.M(8.0f));
                    return;
                }
                yv1 yv1Var2 = et1Var2.H;
                i = ((e) yv1Var2).currentAccount;
                SharedPreferences.Editor edit = mk7.w1(i).c4.edit();
                edit.putInt("dialog_show_translate_count" + yv1Var2.a(), 140).commit();
                yv1Var2.Ud(true);
            }
        });
        addView(imageView, euh.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, ule uleVar) {
        dz0 h = y69.h(1, uleVar, context, false);
        h.x0 = false;
        h.w0 = false;
        dz0[] dz0VarArr = new dz0[1];
        LinearLayout j = y69.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(nm.M(150.0f));
        float M = nm.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, euh.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231013);
        linearLayout.addView(imageView, euh.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231014);
        linearLayout.addView(imageView2, euh.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder X2 = nm.X2(fj6.M0(2131751947, null));
        s6f[] s6fVarArr = (s6f[]) X2.getSpans(0, X2.length(), s6f.class);
        for (int i = 0; i < s6fVarArr.length; i++) {
            X2.setSpan(new ForegroundColorSpan(-1), X2.getSpanStart(s6fVarArr[i]), X2.getSpanEnd(s6fVarArr[i]), X2.getSpanFlags(s6fVarArr[i]));
        }
        textView.setText(X2);
        linearLayout.addView(textView, euh.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        j.addView(frameLayout, euh.c(-2.0f, -1));
        j.addView(new a6(context, 2131231873, fj6.M0(2131751957, null), nm.S2(fj6.M0(2131751959, null), -1, 0, new t7b(dz0VarArr, context, (byte) 1), null), uleVar), euh.t(-1, -2, 49, 32, 16, 32, 16));
        j.addView(new a6(context, 2131232393, fj6.M0(2131751955, null), fj6.M0(2131751956, null), uleVar), euh.t(-1, -2, 49, 32, 0, 32, 16));
        j.addView(new a6(context, 2131231840, fj6.M0(2131751952, null), nm.S2(fj6.M0(2131751954, null), -1, 0, new t7b(dz0VarArr, context, (byte) 2), null), uleVar), euh.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        ane.h(yle.X6, uleVar, view);
        j.addView(view, euh.n(1.0f / nm.p, -1, 7, 24, 0, 24, 0));
        od6 od6Var = new od6(context, null);
        od6Var.setTextSize(1, 12.0f);
        ane.X(od6Var, yle.s6, uleVar);
        ane.G(od6Var, yle.Rc, uleVar);
        od6Var.setGravity(17);
        od6Var.setText(nm.S2(fj6.M0(2131751951, null), -1, 0, new t7b(dz0VarArr, context, (byte) 3), null));
        od6Var.setPadding(0, nm.M(18.0f), 0, nm.M(18.0f));
        od6Var.setDisablePaddingsOffsetY(true);
        j.addView(od6Var, euh.t(-1, -2, 7, 32, 0, 32, 0));
        w61 h2 = mob.h(24, uleVar, context, true);
        h2.setText(v4b.k2(fj6.M0(2131743303, null)));
        h2.setOnClickListener(new g5(dz0VarArr, (byte) 7));
        j.addView(h2, euh.t(-1, 48, 7, 16, 0, 16, 16));
        h.Q = j;
        dz0VarArr[0] = h;
        h.D();
        dz0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.Se));
        hashSet.add(Integer.valueOf(yle.Oe));
    }

    public final void b() {
        String a0;
        int i;
        x3f x3fVar = mk7.w1(this.a).o4;
        long j = this.b;
        boolean F = x3fVar.F(j);
        ck ckVar = this.e;
        SpannableString spannableString = this.h;
        if (F) {
            String H0 = h2f.H0((String) x3fVar.e.get(Long.valueOf(j)), null, null);
            if (!TextUtils.isEmpty(H0)) {
                ckVar.setText(TextUtils.concat(spannableString, " ", fj6.a0(null, null, 2131744856, H0)));
            } else {
                ckVar.setText(TextUtils.concat(spannableString, " ", fj6.M0(2131744857, null)));
            }
        } else {
            String o = x3fVar.o(j);
            if (o == null) {
                o = "en";
            }
            boolean[] zArr = this.r;
            String H02 = h2f.H0(o, zArr, null);
            if (zArr[0]) {
                a0 = fj6.a0(null, null, 2131743367, H02);
            } else {
                a0 = fj6.a0(null, null, 2131743366, H02);
            }
            ckVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (x3fVar.s(j)) {
            i = 2131232252;
        } else {
            i = 2131232111;
        }
        this.n.setImageResource(i);
    }

    public void setLeftMargin(float f) {
        this.e.setTranslationX(f / 2.0f);
    }

    @Override
    public final void updateColors() {
        int i = yle.Se;
        ule uleVar = this.d;
        int u0 = yle.u0(i, uleVar);
        int i2 = yle.c6;
        int u02 = yle.u0(i2, uleVar);
        int i3 = yle.Oe;
        int u03 = yle.u0(i3, uleVar);
        if (this.y && u0 == this.s && u02 == this.w && u03 == this.x) {
            return;
        }
        this.y = true;
        this.s = u0;
        this.w = u02;
        this.x = u03;
        int u04 = yle.u0(i, uleVar);
        ck ckVar = this.e;
        ckVar.setTextColor(u04);
        int u05 = yle.u0(i, uleVar) & 436207615;
        int M = nm.M(3.0f);
        ckVar.setBackground(yle.U(nm.M(15.0f), u05, M, M, M, M));
        qw9 L = yle.L(yle.u0(i2, uleVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(L);
        int u06 = yle.u0(i3, uleVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(u06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(yle.u0(i, uleVar), mode));
    }
}
