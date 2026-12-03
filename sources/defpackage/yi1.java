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
public class yi1 extends e implements as7 {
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
    public li1 O;
    public FrameLayout P;
    public b61 Q;
    public hi1 R;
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
    public ii1 n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public int r;
    public stb r0;
    public int s;
    public final SparseIntArray s0;
    public final t77 t0;
    public final t77 u0;
    public final t77 v0;
    public long w;
    public final t77 w0;
    public long x;
    public final Drawable x0;
    public TLRPC.EmojiStatus y;
    public final Drawable y0;
    public final Paint z0;

    public yi1(long j) {
        super(null);
        boolean o = wtb.I.o();
        this.K = o;
        this.S = 0;
        this.q0 = o;
        this.s0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.z0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(wtb.v0(wtb.d7, this.resourceProvider));
        this.x0 = a.b.getDrawable(2131232099).mutate();
        this.y0 = a.b.getDrawable(2131232185).mutate();
        this.a = j;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(-j));
        if (M0 != null) {
            this.b = M0.level;
        }
        ah7.s1(this.currentAccount).G0().a(j, new y0(this, M0, (byte) 14));
        this.resourceProvider = new xi1(this);
        this.t0 = new t77(0, false, false, this.resourceProvider);
        this.u0 = new t77(0, false, true, this.resourceProvider);
        this.v0 = new t77(0, true, false, this.resourceProvider);
        this.w0 = new t77(0, true, true, this.resourceProvider);
    }

    public static void f1(View view) {
        if (view instanceof mi1) {
            ((mi1) view).updateColors();
        } else if (view instanceof qqb) {
            ((qqb) view).updateColors();
        } else if (view instanceof pi1) {
            ((pi1) view).updateColors();
        } else if (view instanceof wi1) {
            ((wi1) view).updateColors();
        }
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi1.A0():void");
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
        return getMessagesController().n4.q2.f();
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
        return getMessagesController().n4.h2.f();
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
        return getMessagesController().n4.g2.f();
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
        return getMessagesController().n4.p2.f();
    }

    public int T0() {
        return 2131752221;
    }

    public final boolean U0() {
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && vh3.a(this.y, this.E) && rg2.t(this.F, this.G)) {
            return false;
        }
        return true;
    }

    public boolean V0() {
        return false;
    }

    public final void W0(org.telegram.tgnet.TLRPC.ChatFull r23, android.view.View r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi1.W0(org.telegram.tgnet.TLRPC$ChatFull, android.view.View, int):void");
    }

    public final void X0(defpackage.yh1 r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi1.X0(yh1):void");
    }

    public final void Y0() {
        stb stbVar = this.resourceProvider;
        if (stbVar instanceof xi1) {
            yi1 yi1Var = ((xi1) stbVar).a;
            yi1Var.K = !yi1Var.K;
            yi1Var.k1();
            yi1Var.g1(false);
        } else {
            this.K = !this.K;
            k1();
        }
        b1(this.K, true);
        g1(false);
        wtb.Em++;
    }

    public final int Z0() {
        qg7 d;
        qg7 qg7Var = null;
        int i = 0;
        if (this.e != this.f) {
            rg7 rg7Var = getMessagesController().H3;
            if (rg7Var == null) {
                d = null;
            } else {
                d = rg7Var.d(this.f);
            }
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().n4.f2.f());
        }
        if (this.r != this.s) {
            rg7 rg7Var2 = getMessagesController().I3;
            if (rg7Var2 != null) {
                qg7Var = rg7Var2.d(this.s);
            }
            if (qg7Var != null) {
                i = Math.max(i, qg7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, N0());
        }
        if (!vh3.a(this.y, this.E)) {
            i = Math.max(i, J0());
        }
        if (!rg2.t(this.F, this.G)) {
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
                l79Var.L(i2);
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
            this.L.J(i, false, true);
            this.L.L(i);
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
        String M0 = qf6.M0(2131752392, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.M0(2131752391, null);
        alertDialog$Builder.g(qf6.M0(2131751326, null), new nd(this) {
            public final yi1 b;

            {
                this.b = this;
            }

            @Override
            public final void n(qd qdVar2, int i) {
                byte b = r2;
                yi1 yi1Var = this.b;
                switch (b) {
                    case 0:
                        yi1Var.finishFragment();
                        return;
                    default:
                        yi1Var.A0();
                        return;
                }
            }
        });
        alertDialog$Builder.j(qf6.M0(2131754201, null), new nd(this) {
            public final yi1 b;

            {
                this.b = this;
            }

            @Override
            public final void n(qd qdVar2, int i) {
                byte b = r2;
                yi1 yi1Var = this.b;
                switch (b) {
                    case 0:
                        yi1Var.finishFragment();
                        return;
                    default:
                        yi1Var.A0();
                        return;
                }
            }
        });
        showDialog(qdVar);
        uub.X((TextView) qdVar.c(-2), wtb.q7, getResourceProvider());
    }

    @Override
    public View createView(Context context) {
        r7 d;
        float f;
        ah7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
        if (M0 != null) {
            int F = oe2.F(M0);
            this.f = F;
            this.e = F;
            long G = oe2.G(M0);
            this.n = G;
            this.h = G;
            int I = oe2.I(M0);
            this.s = I;
            this.r = I;
            long J = oe2.J(M0);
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
            String h = rg2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.H = this.F;
            }
        }
        r8 r8Var = new r8(this, (byte) 21);
        bra braVar = this.simpleActionBar;
        if (braVar != null) {
            braVar.setBackButtonImage(2131231246);
            this.simpleActionBar.setTitle(qf6.M0(2131752393, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(r8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231246);
            this.actionBar.setTitle(qf6.M0(2131752393, null));
            this.actionBar.setActionBarMenuOnItemClick(r8Var);
        }
        l79 l79Var = new l79(2131624237, pl.M(28.0f), pl.M(28.0f), true, null);
        this.L = l79Var;
        l79Var.h = true;
        if (!this.K) {
            l79Var.L(0);
            this.L.I(0);
        } else {
            l79Var.I(35);
            this.L.L(36);
        }
        this.L.a0 = true;
        int v0 = wtb.v0(wtb.J9, this.resourceProvider);
        this.L.M(v0, "Sunny");
        this.L.M(v0, "Path 6");
        this.L.M(v0, "Path");
        this.L.M(v0, "Path 5");
        bra braVar2 = this.simpleActionBar;
        if (braVar2 != null) {
            hra C = braVar2.C();
            l79 l79Var2 = this.L;
            C.getClass();
            d = C.b(1, 0, null, l79Var2, pl.M(48.0f), null);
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
            this.N.setBackgroundColor(getThemedColor(wtb.a7));
        }
        mc9 mc9Var = this.N;
        li1 li1Var = new li1(this);
        this.O = li1Var;
        mc9Var.setAdapter(li1Var);
        new n95(3);
        this.N.setLayoutManager(new w86());
        mc9 mc9Var2 = this.N;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(mc9Var2, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.N.setOnItemClickListener(new l0(this, N0, (byte) 5));
        zd3 zd3Var = new zd3();
        zd3Var.n(350L);
        zd3Var.o(k63.h);
        zd3Var.C = false;
        zd3Var.m = false;
        this.N.setItemAnimator(zd3Var);
        b61 b61Var = new b61(this.resourceProvider, context, true);
        b61Var.setRoundRadius(24);
        this.Q = b61Var;
        b61Var.i(qf6.M0(2131754203, null), false, true);
        this.Q.setOnClickListener(new s91(this, (byte) 7));
        e1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P = frameLayout2;
        if (this.d) {
            uub.h(wtb.a7, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().d(this.P));
        }
        this.P.addView(this.Q, sye.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.P, sye.e(-1, 68, 80));
        setBulletinDelegate(new ty(this, (byte) 5));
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
            li1 li1Var = this.O;
            if (li1Var != null) {
                li1Var.f();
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
                getMessagesController().G0().a(j, new ci1(this, (byte) 2));
            }
        } else if (i == es7.y1 && j == ((Long) objArr[0]).longValue()) {
            so5 so5Var = this.parentLayout;
            if (so5Var != null && so5Var.getLastFragment() == this) {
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
                no2 no2Var = new no2(2131231983, 0);
                no2Var.n = 1;
                this.J.setSpan(no2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.J).append((CharSequence) qf6.G(Z0, "BoostLevelRequired", new Object[0]));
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
                themedColor = getThemedColor(wtb.A8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(wtb.v8);
            }
            aVar2.L(i, false);
            this.actionBar.K(getThemedColor(wtb.t8), false);
        }
        if (!z) {
            this.O.f();
            pl.e0(this.N, new zm0(this));
            if (this.d) {
                this.P.setBackgroundColor(getThemedColor(wtb.a7));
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
        u87 messageObject;
        View C0 = C0(this.T);
        View C02 = C0(this.U ? 1 : 0);
        View C03 = C0(this.V);
        View C04 = C0(this.X);
        if (C0 instanceof pwb) {
            pwb pwbVar = (pwb) C0;
            md2[] cells = pwbVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                md2 md2Var = cells[i];
                if (md2Var != null && (messageObject = md2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = tr8.e(this.I, this.currentAccount, this.G, this.K);
            this.I = e;
            pwbVar.setOverrideBackground(e);
        }
        if (C02 instanceof d98) {
            ((d98) C02).a(this.f, z);
        } else if (C02 instanceof pi1) {
            ((pi1) C02).a(this.f, z);
        }
        if (C03 instanceof mi1) {
            mi1 mi1Var = (mi1) C03;
            mi1Var.a(this.currentAccount, this.f, true);
            mi1Var.c(this.n, false, z);
        }
        if (C04 instanceof wi1) {
            wi1 wi1Var = (wi1) C04;
            String h = rg2.h(this.G);
            if (h == null && this.G == null && this.H != null) {
                h = "❌";
            }
            wi1Var.a(h, z);
            wi1Var.setGalleryWallpaper(this.H);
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
        if (C0 instanceof ri1) {
            TLRPC.EmojiStatus emojiStatus = this.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                ri1 ri1Var = (ri1) C0;
                qi1 qi1Var = ri1Var.b;
                qg7 a = qg7.a(emojiStatus);
                qi1Var.c(a, true);
                ri1Var.a.c(a, true);
                qi1Var.d(((TLRPC.TL_emojiStatusCollectible) this.E).pattern_document_id, true, true);
            } else {
                ri1 ri1Var2 = (ri1) C0;
                qi1 qi1Var2 = ri1Var2.b;
                int i = this.s;
                qi1Var2.b(i, true);
                ri1Var2.a.b(ri1Var2.h.currentAccount, i, true);
                qi1Var2.d(this.x, false, true);
            }
            ri1 ri1Var3 = (ri1) C0;
            qi1 qi1Var3 = ri1Var3.b;
            qi1Var3.e(vh3.f(this.E), false, true);
            qi1Var3.a(this.f);
            ri1Var3.updateColors();
        }
        if (C02 instanceof d98) {
            ((d98) C02).a(this.s, true);
        } else if (C02 instanceof pi1) {
            ((pi1) C02).a(this.f, true);
        }
        if (C03 instanceof mi1) {
            mi1 mi1Var = (mi1) C03;
            mi1Var.a(this.currentAccount, this.s, false);
            mi1Var.c(this.x, false, true);
        }
        if (C04 instanceof mi1) {
            TLRPC.EmojiStatus emojiStatus2 = this.E;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((mi1) C04).b(qg7.a(emojiStatus2));
            } else {
                ((mi1) C04).a(this.currentAccount, this.s, false);
            }
            ((mi1) C04).c(vh3.f(this.E), vh3.A(this.E), true);
        }
        boolean z = C05 instanceof mi1;
        long j = this.a;
        if (z) {
            mi1 mi1Var2 = (mi1) C05;
            mi1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                mi1Var2.c(H0(stickerSet2), false, false);
            } else {
                mi1Var2.c(0L, false, false);
            }
        }
        if (C06 instanceof mi1) {
            TLRPC.ChatFull N02 = getMessagesController().N0(-j);
            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                ((mi1) C06).d(G0(stickerSet));
            } else {
                ((mi1) C06).c(0L, false, false);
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
        li1 li1Var;
        li1 li1Var2;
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
            if (i >= 0 && (li1Var2 = this.O) != null) {
                li1Var2.s(i);
                this.O.g(this.d0);
            }
        } else {
            if (this.f0 >= 0) {
                z = true;
            }
            this.S = 11;
            this.f0 = 10;
            if (!z && (li1Var = this.O) != null) {
                li1Var.i(10);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yi1.k1():void");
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
            int M = pl.M(68.0f) + i4;
            ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.P.setLayoutParams(layoutParams);
            }
            if (this.P.getPaddingLeft() != i || this.P.getPaddingRight() != i3 || this.P.getPaddingBottom() != i4) {
                this.P.setPadding(i, 0, i3, i4);
            }
            dh0.i(this.N, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), pl.M(68.0f));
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
        gu5 gu5Var = this.mSystemInsets;
        onInsets(gu5Var.a, gu5Var.b, gu5Var.c, gu5Var.d);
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
            themedColor = getThemedColor(wtb.A8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(wtb.v8);
        }
        aVar2.L(i, false);
    }

    public void z0() {
        y0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(wtb.s8));
        }
        mc9 mc9Var = this.N;
        if (mc9Var != null && this.d) {
            mc9Var.setBackgroundColor(getThemedColor(wtb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(wtb.a7));
        }
    }

    public void a1(int i) {
    }
}
