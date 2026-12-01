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
public final class y86 extends e {
    public iqb E;
    public li5 F;
    public t86 G;
    public iqb H;
    public FrameLayout I;
    public qrb J;
    public e3a K;
    public t86 L;
    public iqb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public x86 T;
    public hd U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public vra c;
    public vra d;
    public TLRPC.TL_chatInviteExported e;
    public v86 f;
    public iqb h;
    public wpb n;
    public w86 r;
    public TextView s;
    public iqb w;
    public TextView x;
    public li5 y;

    public y86(int i, long j) {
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
        this.x.setText(ue6.s(j, false));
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
            i2 = nf4.g(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = ue6.M0(2131747925, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = ue6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = ue6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = ue6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = ue6.M0(2131748277, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = ue6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = ue6.D0().B0().format(1000 * j);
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
            i3 = nf4.g(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = ue6.M0(2131747925, null);
            } else {
                strArr[i6] = ((Integer) arrayList.get(i6)).toString();
            }
        }
        this.c.b(i4, null, strArr);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(zsb.Hi));
        hashSet.add(Integer.valueOf(zsb.Fi));
        hashSet.add(Integer.valueOf(zsb.t8));
        hashSet.add(Integer.valueOf(zsb.A8));
        hashSet.add(Integer.valueOf(zsb.v8));
        hashSet.add(Integer.valueOf(zsb.s8));
        hashSet.add(Integer.valueOf(zsb.B6));
        hashSet.add(Integer.valueOf(zsb.L6));
    }

    public final void b0() {
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.S;
            if (i < iArr.length) {
                i = nf4.g(iArr[i], i, 1, arrayList);
            } else {
                this.c.b(3, null, "1", "10", "100", ue6.M0(2131747925, null));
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
            v86 v86Var = this.f;
            if (v86Var != null) {
                xtb.h(zsb.d6, null, v86Var);
                this.f.setChecked(tL_chatInviteExported.request_needed);
            }
            boolean z = true;
            d0(!tL_chatInviteExported.request_needed);
            if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
                yw3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
                this.L.setText(spannableStringBuilder);
            }
            wpb wpbVar = this.n;
            if (wpbVar != null) {
                if (tL_chatInviteExported.subscription_pricing == null) {
                    z = false;
                }
                wpbVar.setChecked(z);
            }
            if (tL_chatInviteExported.subscription_pricing != null) {
                v86 v86Var2 = this.f;
                if (v86Var2 != null) {
                    v86Var2.setChecked(false);
                    this.f.setCheckBoxIcon(2131232532);
                }
                iqb iqbVar = this.h;
                if (iqbVar != null) {
                    iqbVar.setText(ue6.M0(2131754186, null));
                }
            }
            w86 w86Var = this.r;
            if (w86Var != null) {
                if (tL_chatInviteExported.subscription_pricing != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                w86Var.setVisibility(i);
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
            this.simpleActionBar.setTitle(ue6.M0(2131748018, null));
        } else if (z2) {
            this.simpleActionBar.setTitle(ue6.M0(2131751234, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 2));
        hqa hqaVar = this.simpleActionBar;
        if (!z2) {
            i = 2131751710;
        } else {
            i = 2131745666;
        }
        hqaVar.C(1, ue6.M0(i, null), null, null);
        s86 s86Var = new s86(this, context);
        e3a e3aVar = new e3a(context, s86Var, this.resourceProvider, true);
        this.K = e3aVar;
        e3aVar.setDrawBackground(true);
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
        s86Var.setLayoutTransition(layoutTransition);
        s86Var.setOrientation(1);
        s86Var.setPadding(gl.M(12.0f), gl.M(4.0f), gl.M(12.0f), gl.M(91.0f));
        this.K.addView(s86Var);
        li5 li5Var = new li5(context);
        this.y = li5Var;
        li5Var.setText(ue6.M0(2131748728, null));
        s86Var.addView(this.y);
        vra vraVar = new vra(context, null);
        this.d = vraVar;
        s86Var.addView(vraVar);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
        this.x.setGravity(16);
        this.x.setTextSize(1, 16.0f);
        this.x.setHint(ue6.M0(2131743784, null));
        this.x.setOnClickListener(new wy5(this, context, (byte) 4));
        this.d.setCallback(new o86(this, (byte) 2));
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i3 = 0;
        while (true) {
            int[] iArr = this.Q;
            if (i3 >= iArr.length) {
                break;
            }
            i3 = nf4.g(iArr[i3], i3, 1, arrayList);
        }
        this.d.b(3, null, ue6.G(1, "Hours", new Object[0]), ue6.G(1, "Days", new Object[0]), ue6.G(1, "Weeks", new Object[0]), ue6.M0(2131747925, null));
        s86Var.addView(this.x, rxe.o(-1, 50));
        iqb iqbVar = new iqb(12, this.resourceProvider, context);
        this.E = iqbVar;
        iqbVar.setText(ue6.M0(2131743785, null));
        s86Var.addView(this.E);
        li5 li5Var2 = new li5(context);
        this.F = li5Var2;
        li5Var2.setText(ue6.M0(2131748726, null));
        s86Var.addView(this.F);
        vra vraVar2 = new vra(context, null);
        this.c = vraVar2;
        vraVar2.setCallback(new o86(this, (byte) 3));
        b0();
        s86Var.addView(this.c);
        t86 t86Var = new t86(context, (byte) 0);
        this.G = t86Var;
        t86Var.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
        this.G.setGravity(16);
        this.G.setTextSize(1, 16.0f);
        this.G.setHint(ue6.M0(2131743267, null));
        this.G.setKeyListener(DigitsKeyListener.getInstance("0123456789."));
        this.G.setInputType(2);
        this.G.addTextChangedListener(new u86(this, (byte) 0));
        s86Var.addView(this.G, rxe.o(-1, 50));
        iqb iqbVar2 = new iqb(12, this.resourceProvider, context);
        this.H = iqbVar2;
        iqbVar2.setText(ue6.M0(2131743268, null));
        s86Var.addView(this.H);
        fg7 messagesController = getMessagesController();
        long j = this.b;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (ae2.t0(M0) && !M0.join_request && !M0.join_to_send) {
            z = true;
        } else {
            z = false;
        }
        ?? wpbVar = new wpb(context);
        this.f = wpbVar;
        int i4 = zsb.d6;
        xtb.h(i4, null, wpbVar);
        this.f.setTag(Integer.valueOf(i4));
        this.f.f(ue6.M0(2131754192, null), false, false);
        this.f.setOnClickListener(new v6((byte) 4, this, z));
        s86Var.addView(this.f, rxe.o(-1, 56));
        iqb iqbVar3 = new iqb(12, this.resourceProvider, context);
        this.h = iqbVar3;
        if (z) {
            this.f.setCheckBoxIcon(2131232532);
            this.h.setText(ue6.M0(2131754166, null));
        } else {
            iqbVar3.setText(ue6.M0(2131754187, null));
        }
        s86Var.addView(this.h);
        if (M0 == null || M0.username == null) {
            TLRPC.ChatFull N0 = fg7.s1(this.currentAccount).N0(j);
            if ((this.e == null && ae2.V(fg7.s1(this.currentAccount).M0(Long.valueOf(j))) && N0 != null && N0.paid_media_allowed) || ((tL_chatInviteExported = this.e) != null && tL_chatInviteExported.subscription_pricing != null)) {
                wpb wpbVar2 = new wpb(context);
                this.n = wpbVar2;
                xtb.h(i4, null, wpbVar2);
                this.n.setDrawCheckRipple(true);
                this.n.f(ue6.M0(2131745878, null), false, true);
                if (this.e != null) {
                    this.n.setCheckBoxIcon(2131232532);
                    this.n.setEnabled(false);
                }
                this.n.setOnClickListener(new wy5(this, new Runnable[1], (byte) 5));
                s86Var.addView(this.n, rxe.o(-1, 48));
                TextView textView2 = new TextView(context);
                this.s = textView2;
                textView2.setTextSize(1, 16.0f);
                xtb.X(this.s, zsb.A6, null);
                if (getConnectionsManager().isTestBackend()) {
                    i2 = 2131745872;
                } else {
                    i2 = 2131745873;
                }
                w86 w86Var = new w86(this, context, ue6.M0(i2, null), this.resourceProvider);
                this.r = w86Var;
                w86Var.d.setInputType(2);
                this.r.d.setRawInputType(2);
                xtb.h(i4, getResourceProvider(), this.r);
                w86 w86Var2 = this.r;
                w86Var2.getClass();
                k82 k82Var = new k82(w86Var2, (byte) 1);
                gv3 gv3Var = w86Var2.d;
                gv3Var.setImeOptions(6);
                gv3Var.setOnEditorActionListener(new ky1(k82Var, (byte) 2));
                this.r.addView(this.s, rxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 19.0f, 0.0f));
                w86 w86Var3 = this.r;
                Drawable mutate = getParentActivity().getResources().getDrawable(2131232778).mutate();
                w86Var3.getClass();
                ImageView imageView = new ImageView(w86Var3.getContext());
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                imageView.setImageDrawable(mutate);
                w86Var3.addView(imageView, rxe.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
                gv3 gv3Var2 = w86Var3.d;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) gv3Var2.getLayoutParams();
                layoutParams.leftMargin = gl.M(24.0f);
                gv3Var2.setLayoutParams(layoutParams);
                imageView.setScaleX(0.83f);
                imageView.setScaleY(0.83f);
                imageView.setTranslationY(gl.M(-1.0f));
                imageView.setTranslationX(gl.M(1.0f));
                s86Var.addView(this.r, rxe.o(-1, 48));
                this.r.setVisibility(8);
                iqb iqbVar4 = new iqb(12, this.resourceProvider, context);
                this.w = iqbVar4;
                if (this.e != null) {
                    iqbVar4.setText(ue6.M0(2131745876, null));
                } else {
                    iqbVar4.setText(gl.Y3(ue6.M0(2131745877, null), new r86(this, (byte) 0)));
                }
                s86Var.addView(this.w, rxe.o(-1, -2));
            }
        }
        t86 t86Var2 = new t86(context, (byte) 1);
        this.L = t86Var2;
        t86Var2.addTextChangedListener(new u86(this, (byte) 1));
        this.L.setCursorVisible(false);
        this.L.setFilters(new InputFilter[]{new InputFilter.LengthFilter(32)});
        this.L.setGravity(16);
        this.L.setHint(ue6.M0(2131748642, null));
        t86 t86Var3 = this.L;
        int i5 = zsb.y6;
        xtb.D(t86Var3, i5, null);
        this.L.setLines(1);
        this.L.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
        this.L.setSingleLine();
        t86 t86Var4 = this.L;
        int i6 = zsb.G6;
        xtb.X(t86Var4, i6, null);
        this.L.setTextSize(1, 16.0f);
        s86Var.addView(this.L, rxe.o(-1, 50));
        iqb iqbVar5 = new iqb(12, this.resourceProvider, context);
        this.M = iqbVar5;
        iqbVar5.setText(ue6.M0(2131748643, null));
        s86Var.addView(this.M);
        if (z2) {
            qrb qrbVar = new qrb(context);
            this.J = qrbVar;
            xtb.h(i4, null, qrbVar);
            this.J.b(ue6.M0(2131745742, null), false);
            xtb.X(this.J.getTextView(), zsb.p7, null);
            this.J.setOnClickListener(new sd5(this, (byte) 18));
            s86Var.addView(this.J);
        }
        k91Var.addView(this.K, rxe.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.I = frameLayout;
        xtb.h(zsb.a7, getResourceProvider(), frameLayout);
        new s06(k91Var, false, new mm0((byte) 17));
        k91Var.addView(this.I, rxe.e(-1, -2, 80));
        xtb.h(i4, null, this.y);
        xtb.h(i4, null, this.d);
        xtb.h(i4, null, this.x);
        xtb.h(i4, null, this.F);
        xtb.h(i4, null, this.c);
        xtb.h(i4, null, this.G);
        xtb.h(i4, null, this.L);
        xtb.X(this.G, i6, null);
        xtb.D(this.G, i5, null);
        xtb.X(this.x, i6, null);
        xtb.D(this.x, i5, null);
        this.G.setCursorVisible(false);
        c0(this.e);
        k91Var.setClipChildren(false);
        this.K.setClipChildren(false);
        s86Var.setClipChildren(false);
        return k91Var;
    }

    public final void d0(boolean z) {
        int i;
        int i2;
        int i3;
        li5 li5Var = this.F;
        int i4 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        li5Var.setVisibility(i);
        vra vraVar = this.c;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        vraVar.setVisibility(i2);
        t86 t86Var = this.G;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        t86Var.setVisibility(i3);
        iqb iqbVar = this.H;
        if (z) {
            i4 = 0;
        }
        iqbVar.setVisibility(i4);
    }

    @Override
    public final void finishFragment() {
        this.K.getLayoutParams().height = this.K.getHeight();
        super.finishFragment();
    }

    @Override
    public final e3a getScrollViewForSimpleGlass() {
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
