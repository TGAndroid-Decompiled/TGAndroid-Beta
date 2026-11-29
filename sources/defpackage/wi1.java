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
public class wi1 extends e implements kp7 {
    public TLRPC.EmojiStatus E;
    public TLRPC.WallPaper F;
    public TLRPC.WallPaper G;
    public TLRPC.WallPaper H;
    public Drawable I;
    public SpannableStringBuilder J;
    public boolean K;
    public q49 L;
    public r7 M;
    public u99 N;
    public ji1 O;
    public FrameLayout P;
    public c61 Q;
    public fi1 R;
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
    public gi1 n0;
    public float o0;
    public ValueAnimator p0;
    public boolean q0;
    public int r;
    public wqb r0;
    public int s;
    public final SparseIntArray s0;
    public final s57 t0;
    public final s57 u0;
    public final s57 v0;
    public long w;
    public final s57 w0;
    public long x;
    public final Drawable x0;
    public TLRPC.EmojiStatus y;
    public final Drawable y0;
    public final Paint z0;

    public wi1(long j) {
        super(null);
        boolean o = brb.I.o();
        this.K = o;
        this.S = 0;
        this.q0 = o;
        this.s0 = new SparseIntArray();
        Paint paint = new Paint(1);
        this.z0 = paint;
        paint.setStrokeWidth(1.0f);
        paint.setColor(brb.v0(brb.d7, this.resourceProvider));
        this.x0 = a.b.getDrawable(2131232097).mutate();
        this.y0 = a.b.getDrawable(2131232183).mutate();
        this.a = j;
        TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
        if (N0 != null) {
            this.b = N0.level;
        }
        ye7.t1(this.currentAccount).H0().a(j, new y0(this, N0, (byte) 15));
        this.resourceProvider = new vi1(this);
        this.t0 = new s57(0, false, false, this.resourceProvider);
        this.u0 = new s57(0, false, true, this.resourceProvider);
        this.v0 = new s57(0, true, false, this.resourceProvider);
        this.w0 = new s57(0, true, true, this.resourceProvider);
    }

    public static void f1(View view) {
        if (view instanceof ki1) {
            ((ki1) view).updateColors();
        } else if (view instanceof tnb) {
            ((tnb) view).updateColors();
        } else if (view instanceof ni1) {
            ((ni1) view).updateColors();
        } else if (view instanceof ui1) {
            ((ui1) view).updateColors();
        }
    }

