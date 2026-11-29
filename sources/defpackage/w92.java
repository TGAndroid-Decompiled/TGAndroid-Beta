package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class w92 extends e implements kp7 {
    public final Paint E;
    public scc F;
    public final ArrayList G;
    public final ArrayList H;
    public final LinkedHashMap I;
    public final ArrayList J;
    public final LinkedHashMap K;
    public final ArrayList L;
    public boolean M;
    public int N;
    public final int O;
    public boolean P;
    public boolean Q;
    public fn0 R;
    public final TLRPC.ChatFull S;
    public final long T;
    public int U;
    public int V;
    public TLRPC.Chat W;
    public TL_stories.TL_premium_boostsStatus X;
    public int Y;
    public int Z;
    public boolean a;
    public boolean a0;
    public u92 b;
    public final o92 b0;
    public zd c;
    public je0 d;
    public xnb e;
    public job f;
    public t92 h;
    public xpa n;
    public xnb r;
    public odc s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public w92(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.E = new Paint();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new LinkedHashMap();
        this.J = new ArrayList();
        this.K = new LinkedHashMap();
        this.L = new ArrayList();
        this.O = getMessagesController().m4.a2.f();
        this.P = false;
        this.Z = -1;
        this.b0 = new o92(this, (byte) 6);
        this.T = j;
        this.S = chatFull;
    }

    public final void b0(View view, boolean z) {
        this.G.add(view);
        this.H.add(Boolean.valueOf(z));
    }

    public final void c0(hn hnVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(hnVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            hn[] hnVarArr = (hn[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), hn.class);
            for (hn hnVar2 : hnVarArr) {
                hnVar2.setAnimateChanges();
            }
        }
    }

    @Override
    public final boolean canBeginSlide() {
        if (d0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w92.createView(android.content.Context):android.view.View");
    }

    public final boolean d0(boolean z) {
        boolean z2 = !this.I.keySet().equals(this.K.keySet());
        TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = this.X;
        if (tL_premium_boostsStatus != null && tL_premium_boostsStatus.level < this.Y) {
            z2 = false;
        }
        if (this.M != this.a) {
            z2 = true;
        }
        if (z && z2) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
            String M0 = nd6.M0(2131743458, "UnsavedChanges");
            ie ieVar = alertDialog$Builder.a;
            ieVar.S = M0;
            ieVar.U = nd6.M0(2131746102, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(nd6.M0(2131754177, "ApplyTheme"), new fe(this) {
                public final w92 b;

                {
                    this.b = this;
                }

                @Override
                public final void v(ie ieVar2, int i) {
                    byte b = r2;
                    w92 w92Var = this.b;
                    switch (b) {
                        case 0:
                            w92Var.s.performClick();
                            return;
                        default:
                            w92Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(nd6.M0(2131751339, null), new fe(this) {
                public final w92 b;

                {
                    this.b = this;
                }

                @Override
                public final void v(ie ieVar2, int i) {
                    byte b = r2;
                    w92 w92Var = this.b;
                    switch (b) {
                        case 0:
                            w92Var.s.performClick();
                            return;
                        default:
                            w92Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.y1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            qm5 qm5Var = this.parentLayout;
            if (qm5Var != null && qm5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public final void e0(boolean z) {
        if (this.X == null) {
            return;
        }
        if (this.Z == 0) {
            this.Z = 1;
        }
        int size = h0(true).size();
        this.Y = size;
        if (this.X.level < size) {
            if (z) {
                d41.b0(this).Q(2131623982, 36, hm.S2(nd6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
            }
            this.s.setLvlRequiredState(this.Y);
            return;
        }
        this.s.g(null, true);
    }

    public final void f0() {
        if (this.P) {
            this.P = false;
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                this.F.setFocusableInTouchMode(true);
                this.F.requestFocus();
            } else {
                this.h.clearFocus();
            }
            op7.e().k(op7.j1, 512);
            this.c.setLayerType(2, null);
            this.R.a(false, true);
        }
    }

    public final boolean g0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        hn[] hnVarArr = (hn[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, hn.class);
        for (hn hnVar : hnVarArr) {
            this.I.remove(Long.valueOf(hnVar.documentId));
            this.J.remove(Long.valueOf(hnVar.documentId));
            this.b.A(Long.valueOf(hnVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        e0(false);
        return true;
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.F;
    }

    public final ArrayList h0(boolean z) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = this.J;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            Long l = (Long) obj;
            if (l.longValue() != -1) {
                ArrayList arrayList4 = this.L;
                int size2 = arrayList4.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size2) {
                        Object obj2 = arrayList4.get(i2);
                        i2++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj2;
                        if (l.longValue() == tL_availableReaction.activate_animation.id) {
                            TLRPC.TL_reactionEmoji tL_reactionEmoji = new TLRPC.TL_reactionEmoji();
                            tL_reactionEmoji.emoticon = tL_availableReaction.reaction;
                            arrayList.add(tL_reactionEmoji);
                            break;
                        }
                    } else {
                        TLRPC.TL_reactionCustomEmoji tL_reactionCustomEmoji = new TLRPC.TL_reactionCustomEmoji();
                        tL_reactionCustomEmoji.document_id = l.longValue();
                        arrayList.add(tL_reactionCustomEmoji);
                        arrayList2.add(tL_reactionCustomEmoji);
                        break;
                    }
                }
            }
        }
        if (z) {
            return arrayList2;
        }
        return arrayList;
    }

    public final void i0(int i, boolean z, boolean z2) {
        boolean z3;
        int i2;
        int i3;
        if (this.Z != i || this.a != z) {
            this.a = z;
            if (i != 1 && i != 0 && !z) {
                z3 = false;
            } else {
                z3 = true;
            }
            this.e.setChecked(z3);
            if (z3) {
                i2 = brb.f6;
            } else {
                i2 = brb.e6;
            }
            int w0 = brb.w0(null, i2, false);
            xnb xnbVar = this.e;
            if (z2) {
                if (z3) {
                    xnbVar.b(w0, true);
                } else {
                    xnbVar.setBackgroundColorAnimatedReverse(w0);
                }
            } else {
                if (z3) {
                    i3 = brb.f6;
                } else {
                    i3 = brb.e6;
                }
                asb.h(i3, null, xnbVar);
            }
            this.Z = i;
            if (i != 1 && i != 0 && !z) {
                if (z2) {
                    f0();
                    this.w.animate().setListener(null).cancel();
                    this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(r53.f).setListener(new c91(this, (byte) 22)).start();
                    this.h.setFocusableInTouchMode(false);
                    this.F.g3.O(true);
                    return;
                }
                this.w.setVisibility(4);
                this.h.setFocusableInTouchMode(false);
                this.F.g3.O(false);
                return;
            }
            this.w.setVisibility(0);
            this.F.g3.O(z2);
            if (z2) {
                this.w.animate().setListener(null).cancel();
                this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(r53.f).start();
                this.F.post(new o92(this, (byte) 1));
                LinkedHashMap linkedHashMap = this.I;
                if (linkedHashMap.isEmpty()) {
                    this.b.L.clear();
                    this.h.setText("");
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    ArrayList arrayList = this.L;
                    int size = arrayList.size();
                    int i4 = 0;
                    int i5 = 0;
                    while (i5 < size) {
                        int i6 = i5 + 1;
                        o79.a((TLRPC.TL_availableReaction) arrayList.get(i5), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                        i4++;
                        if (i4 >= this.O) {
                            break;
                        }
                        i5 = i6;
                    }
                    this.h.append(spannableStringBuilder);
                    this.h.J();
                    f3a f3aVar = this.b.q0;
                    if (f3aVar != null) {
                        f3aVar.f();
                    }
                    e0(false);
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(float f) {
        float a = owe.a(f, 0.0f, 1.0f);
        zd zdVar = this.c;
        if (zdVar != null && this.w != null) {
            zdVar.setTranslationY((1.0f - a) * zdVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        l0();
        n0();
    }

    public final void k0() {
        xnb xnbVar = this.r;
        boolean z = xnbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            xnbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            hn hnVar = (hn) linkedHashMap.remove(-1L);
            if (hnVar != null) {
                hnVar.setRemoved(new zy1(this, hnVar, (byte) 23));
            }
            c0(hnVar);
            this.b.x(-1L, true);
            e0(false);
            this.h.setMaxLength(i);
            i0(this.Z, this.a, true);
        } else {
            xnbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                v92 v92Var = new v92(this);
                v92Var.cacheType = wm.f();
                v92Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, v92Var);
                spannableString.setSpan(v92Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                e0(true);
                c0(v92Var);
            } catch (Exception e) {
                fd4.g(e, true);
            }
            i0(this.Z, true, true);
        }
        this.h.k(true);
    }

    public final void l0() {
        float f;
        if (this.w != null && this.s != null) {
            fn0 fn0Var = this.R;
            if (fn0Var != null) {
                f = fn0Var.e;
            } else {
                f = 0.0f;
            }
            int round = Math.round((1.0f - f) * this.y);
            ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
            layoutParams.height = hm.L(74.0f) + round;
            this.w.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
            layoutParams2.bottomMargin = hm.L(13.0f) + round;
            this.s.setLayoutParams(layoutParams2);
        }
    }

    public final void m0() {
        if (this.c != null) {
            this.E.setColor(brb.v0(brb.d6, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void n0() {
        float f;
        if (this.F == null) {
            return;
        }
        fn0 fn0Var = this.R;
        if (fn0Var != null) {
            f = fn0Var.e;
        } else {
            f = 0.0f;
        }
        int U1 = hm.U1(f, hm.L(72.0f), hm.L(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        scc sccVar = this.F;
        gs5 gs5Var = this.mSystemInsets;
        fh0.g(sccVar, gs5Var.b, gs5Var.d, a.getCurrentActionBarHeight(), U1);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.P) {
            if (z) {
                f0();
                return false;
            }
        } else if (!d0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ye7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        this.W = N0;
        if (N0 == null) {
            TLRPC.Chat Q = nh7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().b4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().H0().a(-j, new p92(this, (byte) 0));
            getNotificationCenter().b(this, op7.Y4);
            this.L.addAll(getMediaDataController().n);
            op7.e().k(op7.j1, 512);
            getNotificationCenter().b(this, op7.y1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        hm.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().U4(this.T, this.Z, h0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, op7.Y4);
        getNotificationCenter().n(this, op7.y1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        l0();
        m0();
        n0();
    }

    @Override
    public final void onPause() {
        this.a0 = true;
        this.h.setFocusable(false);
        super.onPause();
    }

    @Override
    public final void onResume() {
        super.onResume();
        if (this.a0) {
            this.a0 = false;
            this.h.setFocusable(true);
            this.h.setFocusableInTouchMode(true);
            if (this.P) {
                this.h.K(false);
                hm.d3(new o92(this, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        try {
            super.onThemeColorsChanged();
            xnb xnbVar = this.e;
            if (xnbVar != null && (xnbVar.getBackground() instanceof ColorDrawable)) {
                xnb xnbVar2 = this.e;
                if (xnbVar2.e.h) {
                    i = brb.f6;
                } else {
                    i = brb.e6;
                }
                xnbVar2.setBackgroundColor(brb.w0(null, i, false));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && this.Z != 2) {
            this.fragmentView.setFocusableInTouchMode(true);
            this.fragmentView.requestFocus();
            this.h.setFocusableInTouchMode(true);
        }
        if (z) {
            this.Q = true;
            if (!z2) {
                if (this.b == null) {
                    u92 u92Var = new u92(this, this, getParentActivity(), getResourceProvider(), brb.v0(brb.G6, getResourceProvider()));
                    this.b = u92Var;
                    u92Var.setAnimationsEnabled(false);
                    this.b.setClipChildren(false);
                    asb.h(brb.d6, null, this.b);
                    this.c.addView(this.b, dve.e(-1, -2, 80));
                    je0 je0Var = new je0(getParentActivity(), getResourceProvider());
                    this.d = je0Var;
                    je0Var.setOnBackspace(new p92(this, (byte) 1));
                    this.c.addView(this.d, dve.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                    ArrayList arrayList = this.J;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        this.b.x((Long) obj, false);
                    }
                }
                hm.d3(new kd((byte) 22), 200L);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
