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
public abstract class w6c extends FrameLayout implements hqb {
    public final int a;
    public final long b;
    public final e c;
    public final kqb d;
    public final ri e;
    public final Drawable f;
    public final SpannableString h;
    public final ImageView n;
    public final boolean[] r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public w6c(cv1 cv1Var, kqb kqbVar, Activity activity) {
        super(activity);
        final int currentAccount = cv1Var.getCurrentAccount();
        final long a = cv1Var.a();
        this.r = new boolean[1];
        this.a = currentAccount;
        this.b = a;
        this.c = cv1Var;
        this.d = kqbVar;
        ri riVar = new ri(activity, true, true, false, (byte) 4);
        this.e = riVar;
        riVar.b(0.3f, 450L, t43.h);
        riVar.setTextSize(gl.M(14.0f));
        riVar.setTypeface(gl.o());
        riVar.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
        riVar.setGravity(1);
        riVar.setIgnoreRTL(!sc6.a0);
        riVar.n = false;
        final cs1 cs1Var = (cs1) this;
        riVar.setOnClickListener(new ava(cs1Var, (byte) 23));
        addView(riVar, que.d(-1, -1.0f, 3, 0.0f, 0.0f, 34.0f, 0.0f));
        Drawable mutate = getContext().getResources().getDrawable(2131232416).mutate();
        this.f = mutate;
        mutate.setBounds(0, gl.M(-6.0f), gl.M(20.0f), gl.M(14.0f));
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
                TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-a));
                boolean p = pdc.h(i2).p();
                cs1 cs1Var2 = cs1.this;
                if (!p && (M0 == null || !M0.autotranslation)) {
                    cv1 cv1Var2 = cs1Var2.E;
                    i = ((e) cv1Var2).currentAccount;
                    SharedPreferences.Editor edit = ce7.s1(i).X3.edit();
                    edit.putInt("dialog_show_translate_count" + cv1Var2.a(), 140).commit();
                    cv1Var2.yd(true);
                    return;
                }
                int i3 = cs1Var2.a;
                r7c r7cVar = ce7.s1(i3).j4;
                Context context = cs1Var2.getContext();
                kqb kqbVar2 = cs1Var2.d;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(2131232586, 1, kqbVar2, context);
                m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                nrb.h(pqb.G8, kqbVar2, actionBarPopupWindow$ActionBarPopupWindowLayout);
                LinearLayout linearLayout = new LinearLayout(cs1Var2.getContext());
                linearLayout.setOrientation(1);
                ?? scrollView = new ScrollView(cs1Var2.getContext());
                scrollView.b = new lm(350L, (View) scrollView, t43.h);
                LinearLayout linearLayout2 = new LinearLayout(cs1Var2.getContext());
                scrollView.addView(linearLayout2);
                linearLayout2.setOrientation(1);
                actionBarPopupWindow$ActionBarPopupWindowLayout.c = true;
                int b = actionBarPopupWindow$ActionBarPopupWindowLayout.b(linearLayout);
                a8 a8Var = new a8(0, cs1Var2.d, cs1Var2.getContext(), true, false);
                a8Var.j(sc6.M0(2131743600, null), 2131232416, null);
                long j = cs1Var2.b;
                a8Var.setSubtext(i6c.F0(i6c.K0(r7cVar.l(j), null, null)));
                a8Var.setItemHeight(56);
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                a8 a8Var2 = new a8(0, cs1Var2.d, cs1Var2.getContext(), true, false);
                a8Var2.j(sc6.M0(2131753741, null), 2131231246, null);
                a8Var2.setOnClickListener(new eo1(actionBarPopupWindow$ActionBarPopupWindowLayout, (byte) 3));
                linearLayout.addView(a8Var2);
                linearLayout.addView((View) scrollView, que.o(-1, 420));
                String str = (String) r7cVar.e.get(Long.valueOf(j));
                i6c.K0(str, null, null);
                boolean[] zArr = cs1Var2.r;
                String K0 = i6c.K0(str, zArr, null);
                String l = r7cVar.l(j);
                ArrayList n = r7c.n(l);
                ArrayList m = r7c.m();
                linearLayout2.addView(new j8(cs1Var2.getContext(), kqbVar2), que.o(-1, 8));
                a8Var.setOnClickListener(new zd(new u45(cs1Var2, new boolean[1], l, linearLayout2, n, str, r7cVar, m8Var, m), actionBarPopupWindow$ActionBarPopupWindowLayout, b, (byte) 18));
                if (pdc.h(i3).p() && K0 != null) {
                    a8 a8Var3 = new a8(0, cs1Var2.d, cs1Var2.getContext(), false, false);
                    if (zArr[0]) {
                        a0 = sc6.a0(null, null, 2131751314, K0);
                    } else {
                        a0 = sc6.a0(null, null, 2131751313, K0);
                    }
                    a8Var3.setMultiline(false);
                    a8Var3.j(jh5.b(a0, a8Var3.getTextView().getPaint()), 2131232076, null);
                    a8Var3.setOnClickListener(new mh(cs1Var2, str, r7cVar, K0, m8Var, (byte) 15));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
                }
                a8 a8Var4 = new a8(0, cs1Var2.d, cs1Var2.getContext(), false, false);
                a8Var4.j(sc6.M0(2131749071, null), 2131232095, null);
                a8Var4.setOnClickListener(new ix4(cs1Var2, r7cVar, m8Var, (byte) 25));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var4);
                actionBarPopupWindow$ActionBarPopupWindowLayout.a(new j8(cs1Var2.getContext(), kqbVar2), que.o(-1, 8));
                s76 s76Var = new s76(cs1Var2.getContext(), null);
                s76Var.setPadding(gl.M(13.0f), gl.M(8.33f), gl.M(13.0f), gl.M(8.33f));
                s76Var.setDisablePaddingsOffsetY(true);
                int i4 = pqb.j5;
                nrb.X(s76Var, i4, kqbVar2);
                nrb.G(s76Var, pqb.Xc, kqbVar2);
                s76Var.setEmojiColor(pqb.v0(i4, kqbVar2));
                CharSequence concat = TextUtils.concat(gl.T2(sc6.M0(2131751983, null)), " ", gl.O2(sc6.M0(2131751982, null), -1, 2, new pbb(cs1Var2, m8Var, (byte) 27), null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("🥚");
                spannableStringBuilder.setSpan(new gm(5197252827247841976L, s76Var.getPaint().getFontMetricsInt()), 0, spannableStringBuilder.length(), 33);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) " ");
                s76Var.setText(jh5.b(gl.H2(gl.H2(concat, spannableStringBuilder2, "🥚 "), spannableStringBuilder, "🥚"), s76Var.getPaint()));
                int i5 = pqb.i6;
                hf0 Y = pqb.Y(pqb.v0(i5, kqbVar2), 0, 12);
                jrb M = nrb.M(i5);
                s76Var.setBackground(Y);
                nrb.j(s76Var, Y, null, M, kqbVar2);
                s76Var.setOnClickListener(new slb(cs1Var2, m8Var, (byte) 6));
                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(s76Var);
                m8Var.e = true;
                m8Var.c = (short) 220;
                m8Var.setOutsideTouchable(true);
                m8Var.setClippingEnabled(true);
                m8Var.setAnimationStyle(2131755192);
                m8Var.setFocusable(true);
                m8Var.setInputMethodMode(2);
                m8Var.setSoftInputMode(0);
                ImageView imageView2 = cs1Var2.n;
                m8Var.showAsDropDown(imageView2, 0, (-imageView2.getMeasuredHeight()) - gl.M(8.0f));
            }
        });
        addView(imageView, que.d(30, 30.0f, 21, 0.0f, 0.0f, 7.0f, 0.0f));
        updateColors();
    }

    public static void a(Context context, kqb kqbVar) {
        nx0 h = ck9.h(1, kqbVar, context, false);
        h.w0 = false;
        h.v0 = false;
        nx0[] nx0VarArr = new nx0[1];
        LinearLayout j = ck9.j(context, 1);
        FrameLayout frameLayout = new FrameLayout(context);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setGradientType(1);
        gradientDrawable.setColors(new int[]{-15982491, -16379606});
        gradientDrawable.setGradientRadius(gl.M(150.0f));
        float M = gl.M(12.0f);
        gradientDrawable.setCornerRadii(new float[]{M, M, M, M, 0.0f, 0.0f, 0.0f, 0.0f});
        frameLayout.setBackground(gradientDrawable);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        frameLayout.addView(linearLayout, que.e(-1, -1, 119));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setImageResource(2131231012);
        linearLayout.addView(imageView, que.t(132, 132, 49, 0, 33, 0, 0));
        ImageView imageView2 = new ImageView(context);
        imageView2.setImageResource(2131231013);
        linearLayout.addView(imageView2, que.t(-2, -2, 49, 32, 12, 32, 0));
        TextView textView = new TextView(context);
        textView.setTextColor(-4666897);
        textView.setTextSize(1, 13.0f);
        textView.setGravity(17);
        SpannableStringBuilder T2 = gl.T2(sc6.M0(2131751981, null));
        qac[] qacVarArr = (qac[]) T2.getSpans(0, T2.length(), qac.class);
        for (int i = 0; i < qacVarArr.length; i++) {
            T2.setSpan(new ForegroundColorSpan(-1), T2.getSpanStart(qacVarArr[i]), T2.getSpanEnd(qacVarArr[i]), T2.getSpanFlags(qacVarArr[i]));
        }
        textView.setText(T2);
        linearLayout.addView(textView, que.d(-1, -2.0f, 49, 32.0f, 14.0f, 32.0f, 20.0f));
        j.addView(frameLayout, que.c(-2.0f, -1));
        j.addView(new b6(context, 2131231867, sc6.M0(2131751991, null), gl.O2(sc6.M0(2131751993, null), -1, 0, new j0b(nx0VarArr, context, (byte) 1), null), kqbVar), que.t(-1, -2, 49, 32, 16, 32, 16));
        j.addView(new b6(context, 2131232386, sc6.M0(2131751989, null), sc6.M0(2131751990, null), kqbVar), que.t(-1, -2, 49, 32, 0, 32, 16));
        j.addView(new b6(context, 2131231834, sc6.M0(2131751986, null), gl.O2(sc6.M0(2131751988, null), -1, 0, new j0b(nx0VarArr, context, (byte) 2), null), kqbVar), que.t(-1, -2, 49, 32, 0, 32, 16));
        View view = new View(context);
        nrb.h(pqb.d7, kqbVar, view);
        j.addView(view, que.n(1.0f / gl.p, -1, 7, 24, 0, 24, 0));
        s76 s76Var = new s76(context, null);
        s76Var.setTextSize(1, 12.0f);
        nrb.X(s76Var, pqb.y6, kqbVar);
        nrb.G(s76Var, pqb.Xc, kqbVar);
        s76Var.setGravity(17);
        s76Var.setText(gl.O2(sc6.M0(2131751985, null), -1, 0, new j0b(nx0VarArr, context, (byte) 3), null));
        s76Var.setPadding(0, gl.M(18.0f), 0, gl.M(18.0f));
        s76Var.setDisablePaddingsOffsetY(true);
        j.addView(s76Var, que.t(-1, -2, 7, 32, 0, 32, 0));
        d51 i2 = mqb.i(24, kqbVar, context, true);
        i2.setText(kxa.l2(sc6.M0(2131743535, null)));
        i2.setOnClickListener(new g5(nx0VarArr, (byte) 7));
        j.addView(i2, que.t(-1, 48, 7, 16, 0, 16, 16));
        h.O = j;
        nx0VarArr[0] = h;
        h.J();
        nx0VarArr[0].show();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(pqb.Ye));
        hashSet.add(Integer.valueOf(pqb.Ue));
    }

    public final void b() {
        String a0;
        int i;
        int i2 = this.a;
        r7c r7cVar = ce7.s1(i2).j4;
        ce7 s1 = ce7.s1(i2);
        long j = this.b;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(-j));
        boolean A = r7cVar.A(j);
        ri riVar = this.e;
        SpannableString spannableString = this.h;
        if (A) {
            String K0 = i6c.K0((String) r7cVar.e.get(Long.valueOf(j)), null, null);
            if (!TextUtils.isEmpty(K0)) {
                riVar.setText(TextUtils.concat(spannableString, " ", sc6.a0(null, null, 2131745053, K0)));
            } else {
                riVar.setText(TextUtils.concat(spannableString, " ", sc6.M0(2131745054, null)));
            }
        } else {
            String l = r7cVar.l(j);
            if (l == null) {
                l = "en";
            }
            boolean[] zArr = this.r;
            String K02 = i6c.K0(l, zArr, null);
            if (zArr[0]) {
                a0 = sc6.a0(null, null, 2131743599, K02);
            } else {
                a0 = sc6.a0(null, null, 2131743598, K02);
            }
            riVar.setText(TextUtils.concat(spannableString, " ", a0));
        }
        if (!pdc.h(i2).p() && (M0 == null || !M0.autotranslation)) {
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
        int i = pqb.Ye;
        kqb kqbVar = this.d;
        int v0 = pqb.v0(i, kqbVar);
        int i2 = pqb.i6;
        int v02 = pqb.v0(i2, kqbVar);
        int i3 = pqb.Ue;
        int v03 = pqb.v0(i3, kqbVar);
        if (this.y && v0 == this.s && v02 == this.w && v03 == this.x) {
            return;
        }
        this.y = true;
        this.s = v0;
        this.w = v02;
        this.x = v03;
        int v04 = pqb.v0(i, kqbVar);
        ri riVar = this.e;
        riVar.setTextColor(v04);
        int v05 = pqb.v0(i, kqbVar) & 436207615;
        int M = gl.M(3.0f);
        riVar.setBackground(pqb.W(gl.M(15.0f), v05, M, M, M, M));
        hf0 N = pqb.N(pqb.v0(i2, kqbVar), 0, 0);
        ImageView imageView = this.n;
        imageView.setBackground(N);
        int v06 = pqb.v0(i3, kqbVar);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        imageView.setColorFilter(new PorterDuffColorFilter(v06, mode));
        this.f.setColorFilter(new PorterDuffColorFilter(pqb.v0(i, kqbVar), mode));
    }
}