    public final void A0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi1.A0():void");
    }

    public void B0() {
        u99 u99Var = new u99(getParentActivity(), this.resourceProvider);
        this.N = u99Var;
        u99Var.setSections(false);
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
        return getMessagesController().m4.o2.f();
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
        return 2131752352;
    }

    public int J0() {
        return getMessagesController().m4.f2.f();
    }

    public int K0() {
        return 2131752353;
    }

    public int L0() {
        return 0;
    }

    public int M0() {
        return 3;
    }

    public int N0() {
        return getMessagesController().m4.e2.f();
    }

    public int O0() {
        return 2131752258;
    }

    public int P0() {
        return 0;
    }

    public int Q0() {
        return 0;
    }

    public int R0() {
        return 2131752196;
    }

    public int S0() {
        return getMessagesController().m4.n2.f();
    }

    public int T0() {
        return 2131752197;
    }

    public final boolean U0() {
        if (this.e == this.f && this.h == this.n && this.r == this.s && this.w == this.x && fh3.a(this.y, this.E) && gg2.t(this.F, this.G)) {
            return false;
        }
        return true;
    }

    public boolean V0() {
        return false;
    }

    public final void W0(org.telegram.tgnet.TLRPC.ChatFull r23, android.view.View r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi1.W0(org.telegram.tgnet.TLRPC$ChatFull, android.view.View, int):void");
    }

    public final void X0(defpackage.wh1 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi1.X0(wh1):void");
    }

    public final void Y0() {
        wqb wqbVar = this.resourceProvider;
        if (wqbVar instanceof vi1) {
            wi1 wi1Var = ((vi1) wqbVar).a;
            wi1Var.K = !wi1Var.K;
            wi1Var.k1();
            wi1Var.g1(false);
        } else {
            this.K = !this.K;
            k1();
        }
        b1(this.K, true);
        g1(false);
        brb.Em++;
    }

    public final int Z0() {
        oe7 d;
        oe7 oe7Var = null;
        int i = 0;
        if (this.e != this.f) {
            pe7 pe7Var = getMessagesController().F3;
            if (pe7Var == null) {
                d = null;
            } else {
                d = pe7Var.d(this.f);
            }
            if (d != null) {
                i = Math.max(0, d.l(this.d));
            }
        }
        if (this.h != this.n) {
            i = Math.max(i, getMessagesController().m4.d2.f());
        }
        if (this.r != this.s) {
            pe7 pe7Var2 = getMessagesController().G3;
            if (pe7Var2 != null) {
                oe7Var = pe7Var2.d(this.s);
            }
            if (oe7Var != null) {
                i = Math.max(i, oe7Var.l(this.d));
            }
        }
        if (this.w != this.x) {
            i = Math.max(i, N0());
        }
        if (!fh3.a(this.y, this.E)) {
            i = Math.max(i, J0());
        }
        if (!gg2.t(this.F, this.G)) {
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
                q49 q49Var = this.L;
                if (z) {
                    i2 = q49Var.e[0];
                }
                q49Var.K(i2);
                q49 q49Var2 = this.L;
                if (q49Var2 != null) {
                    q49Var2.start();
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
        String M0 = nd6.M0(2131752368, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131752367, null);
        alertDialog$Builder.g(nd6.M0(2131751302, null), new fe(this) {
            public final wi1 b;

            {
                this.b = this;
            }

            @Override
            public final void v(ie ieVar2, int i) {
                byte b = r2;
                wi1 wi1Var = this.b;
                switch (b) {
                    case 0:
                        wi1Var.finishFragment();
                        return;
                    default:
                        wi1Var.A0();
                        return;
                }
            }
        });
        alertDialog$Builder.j(nd6.M0(2131754177, null), new fe(this) {
            public final wi1 b;

            {
                this.b = this;
            }

            @Override
            public final void v(ie ieVar2, int i) {
                byte b = r2;
                wi1 wi1Var = this.b;
                switch (b) {
                    case 0:
                        wi1Var.finishFragment();
                        return;
                    default:
                        wi1Var.A0();
                        return;
                }
            }
        });
        showDialog(ieVar);
        asb.X((TextView) ieVar.c(-2), brb.q7, getResourceProvider());
    }

    @Override
    public View createView(Context context) {
        r7 d;
        float f;
        ye7 messagesController = getMessagesController();
        long j = -this.a;
        TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
        if (N0 != null) {
            int F = de2.F(N0);
            this.f = F;
            this.e = F;
            long G = de2.G(N0);
            this.n = G;
            this.h = G;
            int I = de2.I(N0);
            this.s = I;
            this.r = I;
            long J = de2.J(N0);
            this.x = J;
            this.w = J;
            TLRPC.EmojiStatus emojiStatus = N0.emoji_status;
            this.E = emojiStatus;
            this.y = emojiStatus;
        }
        TLRPC.ChatFull O0 = getMessagesController().O0(j);
        if (O0 != null) {
            TLRPC.WallPaper wallPaper = O0.wallpaper;
            this.G = wallPaper;
            this.F = wallPaper;
            String h = gg2.h(wallPaper);
            if (h != null && h.length() == 0) {
                this.H = this.F;
            }
        }
        r8 r8Var = new r8(this, (byte) 21);
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null) {
            eoaVar.setBackButtonImage(2131231244);
            this.simpleActionBar.setTitle(nd6.M0(2131752369, null));
            this.simpleActionBar.setActionBarMenuOnItemClick(r8Var);
        } else {
            this.actionBar.setBackButtonImage(2131231244);
            this.actionBar.setTitle(nd6.M0(2131752369, null));
            this.actionBar.setActionBarMenuOnItemClick(r8Var);
        }
        q49 q49Var = new q49(2131624235, hm.L(28.0f), hm.L(28.0f), true, null);
        this.L = q49Var;
        q49Var.h = true;
        if (!this.K) {
            q49Var.K(0);
            this.L.H(0);
        } else {
            q49Var.H(35);
            this.L.K(36);
        }
        this.L.a0 = true;
        int v0 = brb.v0(brb.J9, this.resourceProvider);
        this.L.L(v0, "Sunny");
        this.L.L(v0, "Path 6");
        this.L.L(v0, "Path");
        this.L.L(v0, "Path 5");
        eoa eoaVar2 = this.simpleActionBar;
        if (eoaVar2 != null) {
            loa v = eoaVar2.v();
            q49 q49Var2 = this.L;
            v.getClass();
            d = v.b(1, 0, null, q49Var2, hm.L(48.0f), null);
        } else {
            d = this.actionBar.u().d(1, this.L);
        }
        this.M = d;
        FrameLayout frameLayout = new FrameLayout(context);
        j1();
        B0();
        if (!this.d) {
            setHasOwnBackground(true);
            this.N.setSectionsDrawBackground(true);
        } else {
            this.N.setBackgroundColor(getThemedColor(brb.a7));
        }
        u99 u99Var = this.N;
        ji1 ji1Var = new ji1(this);
        this.O = ji1Var;
        u99Var.setAdapter(ji1Var);
        new m75(3);
        this.N.setLayoutManager(new v66());
        u99 u99Var2 = this.N;
        if (this.d) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        frameLayout.addView(u99Var2, dve.d(-1, -1.0f, 119, 0.0f, 0.0f, 0.0f, f));
        this.N.setOnItemClickListener(new l0(this, O0, (byte) 5));
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        this.N.setItemAnimator(hd3Var);
        c61 c61Var = new c61(this.resourceProvider, context, true);
        c61Var.setRoundRadius(24);
        this.Q = c61Var;
        c61Var.i(nd6.M0(2131754179, null), false, true);
        this.Q.setOnClickListener(new l81(this, (byte) 8));
        e1(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P = frameLayout2;
        if (this.d) {
            asb.h(brb.a7, getResourceProvider(), frameLayout2);
        } else {
            frameLayout2.setBackground(getBaseSimpleGlass().b(this.P));
        }
        this.P.addView(this.Q, dve.d(-1, 48.0f, 80, 10.0f, 10.0f, 10.0f, 10.0f));
        frameLayout.addView(this.P, dve.e(-1, 68, 80));
        setBulletinDelegate(new s20(this, (byte) 4));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d1(TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus) {
        if (tL_premium_boostsStatus != null) {
            TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-this.a));
            this.c = tL_premium_boostsStatus;
            int i = tL_premium_boostsStatus.level;
            this.b = i;
            if (N0 != null) {
                N0.level = i;
            }
            ji1 ji1Var = this.O;
            if (ji1Var != null) {
                ji1Var.f();
            }
            e1(true);
        }
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.q3;
        long j = this.a;
        if (i == i3) {
            if (j == ((Long) objArr[2]).longValue()) {
                d1((TL_stories.TL_premium_boostsStatus) objArr[0]);
            }
        } else if (i == op7.W2) {
            if (!((Boolean) objArr[1]).booleanValue()) {
                getMessagesController().H0().a(j, new ai1(this, (byte) 2));
            }
        } else if (i == op7.y1 && j == ((Long) objArr[0]).longValue()) {
            qm5 qm5Var = this.parentLayout;
            if (qm5Var != null && qm5Var.getLastFragment() == this) {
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
                do2 do2Var = new do2(2131231981, 0);
                do2Var.n = 1;
                this.J.setSpan(do2Var, 0, 1, 33);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) this.J).append((CharSequence) nd6.G(Z0, "BoostLevelRequired", new Object[0]));
            this.Q.g(spannableStringBuilder, z);
        }
    }

    public void g1(boolean z) {
        int themedColor;
        eoa eoaVar = this.simpleActionBar;
        if (eoaVar != null) {
            eoaVar.updateColors();
        } else {
            org.telegram.ui.ActionBar.a aVar = this.actionBar;
            int i = -1;
            if (this.d && this.s != -1) {
                themedColor = -1;
            } else {
                themedColor = getThemedColor(brb.A8);
            }
            aVar.setTitleColor(themedColor);
            org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
            if (!this.d || this.s == -1) {
                i = getThemedColor(brb.v8);
            }
            aVar2.I(i, false);
            this.actionBar.H(getThemedColor(brb.t8), false);
        }
        if (!z) {
            this.O.f();
            hm.d0(this.N, new bn0(this));
            if (this.d) {
                this.P.setBackgroundColor(getThemedColor(brb.a7));
            }
            this.Q.updateColors();
            setNavigationBarColor(getNavigationBarColor());
        }
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        if (!this.d) {
            return this.N;
        }
        return null;
    }

    public final void h1(boolean z) {
        s67 messageObject;
        View C0 = C0(this.T);
        View C02 = C0(this.U ? 1 : 0);
        View C03 = C0(this.V);
        View C04 = C0(this.X);
        if (C0 instanceof vtb) {
            vtb vtbVar = (vtb) C0;
            bd2[] cells = vtbVar.getCells();
            for (int i = 0; i < cells.length; i++) {
                bd2 bd2Var = cells[i];
                if (bd2Var != null && (messageObject = bd2Var.getMessageObject()) != null) {
                    messageObject.e1 = this.f;
                    messageObject.f1 = this.n;
                    cells[i].setAvatar(messageObject);
                    cells[i].invalidate();
                }
            }
            Drawable e = ap8.e(this.I, this.currentAccount, this.G, this.K);
            this.I = e;
            vtbVar.setOverrideBackground(e);
        }
        if (C02 instanceof l68) {
            ((l68) C02).a(this.f, z);
        } else if (C02 instanceof ni1) {
            ((ni1) C02).a(this.f, z);
        }
        if (C03 instanceof ki1) {
            ki1 ki1Var = (ki1) C03;
            ki1Var.a(this.currentAccount, this.f, true);
            ki1Var.c(this.n, false, z);
        }
        if (C04 instanceof ui1) {
            ui1 ui1Var = (ui1) C04;
            String h = gg2.h(this.G);
            if (h == null && this.G == null && this.H != null) {
                h = "❌";
            }
            ui1Var.a(h, z);
            ui1Var.setGalleryWallpaper(this.H);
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
        if (C0 instanceof pi1) {
            TLRPC.EmojiStatus emojiStatus = this.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                pi1 pi1Var = (pi1) C0;
                oi1 oi1Var = pi1Var.b;
                oe7 a = oe7.a(emojiStatus);
                oi1Var.c(a, true);
                pi1Var.a.c(a, true);
                oi1Var.d(((TLRPC.TL_emojiStatusCollectible) this.E).pattern_document_id, true, true);
            } else {
                pi1 pi1Var2 = (pi1) C0;
                oi1 oi1Var2 = pi1Var2.b;
                int i = this.s;
                oi1Var2.b(i, true);
                pi1Var2.a.b(pi1Var2.h.currentAccount, i, true);
                oi1Var2.d(this.x, false, true);
            }
            pi1 pi1Var3 = (pi1) C0;
            oi1 oi1Var3 = pi1Var3.b;
            oi1Var3.e(fh3.f(this.E), false, true);
            oi1Var3.a(this.f);
            pi1Var3.updateColors();
        }
        if (C02 instanceof l68) {
            ((l68) C02).a(this.s, true);
        } else if (C02 instanceof ni1) {
            ((ni1) C02).a(this.f, true);
        }
        if (C03 instanceof ki1) {
            ki1 ki1Var = (ki1) C03;
            ki1Var.a(this.currentAccount, this.s, false);
            ki1Var.c(this.x, false, true);
        }
        if (C04 instanceof ki1) {
            TLRPC.EmojiStatus emojiStatus2 = this.E;
            if (emojiStatus2 instanceof TLRPC.TL_emojiStatusCollectible) {
                ((ki1) C04).b(oe7.a(emojiStatus2));
            } else {
                ((ki1) C04).a(this.currentAccount, this.s, false);
            }
            ((ki1) C04).c(fh3.f(this.E), fh3.A(this.E), true);
        }
        boolean z = C05 instanceof ki1;
        long j = this.a;
        if (z) {
            ki1 ki1Var2 = (ki1) C05;
            ki1Var2.a(this.currentAccount, this.s, false);
            TLRPC.ChatFull O0 = getMessagesController().O0(-j);
            if (O0 != null && (stickerSet2 = O0.emojiset) != null) {
                ki1Var2.c(H0(stickerSet2), false, false);
            } else {
                ki1Var2.c(0L, false, false);
            }
        }
        if (C06 instanceof ki1) {
            TLRPC.ChatFull O02 = getMessagesController().O0(-j);
            if (O02 != null && (stickerSet = O02.stickerset) != null) {
                ((ki1) C06).d(G0(stickerSet));
            } else {
                ((ki1) C06).c(0L, false, false);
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
        ji1 ji1Var;
        ji1 ji1Var2;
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
            if (i >= 0 && (ji1Var2 = this.O) != null) {
                ji1Var2.s(i);
                this.O.g(this.d0);
            }
        } else {
            if (this.f0 >= 0) {
                z = true;
            }
            this.S = 11;
            this.f0 = 10;
            if (!z && (ji1Var = this.O) != null) {
                ji1Var.i(10);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi1.k1():void");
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
        getNotificationCenter().b(this, op7.W2);
        getNotificationCenter().b(this, op7.q3);
        getNotificationCenter().b(this, op7.y1);
        return super.onFragmentCreate();
    }

    @Override
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, op7.W2);
        getNotificationCenter().n(this, op7.q3);
        getNotificationCenter().n(this, op7.y1);
    }

    @Override
    public final void onInsets(int i, int i2, int i3, int i4) {
        if (!this.d && this.P != null) {
            int L = hm.L(68.0f) + i4;
            ViewGroup.LayoutParams layoutParams = this.P.getLayoutParams();
            if (layoutParams.height != L) {
                layoutParams.height = L;
                this.P.setLayoutParams(layoutParams);
            }
            if (this.P.getPaddingLeft() != i || this.P.getPaddingRight() != i3 || this.P.getPaddingBottom() != i4) {
                this.P.setPadding(i, 0, i3, i4);
            }
            fh0.g(this.N, i2, i4, org.telegram.ui.ActionBar.a.getCurrentActionBarHeight(), hm.L(68.0f));
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        super.onThemeColorsChanged();
        try {
            z0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void onViewCreated(View view) {
        super.onViewCreated(view);
        gs5 gs5Var = this.mSystemInsets;
        onInsets(gs5Var.a, gs5Var.b, gs5Var.c, gs5Var.d);
    }

    @Override
    public final void setResourceProvider(wqb wqbVar) {
        this.r0 = wqbVar;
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
            themedColor = getThemedColor(brb.A8);
        }
        aVar.setTitleColor(themedColor);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        if (!this.d || this.s == -1) {
            i = getThemedColor(brb.v8);
        }
        aVar2.I(i, false);
    }

    public void z0() {
        y0();
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setBackgroundColor(getThemedColor(brb.s8));
        }
        u99 u99Var = this.N;
        if (u99Var != null && this.d) {
            u99Var.setBackgroundColor(getThemedColor(brb.a7));
        }
        FrameLayout frameLayout = this.P;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(getThemedColor(brb.a7));
        }
    }

    public void a1(int i) {
    }
}
