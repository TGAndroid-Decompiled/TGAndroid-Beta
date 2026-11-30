package defpackage;

import android.animation.LayoutTransition;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.DigitsKeyListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class y66 extends e {
    public xnb E;
    public kg5 F;
    public t66 G;
    public xnb H;
    public FrameLayout I;
    public gpb J;
    public y0a K;
    public t66 L;
    public xnb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public x66 T;
    public hd U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public mpa c;
    public mpa d;
    public TLRPC.TL_chatInviteExported e;
    public v66 f;
    public xnb h;
    public lnb n;
    public w66 r;
    public TextView s;
    public xnb w;
    public TextView x;
    public kg5 y;

    public y66(int i, long j) {
        super(null);
        this.N = -3;
        this.P = new ArrayList();
        this.Q = new int[]{3600, 86400, 604800};
        this.R = new ArrayList();
        this.S = new int[]{1, 10, 100};
        this.a = i;
        this.b = j;
    }

    public final void Y(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(sc6.s(j, false));
        int currentTime = i - getConnectionsManager().getCurrentTime();
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        while (true) {
            iArr = this.Q;
            if (i2 >= iArr.length) {
                break;
            }
            if (!z && currentTime < iArr[i2]) {
                arrayList.add(Integer.valueOf(currentTime));
                i3 = i2;
                z = true;
            }
            i2 = me4.g(iArr[i2], i2, 1, arrayList);
        }
        if (!z) {
            arrayList.add(Integer.valueOf(currentTime));
            i3 = iArr.length;
        }
        int size = arrayList.size();
        int i4 = size + 1;
        String[] strArr = new String[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 == size) {
                strArr[i5] = sc6.M0(2131747925, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = sc6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = sc6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = sc6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = sc6.M0(2131748277, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = sc6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = sc6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    public final void Z(int i) {
        int[] iArr;
        int i2;
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        while (true) {
            iArr = this.S;
            if (i3 >= iArr.length) {
                break;
            }
            if (!z && i <= (i2 = iArr[i3])) {
                if (i != i2) {
                    arrayList.add(Integer.valueOf(i));
                }
                i4 = i3;
                z = true;
            }
            i3 = me4.g(iArr[i3], i3, 1, arrayList);
        }
        if (!z) {
            arrayList.add(Integer.valueOf(i));
            i4 = iArr.length;
        }
        int size = arrayList.size();
        int i5 = size + 1;
        String[] strArr = new String[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 == size) {
                strArr[i6] = sc6.M0(2131747925, null);
            } else {
                strArr[i6] = ((Integer) arrayList.get(i6)).toString();
            }
        }
        this.c.b(i4, null, strArr);
    }

    public final void a0() {
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.S;
            if (i < iArr.length) {
                i = me4.g(iArr[i], i, 1, arrayList);
            } else {
                this.c.b(3, null, "1", "10", "100", sc6.M0(2131747925, null));
                return;
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.Hi));
        hashSet.add(Integer.valueOf(pqb.Fi));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.s8));
        hashSet.add(Integer.valueOf(pqb.B6));
        hashSet.add(Integer.valueOf(pqb.L6));
    }

    public final void b0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        this.e = tL_chatInviteExported;
        if (this.fragmentView != null && tL_chatInviteExported != null) {
            int i2 = tL_chatInviteExported.expire_date;
            if (i2 > 0) {
                Y(i2);
                this.W = ((Integer) this.P.get(this.d.getSelectedIndex())).intValue();
            } else {
                this.W = 0;
            }
            int i3 = tL_chatInviteExported.usage_limit;
            if (i3 > 0) {
                Z(i3);
                this.G.setText(Integer.toString(tL_chatInviteExported.usage_limit));
            }
            v66 v66Var = this.f;
            if (v66Var != null) {
                nrb.h(pqb.d6, null, v66Var);
                this.f.setChecked(tL_chatInviteExported.request_needed);
            }
            boolean z = true;
            c0(!tL_chatInviteExported.request_needed);
            if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
                yv3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
                this.L.setText(spannableStringBuilder);
            }
            lnb lnbVar = this.n;
            if (lnbVar != null) {
                if (tL_chatInviteExported.subscription_pricing == null) {
                    z = false;
                }
                lnbVar.setChecked(z);
            }
            if (tL_chatInviteExported.subscription_pricing != null) {
                v66 v66Var2 = this.f;
                if (v66Var2 != null) {
                    v66Var2.setChecked(false);
                    this.f.setCheckBoxIcon(2131232532);
                }
                xnb xnbVar = this.h;
                if (xnbVar != null) {
                    xnbVar.setText(sc6.M0(2131754186, null));
                }
            }
            w66 w66Var = this.r;
            if (w66Var != null) {
                if (tL_chatInviteExported.subscription_pricing != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                w66Var.setVisibility(i);
                this.r.setText(Long.toString(tL_chatInviteExported.subscription_pricing.amount));
                this.r.d.setClickable(false);
                this.r.d.setFocusable(false);
                this.r.d.setFocusableInTouchMode(false);
                this.r.d.setLongClickable(false);
            }
        }
    }

    public final void c0(boolean z) {
        int i;
        int i2;
        int i3;
        kg5 kg5Var = this.F;
        int i4 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        kg5Var.setVisibility(i);
        mpa mpaVar = this.c;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        mpaVar.setVisibility(i2);
        t66 t66Var = this.G;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        t66Var.setVisibility(i3);
        xnb xnbVar = this.H;
        if (z) {
            i4 = 0;
        }
        xnbVar.setVisibility(i4);
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        boolean z2 = this.a;
        if (!z2) {
            this.simpleActionBar.setTitle(sc6.M0(2131748018, null));
        } else if (z2) {
            this.simpleActionBar.setTitle(sc6.M0(2131751234, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ym5(this, (byte) 3));
        vna vnaVar = this.simpleActionBar;
        if (!z2) {
            i = 2131751710;
        } else {
            i = 2131745666;
        }
        vnaVar.u(sc6.M0(i, null));
        s66 s66Var = new s66(this, context);
        y0a y0aVar = new y0a(context, s66Var, this.resourceProvider, true);
        this.K = y0aVar;
        y0aVar.setDrawBackground(true);
        this.K.setOverScrollMode(0);
        y81 y81Var = new y81((byte) 4, context, this);
        this.fragmentView = y81Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        t43 t43Var = t43.h;
        layoutTransition.setInterpolator(2, t43Var);
        layoutTransition.setInterpolator(0, t43Var);
        layoutTransition.setInterpolator(4, t43Var);
        layoutTransition.setInterpolator(1, t43Var);
        layoutTransition.setInterpolator(3, t43Var);
        s66Var.setLayoutTransition(layoutTransition);
        s66Var.setOrientation(1);
        s66Var.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(91.0f));
        this.K.addView(s66Var);
        kg5 kg5Var = new kg5(context);
        this.y = kg5Var;
        kg5Var.setText(sc6.M0(2131748728, null));
        s66Var.addView(this.y);
        mpa mpaVar = new mpa(context, null);
        this.d = mpaVar;
        s66Var.addView(mpaVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(sc6.M0(2131743784, null));
        this.x.setOnClickListener(new vw5(this, context, (byte) 4));
        this.d.setCallback(new o66(this, (byte) 2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i3 = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i3 >= iArr.length) {
                break;
            }
            i3 = me4.g(iArr[i3], i3, 1, arrayList);
        }
        this.d.b(3, null, sc6.G(1, "Hours", new Object[0]), sc6.G(1, "Days", new Object[0]), sc6.G(1, "Weeks", new Object[0]), sc6.M0(2131747925, null));
        s66Var.addView(this.x, que.o(-1, 50));
        xnb xnbVar = new xnb(12, this.resourceProvider, context);
        this.E = xnbVar;
        xnbVar.setText(sc6.M0(2131743785, null));
        s66Var.addView(this.E);
        kg5 kg5Var2 = new kg5(context);
        this.F = kg5Var2;
        kg5Var2.setText(sc6.M0(2131748726, null));
        s66Var.addView(this.F);
        mpa mpaVar2 = new mpa(context, null);
        this.c = mpaVar2;
        mpaVar2.setCallback(new o66(this, (byte) 3));
        a0();
        s66Var.addView(this.c);
        t66 t66Var = new t66(context, (byte) 0);
        this.G = t66Var;
        t66Var.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(sc6.M0(2131743267, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new u66(this, (byte) 0));
        s66Var.addView(this.G, que.o(-1, 50));
        xnb xnbVar2 = new xnb(12, this.resourceProvider, context);
        this.H = xnbVar2;
        xnbVar2.setText(sc6.M0(2131743268, null));
        s66Var.addView(this.H);
        ce7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (fd2.t0(M0) && !M0.join_request && !M0.join_to_send) {
            z = true;
        } else {
            z = false;
        }
        ?? lnbVar = new lnb(context);
        this.f = lnbVar;
        int i4 = pqb.d6;
        nrb.h(i4, null, lnbVar);
        this.f.setTag(Integer.valueOf(i4));
        this.f.f(sc6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new v6((byte) 4, this, z));
        s66Var.addView(this.f, que.o(-1, 56));
        xnb xnbVar3 = new xnb(12, this.resourceProvider, context);
        this.h = xnbVar3;
        if (z) {
            this.f.setCheckBoxIcon(2131232532);
            this.h.setText(sc6.M0(2131754166, null));
        } else {
            xnbVar3.setText(sc6.M0(2131754187, null));
        }
        s66Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = ce7.s1(this.currentAccount).N0(j);
            if ((this.e == null && fd2.V(ce7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                lnb lnbVar2 = new lnb(context);
                this.n = lnbVar2;
                nrb.h(i4, null, lnbVar2);
                this.n.setDrawCheckRipple(true);
                this.n.f(sc6.M0(2131745878, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(2131232532);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new vw5(this, new Runnable[1], (byte) 5));
                s66Var.addView(this.n, que.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                nrb.X(this.s, pqb.A6, null);
                if (getConnectionsManager().isTestBackend()) {
                    i2 = 2131745872;
                } else {
                    i2 = 2131745873;
                }
                w66 w66Var = new w66(this, context, sc6.M0(i2, null), this.resourceProvider);
                this.r = w66Var;
                w66Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                nrb.h(i4, getResourceProvider(), this.r);
                w66 w66Var2 = this.r;
                w66Var2.getClass();
                o72 o72Var = new o72(w66Var2, (byte) 1);
                iu3 iu3Var = w66Var2.d;
                iu3Var.setImeOptions(6);
                iu3Var.setOnEditorActionListener(new yx1(o72Var, (byte) 2));
                this.r.addView(this.s, que.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                w66 w66Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(2131232778).mutate();
                w66Var3.getClass();
                ImageView imageView = new ImageView(w66Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                w66Var3.addView(imageView, que.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                iu3 iu3Var2 = w66Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) iu3Var2.getLayoutParams();
                layoutParams.leftMargin = gl.M(24.0f);
                iu3Var2.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(gl.M(-1.0f));
                imageView.setTranslationX(gl.M(1.0f));
                s66Var.addView(this.r, que.o(-1, 48));
                this.r.setVisibility(8);
                xnb xnbVar4 = new xnb(12, this.resourceProvider, context);
                this.w = xnbVar4;
                if (this.e != null) {
                    xnbVar4.setText(sc6.M0(2131745876, null));
                } else {
                    xnbVar4.setText(gl.Y3(sc6.M0(2131745877, null), new r66(this, (byte) 0)));
                }
                s66Var.addView(this.w, que.o(-1, -2));
            }
        }
        t66 t66Var2 = new t66(context, (byte) 1);
        this.L = t66Var2;
        t66Var2.addTextChangedListener(new u66(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(sc6.M0(2131748642, null));
        t66 t66Var3 = this.L;
        int i5 = pqb.y6;
        nrb.D(t66Var3, i5, null);
        this.L.setLines(1);
        this.L.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
        this.L.setSingleLine();
        t66 t66Var4 = this.L;
        int i6 = pqb.G6;
        nrb.X(t66Var4, i6, null);
        this.L.setTextSize(1, 16.0f);
        s66Var.addView(this.L, que.o(-1, 50));
        xnb xnbVar5 = new xnb(12, this.resourceProvider, context);
        this.M = xnbVar5;
        xnbVar5.setText(sc6.M0(2131748643, null));
        s66Var.addView(this.M);
        if (z2) {
            gpb gpbVar = new gpb(context);
            this.J = gpbVar;
            nrb.h(i4, null, gpbVar);
            this.J.b(sc6.M0(2131745742, null), false);
            nrb.X(this.J.getTextView(), pqb.p7, null);
            this.J.setOnClickListener(new qb5(this, (byte) 18));
            s66Var.addView(this.J);
        }
        y81Var.addView(this.K, que.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        nrb.h(pqb.a7, getResourceProvider(), frameLayout);
        new sy5(y81Var, false, new bm0((byte) 17));
        y81Var.addView(this.I, que.e(-1, -2, 80));
        nrb.h(i4, null, this.y);
        nrb.h(i4, null, this.d);
        nrb.h(i4, null, this.x);
        nrb.h(i4, null, this.F);
        nrb.h(i4, null, this.c);
        nrb.h(i4, null, this.G);
        nrb.h(i4, null, this.L);
        nrb.X(this.G, i6, null);
        nrb.D(this.G, i5, null);
        nrb.X(this.x, i6, null);
        nrb.D(this.x, i5, null);
        this.G.setCursorVisible(false);
        b0(this.e);
        y81Var.setClipChildren(false);
        this.K.setClipChildren(false);
        s66Var.setClipChildren(false);
        return y81Var;
    }

    @Override
    public final void finishFragment() {
        this.K.getLayoutParams().height = this.K.getHeight();
        super.finishFragment();
    }

    @Override
    public final y0a getScrollViewForSimpleGlass() {
        return this.K;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
