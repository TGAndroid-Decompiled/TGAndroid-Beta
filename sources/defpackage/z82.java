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
public final class z82 extends e implements ap7 {
    public final Paint E;
    public hcc F;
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
    public fm0 R;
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
    public x82 b;
    public final r82 b0;
    public yc c;
    public jd0 d;
    public lnb e;
    public xnb f;
    public w82 h;
    public opa n;
    public lnb r;
    public ddc s;
    public FrameLayout w;
    public ImageView x;
    public int y;

    public z82(long j, TLRPC.ChatFull chatFull) {
        super(null);
        this.E = new Paint();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.I = new LinkedHashMap();
        this.J = new ArrayList();
        this.K = new LinkedHashMap();
        this.L = new ArrayList();
        this.O = getMessagesController().l4.a2.f();
        this.P = false;
        this.Z = -1;
        this.b0 = new r82(this, (byte) 6);
        this.T = j;
        this.S = chatFull;
    }

    public final void Z(View view, boolean z) {
        this.G.add(view);
        this.H.add(Boolean.valueOf(z));
    }

    public final void a0(gm gmVar) {
        Editable text = this.h.getText();
        Layout layout = this.h.getLayout();
        int lineForOffset = layout.getLineForOffset(text.getSpanStart(gmVar)) + 1;
        if (lineForOffset < layout.getLineCount()) {
            gm[] gmVarArr = (gm[]) text.getSpans(layout.getLineStart(lineForOffset), text.length(), gm.class);
            for (gm gmVar2 : gmVarArr) {
                gmVar2.setAnimateChanges();
            }
        }
    }

