package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public class xi1 extends e implements as7 {
    public TLRPC.EmojiStatus E;
    public TLRPC.WallPaper F;
    public TLRPC.WallPaper G;
    public TLRPC.WallPaper H;
    public Drawable I;
    public SpannableStringBuilder J;
    public boolean K;
    public l79 L;
    public r7 M;
    public mc9 N;
    public ki1 O;
    public FrameLayout P;
    public a61 Q;
    public gi1 R;
    public int S;
    public int T;
    public boolean U;
    public int V;
    public int W;
    public int X;
    public int Y;
    public int Z;
    public final long a;
    public int a0;
    public int b;
    public boolean b0;
    public TL_stories.TL_premium_boostsStatus c;
    public int c0;
    public boolean d;
    public int d0;
    public int e;
    public int e0;
    public int f;
    public int f0;
    public int g0;
    public long h;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public e m0;
    public long n;
    public hi1 n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public int r;
    public stb r0;
    public int s;
    public final SparseIntArray s0;
    public final s77 t0;
    public final s77 u0;
    public final s77 v0;
    public long w;
    public final s77 w0;
    public long x;
    public final Drawable x0;
    public TLRPC.EmojiStatus y;
    public final Drawable y0;
    public final Paint z0;

    public xi1(long j) {
        super(null);
        boolean o = xtb.I.o();
        this.K = o;
        this.S = 0;
        this.q0 = o;
        this.s0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.z0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(xtb.v0(xtb.d7, this.resourceProvider));
        this.x0 = a.b.getDrawable(2131232099).mutate();
        this.y0 = a.b.getDrawable(2131232185).mutate();
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            this.b = M0.level;
        }
        zg7.s1(this.currentAccount).G0().a(j, new y0(this, M0, (byte) 14));
        this.resourceProvider = new wi1(this);
        this.t0 = new s77(0, false, false, this.resourceProvider);
        this.u0 = new s77(0, false, true, this.resourceProvider);
        this.v0 = new s77(0, true, false, this.resourceProvider);
        this.w0 = new s77(0, true, true, this.resourceProvider);
    }

    public static void f1(View view) {
        if (view instanceof li1) {
            ((li1) view).updateColors();
        } else if (view instanceof qqb) {
            ((qqb) view).updateColors();
        } else if (view instanceof oi1) {
            ((oi1) view).updateColors();
        } else if (view instanceof vi1) {
            ((vi1) view).updateColors();
        }
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi1.A0():void");
    }

    public void B0() {
        mc9 mc9Var = new mc9(getParentActivity(), this.resourceProvider);
        this.N = mc9Var;
        mc9Var.setSections(false);
    }

    public final View C0(int i) {
        for (int i2 = 0; i2 < this.N.getChildCount(); i2++) {
            View childAt = this.N.getChildAt(i2);
            this.N.getClass();
            if (RecyclerView.S(childAt) == i) {
                return childAt;
            }
        }
        return null;
    }

    public int D0() {
        return getMessagesController().l4.p2.f();
    }

    public int E0() {
        return 0;
    }

    public int F0() {
        return 0;
    }

    public final TLRPC.Document G0(TLRPC.StickerSet stickerSet) {
        if (stickerSet != null && stickerSet.thumb_document_id == 0) {
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0);
            }
        }
        return null;
    }

    public final long H0(TLRPC.StickerSet stickerSet) {
        if (stickerSet == null) {
            return 0L;
        }
        long j = stickerSet.thumb_document_id;
        if (j == 0) {
            TLRPC.TL_messages_stickerSet a0 = getMediaDataController().a0(stickerSet);
            if (!a0.documents.isEmpty()) {
                return a0.documents.get(0).id;
            }
        }
        return j;
    }

    public int I0() {
        return 2131752376;
    }

    public int J0() {
        return getMessagesController().l4.g2.f();
    }

    public int K0() {
        return 2131752377;
    }

    public int L0() {
        return 0;
    }

    public int M0() {
        return 3;
    }

    public int N0() {
        return getMessagesController().l4.f2.f();
    }

    public int O0() {
        return 2131752282;
    }

    public int P0() {
        return 0;
    }

    public int Q0() {
        return 0;
    }

    public int R0() {
        return 2131752220;
    }

    public int S0() {
        return getMessagesController().l4.o2.f();
    }

    public int T0() {
        return 2131752221;
    }

    public final boolean U0() {
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && uh3.a(this.y, this.E) && qg2.t(this.F, this.G)) {
            return false;
        }
        return true;
    }

    public boolean V0() {
        return false;
    }

    public final void W0(org.telegram.tgnet.TLRPC.ChatFull r23, android.view.View r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi1.W0(org.telegram.tgnet.TLRPC$ChatFull, android.view.View, int):void");
    }

    public final void X0(defpackage.xh1 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi1.X0(xh1):void");
    }

    public final void Y0() {
        stb stbVar = this.resourceProvider;
        if (stbVar instanceof wi1) {
            xi1 xi1Var = ((wi1) stbVar).a;
            xi1Var.K = !xi1Var.K;
            xi1Var.k1();
            xi1Var.g1(false);
        } else {
            this.K = !this.K;
            k1();
        }
        b1(this.K, true);
        g1(false);
        xtb.Em++;
    }

    public final int Z0() {
        pg7 d;
        pg7 pg7Var = null;
        int i = 0;
        if (this.e != this.f) {
            qg7 qg7Var = getMessagesController().F3;
            if (qg7Var == null) {
                d = null;
            } else {
                d = qg7Var.d(this.f);
            }
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().l4.e2.f());
        }
        if (this.r != this.s) {
            qg7 qg7Var2 = getMessagesController().G3;
            if (qg7Var2 != null) {
                pg7Var = qg7Var2.d(this.s);
            }
            if (pg7Var != null) {
                i = Math.max(i, pg7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, N0());
        }
        if (!uh3.a(this.y, this.E)) {
            i = Math.max(i, J0());
        }
        if (!qg2.t(this.F, this.G)) {
            return Math.max(i, S0());
        }
        return i;
    }

    public final void b1(boolean z, boolean z2) {
        int i;
        if (this.q0 != z) {
            this.q0 = z;
            int i2 = 0;
            if (z2) {
                l79 l79Var = this.L;
                if (z) {
                    i2 = l79Var.e[0];
                }
                l79Var.K(i2);
                l79 l79Var2 = this.L;
                if (l79Var2 != null) {
                    l79Var2.start();
                    return;
                }
                return;
            }
            if (z) {
                i = this.L.e[0] - 1;
            } else {
                i = 0;
            }
            this.L.I(i, false, true);
            this.L.K(i);
            r7 r7Var = this.M;
            if (r7Var != null) {
                r7Var.invalidate();
            }
        }
    }

    public final void c1() {
        if (getVisibleDialog() != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, getResourceProvider(), getParentActivity());
        String M0 = pf6.M0(2131752392, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = pf6.M0(2131752391, null);
        alertDialog$Builder.g(pf6.M0(2131751326, null), new md(this) {
            public final xi1 b;

            {
                this.b = this;
            }

            @Override
            public final void n(pd pdVar2, int i) {
                byte b = r2;
                xi1 xi1Var = this.b;
                switch (b) {
                    case 0:
                        xi1Var.finishFragment();
                        return;
                    default:
                        xi1Var.A0();
                        return;
                }
            }
        });
        alertDialog$Builder.j(pf6.M0(2131754201, null), new md(this) {
            public final xi1 b;

            {
                this.b = this;
            }

            @Override
            public final void n(pd pdVar2, int i) {
                byte b = r2;
                xi1 xi1Var = this.b;
                switch (b) {
                    case 0:
                        xi1Var.finishFragment();
                        return;
                    default:
                        xi1Var.A0();
                        return;
                }
            }
        });
        showDialog(pdVar);
        vub.X((TextView) pdVar.c(-2), xtb.q7, getResourceProvider());
    }

    @Override
    public View createView(Context context) {
        r7 d;
        float f;
        zg7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (M0 != null) {
            int F = ne2.F(M0);
            this.f = F;
            this.e = F;
            long G = ne2.G(M0);
            this.n = G;
            this.h = G;
            int I = ne2.I(M0);
            this.s = I;
            this.r = I;
            long J = ne2.J(M0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = M0.emoji_status;
            this.E = emojiStatus;
            this.y = emojiStatus;
        }
        TLRPC.ChatFull N0 = getMessagesController().N0(j);
        if (N0 != null) {
            TLRPC.WallPaper wallPaper = N0.wallpaper;
            this.G = wallPaper;
            this.F = wallPaper;
            String h = qg2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.H = this.F;
            }
        }
        r8 r8Var = new r8(this, (byte) 21);
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            braVar.setBackButtonImage(2131231246);
            this.simpleActionBar.setTitle(pf6.M0(2131752393, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(r8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setTitle(pf6.M0(2131752393, null));
            this.actionBar.setActionBarMenuOnItemClick(r8Var);
        }
        l79 l79Var = new l79(2131624237, ol.M(28.0f), ol.M(28.0f), true, null);
        this.L = l79Var;
        l79Var.h = true;
        if (!this.K) {
            l79Var.K(0);
            this.L.H(0);
        } else {
            l79Var.H(35);
            this.L.K(36);
        }
        this.L.a0 = true;
        int v0 = xtb.v0(xtb.J9, this.resourceProvider);
        this.L.L(v0, "Sunny");
        this.L.L(v0, "Path 6");
        this.L.L(v0, "Path");
        this.L.L(v0, "Path 5");
        bra braVar2 = this.simpleActionBar;
        if (braVar2 != null) {
            hra E = braVar2.E();
            l79 l79Var2 = this.L;
            E.getClass();
            d = E.b(1, 0, null, l79Var2, ol.M(48.0f), null);
        } else {
            d = this.actionBar.w().d(1, this.L);
        }
        this.M = d;
        FrameLayout frameLayout = new FrameLayout(context);
        j1();
        B0();
        if (!this.d) {
            setHasOwnBackground(true);
            this.N.setSectionsDrawBackground(true);
        } else {
            this.N.setBackgroundColor(getThemedColor(xtb.a7));
        }
        mc9 mc9Var = this.N;
        ki1 ki1Var = new ki1(this);
        this.O = ki1Var;
        mc9Var.setAdapter(ki1Var);
        new m95(3);
        this.N.setLayoutManager(new v86());
        mc9 mc9Var2 = this.N;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(mc9Var2, tye.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.N.setOnItemClickListener(new l0(this, N0, (byte) 5));
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.N.setItemAnimator(yd3Var);
        a61 a61Var = new a61(this.resourceProvider, context, true);
        a61Var.setRoundRadius(24);
        this.Q = a61Var;
        a61Var.i(pf6.M0(2131754203, null), false, true);
        this.Q.setOnClickListener(new r91(this, (byte) 7));
        e1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P = frameLayout2;
        if (this.d) {
            vub.h(xtb.a7, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.P));
        }
        this.P.addView(this.Q, tye.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.P, tye.e(-1, 68, 80));
        setBulletinDelegate(new sy(this, (byte) 5));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-this.a));
            this.c = tL_premium_boostsStatus;
            int i = tL_premium_boostsStatus.level;
            this.b = i;
            if (M0 != null) {
                M0.level = i;
            }
            ki1 ki1Var = this.O;
            if (ki1Var != null) {
                ki1Var.f();
            }
            e1(true);
        }
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = es7.q3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                d1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == es7.W2) {
            if (!((Boolean) objArr[1]).booleanValue()) {
                getMessagesController().G0().a(j, new bi1(this, (byte) 2));
            }
        } else if (i == es7.y1 && j == ((Long) objArr[0]).longValue()) {
            ro5 ro5Var = this.parentLayout;
            if (ro5Var != null && ro5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    public void e1(boolean z) {
        if (this.Q != null && this.c != null) {
            int Z0 = Z0();
            if (this.b >= Z0) {
                this.Q.g(null, z);
                return;
            }
            if (this.J == null) {
                this.J = new SpannableStringBuilder("l");
                mo2 mo2Var = new mo2(2131231983, 0);
                mo2Var.n = 1;
                this.J.setSpan(mo2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.J).append((CharSequence) pf6.G(Z0, "BoostLevelRequired", new Object[0]));
            this.Q.g(spannableStringBuilder, z);
        }
    }

    public void g1(boolean z) {
        int themedColor;
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            braVar.updateColors();
        } else {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i = -1;
            if (this.d && this.s != -1) {
                themedColor = -1;
            } else {
                themedColor = getThemedColor(xtb.A8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(xtb.v8);
            }
            aVar2.L(i, false);
            this.actionBar.K(getThemedColor(xtb.t8), false);
        }
        if (!z) {
            this.O.f();
            ol.e0(this.N, new ym0(this));
            if (this.d) {
                this.P.setBackgroundColor(getThemedColor(xtb.a7));
            }
            this.Q.updateColors();
            setNavigationBarColor(getNavigationBarColor());
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        if (!this.d) {
            return this.N;
        }
        return null;
    }

    public final void h1(boolean z) {
        t87 messageObject;
        View C0 = C0(this.T);
        View C02 = C0(this.U ? 1 : 0);
        View C03 = C0(this.V);
        View C04 = C0(this.X);
        if (C0 instanceof qwb) {
            qwb qwbVar = (qwb) C0;
            ld2[] cells = qwbVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                ld2 ld2Var = cells[i];
                if (ld2Var != null && (messageObject = ld2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = tr8.e(this.I, this.currentAccount, this.G, this.K);
            this.I = e;
            qwbVar.setOverrideBackground(e);
        }
        if (C02 instanceof d98) {
            ((d98) C02).a(this.f, z);
        } else if (C02 instanceof oi1) {
            ((oi1) C02).a(this.f, z);
        }
        if (C03 instanceof li1) {
            li1 li1Var = (li1) C03;
            li1Var.a(this.currentAccount, this.f, true);
            li1Var.c(this.n, false, z);
        }
        if (C04 instanceof vi1) {
            vi1 vi1Var = (vi1) C04;
            String h = qg2.h(this.G);
            if (h == null && this.G == null && this.H != null) {
                h = "❌";
            }
            vi1Var.a(h, z);
            vi1Var.setGalleryWallpaper(this.H);
        }
    }

    public final void i1() {
        TLRPC.StickerSet stickerSet;
        TLRPC.StickerSet stickerSet2;
        View C0 = C0(this.a0);
        View C02 = C0(this.c0);
        View C03 = C0(this.d0);
        View C04 = C0(this.g0);
        View C05 = C0(this.i0);
        View C06 = C0(this.k0);
        if (C0 instanceof qi1) {
            TLRPC.EmojiStatus emojiStatus = this.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                qi1 qi1Var = (qi1) C0;
                pi1 pi1Var = qi1Var.b;
                pg7 a = pg7.a(emojiStatus);
                pi1Var.c(a, true);
                qi1Var.a.c(a, true);
                pi1Var.d(((TLRPC.TL_emojiStatusCollectible) this.E).pattern_document_id, true, true);
            } else {
                qi1 qi1Var2 = (qi1) C0;
                pi1 pi1Var2 = qi1Var2.b;
                int i = this.s;
                pi1Var2.b(i, true);
                qi1Var2.a.b(qi1Var2.h.currentAccount, i, true);
                pi1Var2.d(this.x, false, true);
            }
            qi1 qi1Var3 = (qi1) C0;
            pi1 pi1Var3 = qi1Var3.b;
            pi1Var3.e(uh3.f(this.E), false, true);
            pi1Var3.a(this.f);
            qi1Var3.updateColors();
        }
        if (C02 instanceof d98) {
            ((d98) C02).a(this.s, true);
        } else if (C02 instanceof oi1) {
            ((oi1) C02).a(this.f, true);
        }
        if (C03 instanceof li1) {
            li1 li1Var = (li1) C03;
            li1Var.a(this.currentAccount, this.s, false);
            li1Var.c(this.x, false, true);
        }
        if (C04 instanceof li1) {
            TLRPC.EmojiStatus emojiStatus2 = this.E;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((li1) C04).b(pg7.a(emojiStatus2));
            } else {
                ((li1) C04).a(this.currentAccount, this.s, false);
            }
            ((li1) C04).c(uh3.f(this.E), uh3.A(this.E), true);
        }
        boolean z = C05 instanceof li1;
        long j = this.a;
        if (z) {
            li1 li1Var2 = (li1) C05;
            li1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                li1Var2.c(H0(stickerSet2), false, false);
            } else {
                li1Var2.c(0L, false, false);
            }
        }
        if (C06 instanceof li1) {
            TLRPC.ChatFull N02 = getMessagesController().N0(-j);
            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                ((li1) C06).d(G0(stickerSet));
            } else {
                ((li1) C06).c(0L, false, false);
            }
        }
        j1();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return !this.d;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (U0() && this.b >= Z0()) {
            return false;
        }
        return true;
    }

    public void j1() {
        ki1 ki1Var;
        ki1 ki1Var2;
        boolean z = false;
        this.T = 0;
        this.U = true;
        this.V = 2;
        this.W = 3;
        this.X = 4;
        this.Y = 5;
        this.Z = 6;
        this.a0 = 7;
        this.c0 = 8;
        this.S = 10;
        this.d0 = 9;
        if (this.x == 0 && this.s < 0 && !(this.E instanceof TLRPC.TL_emojiStatusCollectible)) {
            int i = this.f0;
            this.f0 = -1;
            if (i >= 0 && (ki1Var2 = this.O) != null) {
                ki1Var2.s(i);
                this.O.g(this.d0);
            }
        } else {
            if (this.f0 >= 0) {
                z = true;
            }
            this.S = 11;
            this.f0 = 10;
            if (!z && (ki1Var = this.O) != null) {
                ki1Var.i(10);
                this.O.g(this.d0);
            }
        }
        int i2 = this.S;
        this.e0 = i2;
        this.g0 = i2 + 1;
        this.S = i2 + 3;
        this.h0 = i2 + 2;
    }

    public final void k1() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xi1.k1():void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.b >= Z0() && U0()) {
            if (z) {
                c1();
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public boolean onFragmentCreate() {
        getMediaDataController().a1();
        getNotificationCenter().b(this, es7.W2);
        getNotificationCenter().b(this, es7.q3);
        getNotificationCenter().b(this, es7.y1);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, es7.W2);
        getNotificationCenter().n(this, es7.q3);
        getNotificationCenter().n(this, es7.y1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (!this.d && this.P != null) {
            int M = ol.M(68.0f) + i4;
            ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.P.setLayoutParams(layoutParams);
            }
            if (this.P.getPaddingLeft() != i || this.P.getPaddingRight() != i3 || this.P.getPaddingBottom() != i4) {
                this.P.setPadding(i, 0, i3, i4);
            }
            ch0.i(this.N, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), ol.M(68.0f));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            z0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        fu5 fu5Var = this.mSystemInsets;
        onInsets(fu5Var.a, fu5Var.b, fu5Var.c, fu5Var.d);
    }

    @Override
    public final void setResourceProvider(stb stbVar) {
        this.r0 = stbVar;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return !this.d;
    }

    public final void y0() {
        int themedColor;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar == null) {
            return;
        }
        int i = -1;
        if (this.d && this.s != -1) {
            themedColor = -1;
        } else {
            themedColor = getThemedColor(xtb.A8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(xtb.v8);
        }
        aVar2.L(i, false);
    }

    public void z0() {
        y0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(xtb.s8));
        }
        mc9 mc9Var = this.N;
        if (mc9Var != null && this.d) {
            mc9Var.setBackgroundColor(getThemedColor(xtb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(xtb.a7));
        }
    }

    public void a1(int i) {
    }
}
