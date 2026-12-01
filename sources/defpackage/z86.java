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
public final class z86 extends e {
    public lqb E;
    public mi5 F;
    public u86 G;
    public lqb H;
    public FrameLayout I;
    public trb J;
    public h3a K;
    public u86 L;
    public lqb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public y86 T;
    public hd U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public yra c;
    public yra d;
    public TLRPC.TL_chatInviteExported e;
    public w86 f;
    public lqb h;
    public zpb n;
    public x86 r;
    public TextView s;
    public lqb w;
    public TextView x;
    public mi5 y;

    public z86(int i, long j) {
        super(null);
        this.N = -3;
        this.P = new ArrayList();
        this.Q = new int[]{3600, 86400, 604800};
        this.R = new ArrayList();
        this.S = new int[]{1, 10, 100};
        this.a = i;
        this.b = j;
    }

    public final void Z(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(ve6.s(j, false));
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
            i2 = of4.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = ve6.M0(2131747925, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = ve6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = ve6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = ve6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = ve6.M0(2131748277, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = ve6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = ve6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    public final void a0(int i) {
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
            i3 = of4.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = ve6.M0(2131747925, null);
            } else {
                strArr[i6] = ((Integer) arrayList.get(i6)).toString();
            }
        }
        this.c.b(i4, null, strArr);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.Hi));
        hashSet.add(Integer.valueOf(ctb.Fi));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.B6));
        hashSet.add(Integer.valueOf(ctb.L6));
    }

    public final void b0() {
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.S;
            if (i < iArr.length) {
                i = of4.g(iArr[i], i, 1, arrayList);
            } else {
                this.c.b(3, null, "1", "10", "100", ve6.M0(2131747925, null));
                return;
            }
        }
    }

    public final void c0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        this.e = tL_chatInviteExported;
        if (this.fragmentView != null && tL_chatInviteExported != null) {
            int i2 = tL_chatInviteExported.expire_date;
            if (i2 > 0) {
                Z(i2);
                this.W = ((Integer) this.P.get(this.d.getSelectedIndex())).intValue();
            } else {
                this.W = 0;
            }
            int i3 = tL_chatInviteExported.usage_limit;
            if (i3 > 0) {
                a0(i3);
                this.G.setText(Integer.toString(tL_chatInviteExported.usage_limit));
            }
            w86 w86Var = this.f;
            if (w86Var != null) {
                aub.h(ctb.d6, null, w86Var);
                this.f.setChecked(tL_chatInviteExported.request_needed);
            }
            boolean z = true;
            d0(!tL_chatInviteExported.request_needed);
            if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
                zw3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
                this.L.setText(spannableStringBuilder);
            }
            zpb zpbVar = this.n;
            if (zpbVar != null) {
                if (tL_chatInviteExported.subscription_pricing == null) {
                    z = false;
                }
                zpbVar.setChecked(z);
            }
            if (tL_chatInviteExported.subscription_pricing != null) {
                w86 w86Var2 = this.f;
                if (w86Var2 != null) {
                    w86Var2.setChecked(false);
                    this.f.setCheckBoxIcon(2131232532);
                }
                lqb lqbVar = this.h;
                if (lqbVar != null) {
                    lqbVar.setText(ve6.M0(2131754186, null));
                }
            }
            x86 x86Var = this.r;
            if (x86Var != null) {
                if (tL_chatInviteExported.subscription_pricing != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                x86Var.setVisibility(i);
                this.r.setText(Long.toString(tL_chatInviteExported.subscription_pricing.amount));
                this.r.d.setClickable(false);
                this.r.d.setFocusable(false);
                this.r.d.setFocusableInTouchMode(false);
                this.r.d.setLongClickable(false);
            }
        }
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
            this.simpleActionBar.setTitle(ve6.M0(2131748018, null));
        } else if (z2) {
            this.simpleActionBar.setTitle(ve6.M0(2131751234, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ev5(this, (byte) 2));
        kqa kqaVar = this.simpleActionBar;
        if (!z2) {
            i = 2131751710;
        } else {
            i = 2131745666;
        }
        kqaVar.C(1, ve6.M0(i, null), null, null);
        t86 t86Var = new t86(this, context);
        h3a h3aVar = new h3a(context, t86Var, this.resourceProvider, true);
        this.K = h3aVar;
        h3aVar.setDrawBackground(true);
        this.K.setOverScrollMode(0);
        k91 k91Var = new k91((byte) 4, context, this);
        this.fragmentView = k91Var;
        LayoutTransition layoutTransition = new LayoutTransition();
        layoutTransition.setDuration(420L);
        q53 q53Var = q53.h;
        layoutTransition.setInterpolator(2, q53Var);
        layoutTransition.setInterpolator(0, q53Var);
        layoutTransition.setInterpolator(4, q53Var);
        layoutTransition.setInterpolator(1, q53Var);
        layoutTransition.setInterpolator(3, q53Var);
        t86Var.setLayoutTransition(layoutTransition);
        t86Var.setOrientation(1);
        t86Var.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(91.0f));
        this.K.addView(t86Var);
        mi5 mi5Var = new mi5(context);
        this.y = mi5Var;
        mi5Var.setText(ve6.M0(2131748728, null));
        t86Var.addView(this.y);
        yra yraVar = new yra(context, null);
        this.d = yraVar;
        t86Var.addView(yraVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(ve6.M0(2131743784, null));
        this.x.setOnClickListener(new xy5(this, context, (byte) 4));
        this.d.setCallback(new p86(this, (byte) 2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i3 = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i3 >= iArr.length) {
                break;
            }
            i3 = of4.g(iArr[i3], i3, 1, arrayList);
        }
        this.d.b(3, null, ve6.G(1, "Hours", new Object[0]), ve6.G(1, "Days", new Object[0]), ve6.G(1, "Weeks", new Object[0]), ve6.M0(2131747925, null));
        t86Var.addView(this.x, uxe.o(-1, 50));
        lqb lqbVar = new lqb(12, this.resourceProvider, context);
        this.E = lqbVar;
        lqbVar.setText(ve6.M0(2131743785, null));
        t86Var.addView(this.E);
        mi5 mi5Var2 = new mi5(context);
        this.F = mi5Var2;
        mi5Var2.setText(ve6.M0(2131748726, null));
        t86Var.addView(this.F);
        yra yraVar2 = new yra(context, null);
        this.c = yraVar2;
        yraVar2.setCallback(new p86(this, (byte) 3));
        b0();
        t86Var.addView(this.c);
        u86 u86Var = new u86(context, (byte) 0);
        this.G = u86Var;
        u86Var.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(ve6.M0(2131743267, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new v86(this, (byte) 0));
        t86Var.addView(this.G, uxe.o(-1, 50));
        lqb lqbVar2 = new lqb(12, this.resourceProvider, context);
        this.H = lqbVar2;
        lqbVar2.setText(ve6.M0(2131743268, null));
        t86Var.addView(this.H);
        fg7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ae2.t0(M0) && !M0.join_request && !M0.join_to_send) {
            z = true;
        } else {
            z = false;
        }
        ?? zpbVar = new zpb(context);
        this.f = zpbVar;
        int i4 = ctb.d6;
        aub.h(i4, null, zpbVar);
        this.f.setTag(Integer.valueOf(i4));
        this.f.f(ve6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new v6((byte) 4, this, z));
        t86Var.addView(this.f, uxe.o(-1, 56));
        lqb lqbVar3 = new lqb(12, this.resourceProvider, context);
        this.h = lqbVar3;
        if (z) {
            this.f.setCheckBoxIcon(2131232532);
            this.h.setText(ve6.M0(2131754166, null));
        } else {
            lqbVar3.setText(ve6.M0(2131754187, null));
        }
        t86Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = fg7.s1(this.currentAccount).N0(j);
            if ((this.e == null && ae2.V(fg7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                zpb zpbVar2 = new zpb(context);
                this.n = zpbVar2;
                aub.h(i4, null, zpbVar2);
                this.n.setDrawCheckRipple(true);
                this.n.f(ve6.M0(2131745878, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(2131232532);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new xy5(this, new Runnable[1], (byte) 5));
                t86Var.addView(this.n, uxe.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                aub.X(this.s, ctb.A6, null);
                if (getConnectionsManager().isTestBackend()) {
                    i2 = 2131745872;
                } else {
                    i2 = 2131745873;
                }
                x86 x86Var = new x86(this, context, ve6.M0(i2, null), this.resourceProvider);
                this.r = x86Var;
                x86Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                aub.h(i4, getResourceProvider(), this.r);
                x86 x86Var2 = this.r;
                x86Var2.getClass();
                k82 k82Var = new k82(x86Var2, (byte) 1);
                hv3 hv3Var = x86Var2.d;
                hv3Var.setImeOptions(6);
                hv3Var.setOnEditorActionListener(new ky1(k82Var, (byte) 2));
                this.r.addView(this.s, uxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                x86 x86Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(2131232778).mutate();
                x86Var3.getClass();
                ImageView imageView = new ImageView(x86Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                x86Var3.addView(imageView, uxe.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                hv3 hv3Var2 = x86Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) hv3Var2.getLayoutParams();
                layoutParams.leftMargin = gl.M(24.0f);
                hv3Var2.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(gl.M(-1.0f));
                imageView.setTranslationX(gl.M(1.0f));
                t86Var.addView(this.r, uxe.o(-1, 48));
                this.r.setVisibility(8);
                lqb lqbVar4 = new lqb(12, this.resourceProvider, context);
                this.w = lqbVar4;
                if (this.e != null) {
                    lqbVar4.setText(ve6.M0(2131745876, null));
                } else {
                    lqbVar4.setText(gl.Y3(ve6.M0(2131745877, null), new s86(this, (byte) 0)));
                }
                t86Var.addView(this.w, uxe.o(-1, -2));
            }
        }
        u86 u86Var2 = new u86(context, (byte) 1);
        this.L = u86Var2;
        u86Var2.addTextChangedListener(new v86(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(ve6.M0(2131748642, null));
        u86 u86Var3 = this.L;
        int i5 = ctb.y6;
        aub.D(u86Var3, i5, null);
        this.L.setLines(1);
        this.L.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
        this.L.setSingleLine();
        u86 u86Var4 = this.L;
        int i6 = ctb.G6;
        aub.X(u86Var4, i6, null);
        this.L.setTextSize(1, 16.0f);
        t86Var.addView(this.L, uxe.o(-1, 50));
        lqb lqbVar5 = new lqb(12, this.resourceProvider, context);
        this.M = lqbVar5;
        lqbVar5.setText(ve6.M0(2131748643, null));
        t86Var.addView(this.M);
        if (z2) {
            trb trbVar = new trb(context);
            this.J = trbVar;
            aub.h(i4, null, trbVar);
            this.J.b(ve6.M0(2131745742, null), false);
            aub.X(this.J.getTextView(), ctb.p7, null);
            this.J.setOnClickListener(new td5(this, (byte) 18));
            t86Var.addView(this.J);
        }
        k91Var.addView(this.K, uxe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        aub.h(ctb.a7, getResourceProvider(), frameLayout);
        new t06(k91Var, false, new mm0((byte) 17));
        k91Var.addView(this.I, uxe.e(-1, -2, 80));
        aub.h(i4, null, this.y);
        aub.h(i4, null, this.d);
        aub.h(i4, null, this.x);
        aub.h(i4, null, this.F);
        aub.h(i4, null, this.c);
        aub.h(i4, null, this.G);
        aub.h(i4, null, this.L);
        aub.X(this.G, i6, null);
        aub.D(this.G, i5, null);
        aub.X(this.x, i6, null);
        aub.D(this.x, i5, null);
        this.G.setCursorVisible(false);
        c0(this.e);
        k91Var.setClipChildren(false);
        this.K.setClipChildren(false);
        t86Var.setClipChildren(false);
        return k91Var;
    }

    public final void d0(boolean z) {
        int i;
        int i2;
        int i3;
        mi5 mi5Var = this.F;
        int i4 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        mi5Var.setVisibility(i);
        yra yraVar = this.c;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        yraVar.setVisibility(i2);
        u86 u86Var = this.G;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        u86Var.setVisibility(i3);
        lqb lqbVar = this.H;
        if (z) {
            i4 = 0;
        }
        lqbVar.setVisibility(i4);
    }

    @Override
    public final void finishFragment() {
        this.K.getLayoutParams().height = this.K.getHeight();
        super.finishFragment();
    }

    @Override
    public final h3a getScrollViewForSimpleGlass() {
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