    public final boolean b0(boolean z) {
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
            String M0 = sc6.M0(2131743482, "UnsavedChanges");
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = M0;
            hdVar.U = sc6.M0(2131746126, "ReactionApplyChangesDialog");
            alertDialog$Builder.j(sc6.M0(2131754201, "ApplyTheme"), new ed(this) {
                public final z82 b;

                {
                    this.b = this;
                }

                @Override
                public final void w(hd hdVar2, int i) {
                    byte b = r2;
                    z82 z82Var = this.b;
                    switch (b) {
                        case 0:
                            z82Var.s.performClick();
                            return;
                        default:
                            z82Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(sc6.M0(2131751363, null), new ed(this) {
                public final z82 b;

                {
                    this.b = this;
                }

                @Override
                public final void w(hd hdVar2, int i) {
                    byte b = r2;
                    z82 z82Var = this.b;
                    switch (b) {
                        case 0:
                            z82Var.s.performClick();
                            return;
                        default:
                            z82Var.finishFragment();
                            return;
                    }
                }
            });
            alertDialog$Builder.o();
        }
        return z2;
    }

    public final void c0(boolean z) {
        if (this.X == null) {
            return;
        }
        if (this.Z == 0) {
            this.Z = 1;
        }
        int size = f0(true).size();
        this.Y = size;
        if (this.X.level < size) {
            if (z) {
                e31.b0(this).Q(2131623982, 36, gl.T2(sc6.G(size, "ReactionReachLvlForReactionShort", Integer.valueOf(size)))).j();
            }
            this.s.setLvlRequiredState(this.Y);
            return;
        }
        this.s.g(null, true);
    }

    @Override
    public final boolean canBeginSlide() {
        if (b0(true)) {
            return false;
        }
        return super.canBeginSlide();
    }

    @Override
    public final android.view.View createView(android.content.Context r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z82.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        if (this.P) {
            this.P = false;
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                this.F.setFocusableInTouchMode(true);
                this.F.requestFocus();
            } else {
                this.h.clearFocus();
            }
            ep7.e().k(ep7.j1, 512);
            this.c.setLayerType(2, null);
            this.R.a(false, true);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.y1 && ((Long) objArr[0]).longValue() == (-this.T)) {
            vl5 vl5Var = this.parentLayout;
            if (vl5Var != null && vl5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public final boolean e0() {
        int editTextSelectionEnd = this.h.getEditTextSelectionEnd();
        int editTextSelectionStart = this.h.getEditTextSelectionStart();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.h.getText());
        if (!this.h.hasSelection()) {
            return false;
        }
        gm[] gmVarArr = (gm[]) spannableStringBuilder.getSpans(editTextSelectionStart, editTextSelectionEnd, gm.class);
        for (gm gmVar : gmVarArr) {
            this.I.remove(Long.valueOf(gmVar.documentId));
            this.J.remove(Long.valueOf(gmVar.documentId));
            this.b.A(Long.valueOf(gmVar.documentId));
        }
        this.h.dispatchKeyEvent(new KeyEvent(0, 67));
        c0(false);
        return true;
    }

    public final ArrayList f0(boolean z) {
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

    public final void g0(int i, boolean z, boolean z2) {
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
                i2 = pqb.f6;
            } else {
                i2 = pqb.e6;
            }
            int w0 = pqb.w0(null, i2, false);
            lnb lnbVar = this.e;
            if (z2) {
                if (z3) {
                    lnbVar.b(w0, true);
                } else {
                    lnbVar.setBackgroundColorAnimatedReverse(w0);
                }
            } else {
                if (z3) {
                    i3 = pqb.f6;
                } else {
                    i3 = pqb.e6;
                }
                nrb.h(i3, null, lnbVar);
            }
            this.Z = i;
            if (i != 1 && i != 0 && !z) {
                if (z2) {
                    d0();
                    this.w.animate().setListener(null).cancel();
                    this.w.animate().alpha(0.0f).setDuration(350L).setInterpolator(t43.f).setListener(new lb1(this, (byte) 20)).start();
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
                this.w.animate().alpha(1.0f).setDuration(350L).setInterpolator(t43.f).start();
                this.F.post(new r82(this, (byte) 1));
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
                        h79.a((TLRPC.TL_availableReaction) arrayList.get(i5), linkedHashMap, this.J, spannableStringBuilder, this.b, this.h.getFontMetricsInt());
                        i4++;
                        if (i4 >= this.O) {
                            break;
                        }
                        i5 = i6;
                    }
                    this.h.append(spannableStringBuilder);
                    this.h.J();
                    x2a x2aVar = this.b.q0;
                    if (x2aVar != null) {
                        x2aVar.f();
                    }
                    c0(false);
                }
            }
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.F;
    }

    public final void h0(float f) {
        float a = bwe.a(f, 0.0f, 1.0f);
        yc ycVar = this.c;
        if (ycVar != null && this.w != null) {
            ycVar.setTranslationY((1.0f - a) * ycVar.getMeasuredHeight());
            this.w.setTranslationY((-a) * this.c.getMeasuredHeight());
        }
        j0();
        l0();
    }

    public final void i0() {
        lnb lnbVar = this.r;
        boolean z = lnbVar.e.h;
        int i = this.O;
        LinkedHashMap linkedHashMap = this.I;
        ArrayList arrayList = this.J;
        if (z) {
            lnbVar.setChecked(false);
            arrayList.remove((Object) (-1L));
            gm gmVar = (gm) linkedHashMap.remove(-1L);
            if (gmVar != null) {
                gmVar.setRemoved(new gy1(this, gmVar, (byte) 22));
            }
            a0(gmVar);
            this.b.x(-1L, true);
            c0(false);
            this.h.setMaxLength(i);
            g0(this.Z, this.a, true);
        } else {
            lnbVar.setChecked(true);
            try {
                this.h.setMaxLength(i + 1);
                SpannableString spannableString = new SpannableString("b");
                y82 y82Var = new y82(this);
                y82Var.cacheType = vl.f();
                y82Var.setAdded();
                arrayList.add(0, -1L);
                linkedHashMap.put(-1L, y82Var);
                spannableString.setSpan(y82Var, 0, spannableString.length(), 33);
                this.h.getText().insert(0, spannableString);
                this.b.x(-1L, true);
                c0(true);
                a0(y82Var);
            } catch (Exception e) {
                yc4.g(e, true);
            }
            g0(this.Z, true, true);
        }
        this.h.k(true);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        float f;
        if (this.w != null && this.s != null) {
            fm0 fm0Var = this.R;
            if (fm0Var != null) {
                f = fm0Var.e;
            } else {
                f = 0.0f;
            }
            int round = Math.round((1.0f - f) * this.y);
            ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
            layoutParams.height = gl.M(74.0f) + round;
            this.w.setLayoutParams(layoutParams);
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.s.getLayoutParams();
            layoutParams2.bottomMargin = gl.M(13.0f) + round;
            this.s.setLayoutParams(layoutParams2);
        }
    }

    public final void k0() {
        if (this.c != null) {
            this.E.setColor(pqb.v0(pqb.d6, this.resourceProvider));
            this.c.setPadding(0, 0, 0, this.y);
            this.c.invalidate();
        }
    }

    public final void l0() {
        float f;
        if (this.F == null) {
            return;
        }
        fm0 fm0Var = this.R;
        if (fm0Var != null) {
            f = fm0Var.e;
        } else {
            f = 0.0f;
        }
        int V1 = gl.V1(f, gl.M(72.0f), gl.M(12.0f) + Math.max(0, this.c.getMeasuredHeight() - this.mSystemInsets.d));
        hcc hccVar = this.F;
        lr5 lr5Var = this.mSystemInsets;
        eg0.g(hccVar, lr5Var.b, lr5Var.d, a.getCurrentActionBarHeight(), V1);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.P) {
            if (z) {
                d0();
                return false;
            }
        } else if (!b0(z)) {
            return super.onBackPressed(z);
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        ce7 messagesController = getMessagesController();
        long j = this.T;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        this.W = M0;
        if (M0 == null) {
            TLRPC.Chat Q = rg7.a0(this.currentAccount).Q(j);
            this.W = Q;
            if (Q != null) {
                getMessagesController().a4(this.W, true);
            }
            return false;
        }
        if (this.S != null) {
            getMessagesController().G0().a(-j, new s82(this, (byte) 0));
            getNotificationCenter().b(this, ep7.Y4);
            this.L.addAll(getMediaDataController().n);
            ep7.e().k(ep7.j1, 512);
            getNotificationCenter().b(this, ep7.y1);
            return super.onFragmentCreate();
        }
        return false;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        gl.r(this.b0);
        if (this.Z == 2 && (this.V != this.U || (this.N != 2 && !this.M && !this.a))) {
            getMessagesController().T4(this.T, this.Z, f0(false), this.V, null, null, null);
        }
        getNotificationCenter().n(this, ep7.Y4);
        getNotificationCenter().n(this, ep7.y1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        this.y = i4;
        j0();
        k0();
        l0();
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
                gl.e3(new r82(this, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        try {
            super.onThemeColorsChanged();
            lnb lnbVar = this.e;
            if (lnbVar != null && (lnbVar.getBackground() instanceof ColorDrawable)) {
                lnb lnbVar2 = this.e;
                if (lnbVar2.e.h) {
                    i = pqb.f6;
                } else {
                    i = pqb.e6;
                }
                lnbVar2.setBackgroundColor(pqb.w0(null, i, false));
            }
        } catch (Exception e) {
            yc4.g(e, true);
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
                    x82 x82Var = new x82(this, this, getParentActivity(), getResourceProvider(), pqb.v0(pqb.G6, getResourceProvider()));
                    this.b = x82Var;
                    x82Var.setAnimationsEnabled(false);
                    this.b.setClipChildren(false);
                    nrb.h(pqb.d6, null, this.b);
                    this.c.addView(this.b, que.e(-1, -2, 80));
                    jd0 jd0Var = new jd0(getParentActivity(), getResourceProvider());
                    this.d = jd0Var;
                    jd0Var.setOnBackspace(new s82(this, (byte) 1));
                    this.c.addView(this.d, que.d(-1, -2.0f, 85, 0.0f, 0.0f, 8.0f, 8.0f));
                    ArrayList arrayList = this.J;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        this.b.x((Long) obj, false);
                    }
                }
                gl.e3(new jc((byte) 22), 200L);
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
