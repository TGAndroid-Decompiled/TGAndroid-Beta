package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.UndoView;
public final class wh2 extends e implements ut7 {
    public int A0;
    public long A1;
    public int B0;
    public boolean B1;
    public int C0;
    public wn4 C1;
    public int D0;
    public RadialProgressView D1;
    public TLRPC.TL_chatBannedRights E;
    public int E0;
    public int E1;
    public final ArrayList F;
    public int F0;
    public int F1;
    public final ArrayList G;
    public int G0;
    public final ArrayList H;
    public int H0;
    public boolean I;
    public boolean I0;
    public boolean J;
    public int J0;
    public final qm6 K;
    public int K0;
    public final qm6 L;
    public int L0;
    public final qm6 M;
    public int M0;
    public long N;
    public int N0;
    public final int O;
    public int O0;
    public final boolean P;
    public int P0;
    public boolean Q;
    public int Q0;
    public boolean R;
    public int R0;
    public int S;
    public int S0;
    public int T;
    public int T0;
    public int U;
    public int U0;
    public int V;
    public int V0;
    public int W;
    public int W0;
    public int X;
    public int X0;
    public int Y;
    public int Y0;
    public int Z;
    public int Z0;
    public sh2 a;
    public int a0;
    public int a1;
    public pab b;
    public int b0;
    public int b1;
    public xu c;
    public int c0;
    public int c1;
    public jh2 d;
    public int d0;
    public int d1;
    public vh2 e;
    public int e0;
    public final int e1;
    public hta f;
    public int f0;
    public int f1;
    public int g0;
    public int g1;
    public UndoView h;
    public int h0;
    public int h1;
    public int i0;
    public int i1;
    public int j0;
    public int j1;
    public int k0;
    public int k1;
    public int l0;
    public boolean l1;
    public int m0;
    public ph2 m1;
    public TLRPC.Chat n;
    public int n0;
    public final boolean n1;
    public int o0;
    public boolean o1;
    public int p0;
    public int p1;
    public int q0;
    public int q1;
    public TLRPC.ChatFull r;
    public int r0;
    public boolean r1;
    public final boolean s;
    public int s0;
    public int s1;
    public int t0;
    public final boolean t1;
    public int u0;
    public final boolean u1;
    public int v0;
    public boolean v1;
    public final boolean w;
    public boolean w0;
    public boolean w1;
    public final boolean x;
    public int x0;
    public boolean x1;
    public final String y;
    public int y0;
    public boolean y1;
    public int z0;
    public long z1;

    public wh2(Bundle bundle) {
        super(bundle);
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.E = new TLRPC.TL_chatBannedRights();
        this.F = new ArrayList();
        this.G = new ArrayList();
        this.H = new ArrayList();
        this.K = new qm6();
        this.L = new qm6();
        this.M = new qm6();
        this.z1 = 10L;
        this.A1 = 10L;
        this.N = this.arguments.getLong("chat_id");
        this.O = this.arguments.getInt("type");
        this.P = this.arguments.getBoolean("transfer");
        this.n1 = this.arguments.getBoolean("open_search");
        this.e1 = this.arguments.getInt("selectType");
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.N));
        this.n = M0;
        boolean z = false;
        if (M0 != null && (tL_chatBannedRights = M0.default_banned_rights) != null) {
            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.E;
            tL_chatBannedRights2.view_messages = tL_chatBannedRights.view_messages;
            tL_chatBannedRights2.send_stickers = tL_chatBannedRights.send_stickers;
            boolean z2 = tL_chatBannedRights.send_media;
            tL_chatBannedRights2.send_media = z2;
            tL_chatBannedRights2.embed_links = tL_chatBannedRights.embed_links;
            tL_chatBannedRights2.send_messages = tL_chatBannedRights.send_messages;
            tL_chatBannedRights2.send_games = tL_chatBannedRights.send_games;
            tL_chatBannedRights2.send_inline = tL_chatBannedRights.send_inline;
            tL_chatBannedRights2.send_gifs = tL_chatBannedRights.send_gifs;
            tL_chatBannedRights2.pin_messages = tL_chatBannedRights.pin_messages;
            tL_chatBannedRights2.edit_rank = tL_chatBannedRights.edit_rank;
            tL_chatBannedRights2.send_reactions = tL_chatBannedRights.send_reactions;
            tL_chatBannedRights2.send_polls = tL_chatBannedRights.send_polls;
            tL_chatBannedRights2.invite_users = tL_chatBannedRights.invite_users;
            tL_chatBannedRights2.manage_topics = tL_chatBannedRights.manage_topics;
            tL_chatBannedRights2.change_info = tL_chatBannedRights.change_info;
            tL_chatBannedRights2.manage_linked_peers = tL_chatBannedRights.manage_linked_peers;
            boolean z3 = tL_chatBannedRights.send_photos;
            tL_chatBannedRights2.send_photos = z3;
            boolean z4 = tL_chatBannedRights.send_videos;
            tL_chatBannedRights2.send_videos = z4;
            boolean z5 = tL_chatBannedRights.send_roundvideos;
            tL_chatBannedRights2.send_roundvideos = z5;
            boolean z6 = tL_chatBannedRights.send_audios;
            tL_chatBannedRights2.send_audios = z6;
            boolean z7 = tL_chatBannedRights.send_voices;
            tL_chatBannedRights2.send_voices = z7;
            boolean z8 = tL_chatBannedRights.send_docs;
            tL_chatBannedRights2.send_docs = z8;
            tL_chatBannedRights2.send_plain = tL_chatBannedRights.send_plain;
            if (!z2 && z8 && z7 && z6 && z5 && z4 && z3) {
                tL_chatBannedRights2.send_photos = false;
                tL_chatBannedRights2.send_videos = false;
                tL_chatBannedRights2.send_roundvideos = false;
                tL_chatBannedRights2.send_audios = false;
                tL_chatBannedRights2.send_voices = false;
                tL_chatBannedRights2.send_docs = false;
            }
        }
        this.y = se2.D(this.E);
        boolean Y = se2.Y(this.n);
        this.w = Y;
        if (se2.T(this.n) && !this.n.megagroup && !Y) {
            z = true;
        }
        this.s = z;
        this.x = se2.c0(this.n);
        TLRPC.Chat chat = this.n;
        if (chat != null) {
            boolean z9 = chat.signatures;
            this.v1 = z9;
            this.t1 = z9;
            boolean z10 = chat.signature_profiles;
            this.w1 = z10;
            this.u1 = z10;
        }
    }

    public static int k0(TLObject tLObject) {
        if (!(tLObject instanceof TLRPC.TL_channelParticipantCreator) && !(tLObject instanceof TLRPC.TL_channelParticipantSelf)) {
            if (!(tLObject instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject instanceof TLRPC.TL_channelParticipant)) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public static int n0(int i) {
        if (i == 1) {
            return 5;
        }
        if (i == 2) {
            return 10;
        }
        if (i == 3) {
            return 30;
        }
        if (i == 4) {
            return 60;
        }
        if (i == 5) {
            return 300;
        }
        if (i == 6) {
            return 900;
        }
        if (i == 7) {
            return 3600;
        }
        return 0;
    }

    public static int o0(TLRPC.TL_chatBannedRights tL_chatBannedRights) {
        int i = !tL_chatBannedRights.send_photos ? 1 : 0;
        if (!tL_chatBannedRights.send_videos) {
            i++;
        }
        if (!tL_chatBannedRights.send_stickers) {
            i++;
        }
        if (!tL_chatBannedRights.send_audios) {
            i++;
        }
        if (!tL_chatBannedRights.send_docs) {
            i++;
        }
        if (!tL_chatBannedRights.send_voices) {
            i++;
        }
        if (!tL_chatBannedRights.send_roundvideos) {
            i++;
        }
        if (!tL_chatBannedRights.embed_links && !tL_chatBannedRights.send_plain) {
            i++;
        }
        if (!tL_chatBannedRights.send_polls) {
            i++;
        }
        if (!tL_chatBannedRights.send_reactions) {
            return i + 1;
        }
        return i;
    }

    public final qh2 A0() {
        qh2 qh2Var = new qh2(this);
        qh2Var.a = this.d1;
        qh2Var.h = this.X0;
        qh2Var.i = this.Y0;
        qh2Var.k.clear();
        qh2Var.k.addAll(this.G);
        qh2Var.g = this.V0;
        qh2Var.f = this.U0;
        qh2Var.l.clear();
        qh2Var.l.addAll(this.H);
        qh2Var.d = this.E0;
        qh2Var.e = this.F0;
        qh2Var.j.clear();
        qh2Var.j.addAll(this.F);
        qh2Var.e(qh2Var.b);
        return qh2Var;
    }

    public final void B0(TLRPC.ChatFull chatFull) {
        boolean z;
        long j;
        this.r = chatFull;
        if (chatFull != null) {
            int l0 = l0();
            this.q1 = l0;
            this.p1 = l0;
            int i = this.r.boosts_unrestrict;
            boolean z2 = false;
            if (i > 0) {
                z = true;
            } else {
                z = false;
            }
            this.r1 = z;
            this.s1 = i;
            TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.N));
            if (M0 == null) {
                j = 0;
            } else {
                j = M0.send_paid_messages_stars;
            }
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i2 > 0) {
                z2 = true;
            }
            this.y1 = z2;
            this.x1 = z2;
            if (i2 <= 0) {
                j = 10;
            }
            long k = Utilities.k(j, getMessagesController().n4.S1.f(), 1L);
            this.A1 = k;
            this.z1 = k;
        }
    }

    public final void C0(int i) {
        if (!this.isPaused && this.B1) {
            if (this.c.getAdapter() != this.a || !this.R) {
                wn4 wn4Var = null;
                for (int i2 = 0; i2 < this.c.getChildCount(); i2++) {
                    View childAt = this.c.getChildAt(i2);
                    if (childAt instanceof wn4) {
                        wn4Var = childAt;
                    }
                }
                if (wn4Var != null) {
                    this.c.removeView(wn4Var);
                    i--;
                }
                this.c.getViewTreeObserver().addOnPreDrawListener(new e52(this, wn4Var, i, (byte) 1));
            }
        }
    }

    public final void D0(qh2 qh2Var) {
        View view;
        if (this.a == null) {
            F0();
            return;
        }
        F0();
        qh2Var.e(qh2Var.c);
        p48.a(qh2Var, true).c(this.a);
        xu xuVar = this.c;
        if (xuVar != null && this.d != null && xuVar.getChildCount() > 0) {
            int i = 0;
            int i2 = -1;
            while (true) {
                if (i < this.c.getChildCount()) {
                    i2 = RecyclerView.S(this.c.getChildAt(i));
                    if (i2 != -1) {
                        view = this.c.getChildAt(i);
                        break;
                    }
                    i++;
                } else {
                    view = null;
                    break;
                }
            }
            if (view != null) {
                this.d.g1(i2, view.getTop() - this.c.getPaddingTop());
            }
        }
    }

    public final void E0(TLRPC.ChannelParticipant channelParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights) {
        qm6 qm6Var;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                qm6Var = this.M;
            } else if (i == 1) {
                qm6Var = this.L;
            } else {
                qm6Var = this.K;
            }
            TLObject tLObject = (TLObject) qm6Var.f(k97.C1(channelParticipant.peer));
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) tLObject;
                channelParticipant2.admin_rights = tL_chatAdminRights;
                channelParticipant2.banned_rights = tL_chatBannedRights;
                channelParticipant = channelParticipant2;
            }
        }
    }

    public final void F0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh2.F0():void");
    }

    public final void G0() {
        int attachedScrapChildCount;
        View P;
        try {
            if (this.c != null) {
                int x0 = svb.x0(null, svb.y6, false);
                int x02 = svb.x0(null, svb.n6, false);
                if (x0 != this.E1 || x02 != this.F1) {
                    this.E1 = x0;
                    this.F1 = x02;
                    for (int i = 1; i < 4; i++) {
                        if (i == 0) {
                            attachedScrapChildCount = this.c.getChildCount();
                        } else {
                            xu xuVar = this.c;
                            if (i == 1) {
                                attachedScrapChildCount = xuVar.getHiddenChildCount();
                            } else if (i == 2) {
                                attachedScrapChildCount = xuVar.getCachedChildCount();
                            } else {
                                attachedScrapChildCount = xuVar.getAttachedScrapChildCount();
                            }
                        }
                        for (int i2 = 0; i2 < attachedScrapChildCount; i2++) {
                            if (i == 0) {
                                P = this.c.getChildAt(i2);
                            } else {
                                xu xuVar2 = this.c;
                                if (i == 1) {
                                    P = xuVar2.X(i2);
                                } else if (i == 2) {
                                    P = xuVar2.Q(i2);
                                } else {
                                    P = xuVar2.P(i2);
                                }
                            }
                            if (P instanceof co6) {
                                ((co6) P).updateColors();
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.v6));
        hashSet.add(Integer.valueOf(svb.u6));
        hashSet.add(Integer.valueOf(svb.m6));
        hashSet.add(Integer.valueOf(svb.wj));
        hashSet.add(Integer.valueOf(svb.vj));
        hashSet.add(Integer.valueOf(svb.uj));
        hashSet.add(Integer.valueOf(svb.z6));
        hashSet.add(Integer.valueOf(svb.I6));
        hashSet.add(Integer.valueOf(svb.f7));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.B6));
        hashSet.add(Integer.valueOf(svb.d7));
        hashSet.add(Integer.valueOf(svb.i6));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override
    public final boolean canBeginSlide() {
        return h0(true);
    }

    @Override
    public final View createView(Context context) {
        int i = 1;
        setHasOwnBackground(true);
        this.o1 = false;
        this.simpleActionBar.setBackButtonImage(2131231246);
        int i2 = this.e1;
        int i3 = this.O;
        if (i3 == 3) {
            this.simpleActionBar.setTitle(fg6.M0(2131752296, "ChannelPermissions"));
        } else if (i3 == 0) {
            this.simpleActionBar.setTitle(fg6.M0(2131752420, "ChannelBlacklist"));
        } else if (i3 == 1) {
            this.simpleActionBar.setTitle(fg6.M0(2131752485, null));
        } else if (i3 == 2) {
            if (i2 == 0) {
                ata ataVar = this.simpleActionBar;
                if (this.s) {
                    ataVar.setTitle(fg6.M0(2131752248, null));
                } else {
                    ataVar.setTitle(fg6.M0(2131752342, "ChannelMembers"));
                }
            } else if (i2 == 1) {
                this.simpleActionBar.setTitle(fg6.M0(2131752502, "ChannelAddAdmin"));
            } else if (i2 == 2) {
                this.simpleActionBar.setTitle(fg6.M0(2131752419, "ChannelBlockUser"));
            } else if (i2 == 3) {
                this.simpleActionBar.setTitle(fg6.M0(2131752501, "ChannelAddException"));
            }
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new t8(this, (byte) 28));
        if (i2 == 0 && i3 != 2 && i3 != 0 && i3 != 3) {
            if (i3 == 1 && se2.V(this.n) && se2.N(this.n)) {
                this.simpleActionBar.C(1, fg6.M0(2131745619, null), null, null);
            }
        } else {
            this.e = new vh2(this, context);
            hta a = this.simpleActionBar.D().a(0, 2131232510);
            a.N();
            a.E0 = new u20(this, (byte) 5);
            this.f = a;
            if (i3 == 0 && !this.R) {
                a.setVisibility(8);
            }
            hta htaVar = this.f;
            if (i3 == 3) {
                htaVar.setSearchFieldHint(fg6.M0(2131752266, "ChannelSearchException"));
            } else {
                htaVar.setSearchFieldHint(fg6.M0(2131745509, "Search"));
            }
            if (!se2.T(this.n) && !this.n.creator) {
                this.f.setVisibility(8);
            }
            if (i3 == 3) {
                this.simpleActionBar.C(1, fg6.M0(2131745619, null), null, null);
            }
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        wn4 wn4Var = new wn4(context, null);
        this.C1 = wn4Var;
        wn4Var.setViewType(6);
        wn4 wn4Var2 = this.C1;
        wn4Var2.x = false;
        wn4Var2.setUseHeaderOffset(false);
        wn4 wn4Var3 = this.C1;
        int i4 = svb.G8;
        int i5 = svb.i6;
        wn4Var3.e(i4, i5, i5);
        frameLayout2.addView(this.C1, n0f.d(-1, -1.0f, 0, 12.0f, 30.0f, 12.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.D1 = radialProgressView;
        frameLayout2.addView(radialProgressView, n0f.e(-2, -2, 17));
        this.C1.setVisibility(8);
        this.D1.setVisibility(8);
        pab pabVar = new pab(context, frameLayout2, 1, null);
        this.b = pabVar;
        pabVar.d.setText(fg6.M0(2131747846, null));
        this.b.e.setText(fg6.M0(2131745480, null));
        this.b.setVisibility(8);
        this.b.setAnimateLayoutChange(true);
        this.b.e(true, false);
        this.b.addView(frameLayout2, 0);
        xu xuVar = new xu((byte) 13, context, this);
        this.c = xuVar;
        xuVar.y1();
        this.c.setSectionsDrawBackground(true);
        xu xuVar2 = this.c;
        jh2 jh2Var = new jh2(this, (byte) 0);
        this.d = jh2Var;
        xuVar2.setLayoutManager(jh2Var);
        kh2 kh2Var = new kh2(this);
        kh2Var.n(420L);
        kh2Var.o(n63.h);
        kh2Var.C = false;
        kh2Var.m = false;
        this.c.setItemAnimator(kh2Var);
        xu xuVar3 = this.c;
        xuVar3.X1 = true;
        xuVar3.Y1 = false;
        sh2 sh2Var = new sh2(this, context);
        this.a = sh2Var;
        xuVar3.setAdapter(sh2Var);
        xu xuVar4 = this.c;
        if (!fg6.a0) {
            i = 2;
        }
        xuVar4.setVerticalScrollbarPosition(i);
        frameLayout.addView(this.c, n0f.c(-1.0f, -1));
        frameLayout.addView(this.b, n0f.c(-1.0f, -1));
        this.c.setOnItemClickListener(new zg2(this, (byte) 3));
        this.c.setOnItemLongClickListener(new zg2(this, (byte) 4));
        if (this.f != null) {
            this.c.setOnScrollListener(new y(this, (byte) 28));
        }
        UndoView undoView = new UndoView(context);
        this.h = undoView;
        frameLayout.addView(undoView, n0f.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        F0();
        this.c.setEmptyView(this.b);
        xu xuVar5 = this.c;
        xuVar5.X1 = false;
        xuVar5.Y1 = false;
        if (this.n1) {
            this.f.G(false);
        }
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        boolean z2;
        long j;
        if (i == yt7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            if (chatFull.id == this.N) {
                if (!booleanValue || !se2.T(this.n)) {
                    boolean z3 = true;
                    if (this.r != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.r = chatFull;
                    if (!z) {
                        int l0 = l0();
                        this.q1 = l0;
                        this.p1 = l0;
                        int i3 = this.r.boosts_unrestrict;
                        if (i3 > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        this.r1 = z2;
                        this.s1 = i3;
                        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.N));
                        if (M0 == null) {
                            j = 0;
                        } else {
                            j = M0.send_paid_messages_stars;
                        }
                        int i4 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                        if (i4 <= 0) {
                            z3 = false;
                        }
                        this.y1 = z3;
                        this.x1 = z3;
                        if (i4 <= 0) {
                            j = 10;
                        }
                        long k = Utilities.k(j, getMessagesController().n4.S1.f(), 1L);
                        this.A1 = k;
                        this.z1 = k;
                    }
                    ul.e3(new xg2(this, (byte) 0));
                }
            }
        } else if (i == yt7.A1 && ((Long) objArr[0]).longValue() == (-this.N)) {
            fp5 fp5Var = this.parentLayout;
            if (fp5Var != null && fp5Var.getLastFragment() == this) {
                finishFragment();
            } else {
                removeSelfFromStack();
            }
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xb2 xb2Var = new xb2(this, (byte) 2);
        arrayList.add(new swb(this.c, 16, new Class[]{vj5.class, co6.class, zn6.class, nsb.class, iub.class, nua.class}, (Paint) null, (Drawable[]) null, (rwb) null, svb.d6));
        arrayList.add(new swb(this.c, 0, new Class[]{nsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.U6));
        arrayList.add(new swb(this.c, 0, new Class[]{nsb.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, svb.V6));
        int i = svb.y6;
        arrayList.add(new swb(this.c, 0, new Class[]{co6.class}, new String[]{"statusColor"}, (Drawable[]) null, xb2Var, i));
        arrayList.add(new swb(this.c, 0, new Class[]{co6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, xb2Var, svb.n6));
        arrayList.add(new swb(this.b.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.G6));
        arrayList.add(new swb(this.b.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, i));
        return arrayList;
    }

    public final boolean h0(boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh2.h0(boolean):boolean");
    }

    public final boolean i0(TLObject tLObject, boolean z, View view) {
        int i;
        long j;
        String str;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        int i2;
        final long j2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        long j3;
        String str2;
        int i3;
        boolean z3;
        String str3;
        int i4;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        String str4;
        int i5;
        boolean z11;
        String str5;
        int i6;
        if (tLObject != null && (i = this.e1) == 0) {
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
                j3 = k97.C1(channelParticipant.peer);
                z2 = channelParticipant.can_edit;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = channelParticipant.banned_rights;
                tL_chatAdminRights = channelParticipant.admin_rights;
                i2 = channelParticipant.date;
                str2 = channelParticipant.rank;
                j = 0;
                tL_chatBannedRights = tL_chatBannedRights2;
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) tLObject;
                j3 = chatParticipant.user_id;
                i2 = chatParticipant.date;
                z2 = se2.w(4, this.n);
                str2 = "";
                j = 0;
                tL_chatBannedRights = null;
                tL_chatAdminRights = null;
            } else {
                j = 0;
                str = null;
                z2 = false;
                tL_chatAdminRights = null;
                i2 = 0;
                j2 = 0;
                tL_chatBannedRights = null;
                i3 = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                if (i3 == 0 && j2 != getUserConfig().e()) {
                    boolean z12 = this.s;
                    int i7 = this.O;
                    if (i7 == 2) {
                        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(j2));
                        if (se2.w(4, this.n) && ((tLObject instanceof TLRPC.TL_channelParticipant) || (tLObject instanceof TLRPC.TL_channelParticipantBanned) || (tLObject instanceof TLRPC.TL_chatParticipant) || z2)) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        boolean z13 = tLObject instanceof TLRPC.TL_channelParticipantAdmin;
                        if ((!z13 && !(tLObject instanceof TLRPC.TL_channelParticipantCreator) && !(tLObject instanceof TLRPC.TL_chatParticipantCreator) && !(tLObject instanceof TLRPC.TL_chatParticipantAdmin)) || z2) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (!z13 && !(tLObject instanceof TLRPC.TL_chatParticipantAdmin)) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        if (se2.w(2, this.n) && z6 && !z12 && se2.T(this.n) && !this.n.gigagroup) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (i == 0) {
                            z5 &= !ijc.z(X1);
                        }
                        if (!z5) {
                            z9 = z8;
                            if (!se2.w(2, this.n) || !z6) {
                                z10 = false;
                                if (z && z10) {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights3 = tL_chatBannedRights;
                                    int i8 = i2;
                                    boolean z14 = z5;
                                    TLRPC.TL_chatAdminRights tL_chatAdminRights2 = tL_chatAdminRights;
                                    boolean z15 = z9;
                                    boolean z16 = z7;
                                    ze zeVar = new ze(this, j2, i8, tLObject, tL_chatAdminRights2, tL_chatBannedRights3, str, z6);
                                    long j4 = j2;
                                    sy5 K = sy5.K(this, view);
                                    K.Z(this.c.a1(view, false));
                                    if (z16) {
                                        i5 = 2131751262;
                                        str4 = null;
                                    } else {
                                        str4 = null;
                                        i5 = 2131745220;
                                    }
                                    K.l(2131232057, fg6.M0(i5, str4), new ge2(zeVar, (byte) 3), z14);
                                    K.l(2131232284, fg6.M0(2131752514, "ChangePermissions"), new jp1(this, tLObject, X1, zeVar, (byte) 10), z15);
                                    if (se2.w(2, this.n) && z6) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    if (z12) {
                                        str5 = "ChannelRemoveUser";
                                        i6 = 2131752275;
                                    } else {
                                        str5 = "KickFromGroup";
                                        i6 = 2131748802;
                                    }
                                    K.m(2131232336, new pg2(this, X1, j4, (byte) 19), fg6.M0(i6, str5), z11, true);
                                    K.j0 = 190;
                                    K.c0();
                                    return true;
                                }
                                return z10;
                            }
                        } else {
                            z9 = z8;
                        }
                        z10 = true;
                        if (z) {
                        }
                        return z10;
                    }
                    String str6 = str;
                    TLRPC.TL_chatAdminRights tL_chatAdminRights3 = tL_chatAdminRights;
                    sy5 K2 = sy5.K(this, view);
                    if (i7 == 3 && se2.w(2, this.n)) {
                        K2.b(2131232284, fg6.M0(2131752379, null), new af7(this, j2, tL_chatBannedRights, str6, tLObject, (byte) 2), false);
                        K2.b(2131232116, fg6.M0(2131752387, "ChannelDeleteFromList"), new Runnable(this) {
                            public final wh2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r4;
                                wh2 wh2Var = this.b;
                                long j5 = j2;
                                switch (b) {
                                    case 0:
                                        wh2Var.j0(j5);
                                        return;
                                    case 1:
                                        wh2 wh2Var2 = this.b;
                                        wh2Var2.j0(j5);
                                        wh2Var2.getMessagesController().k(wh2Var2.N, wh2Var2.getMessagesController().X1(Long.valueOf(j5)), null, wh2Var2, false, null, null);
                                        return;
                                    case 2:
                                        wh2Var.j0(j5);
                                        return;
                                    default:
                                        wh2 wh2Var3 = this.b;
                                        wh2Var3.getMessagesController().e5(wh2Var3.N, wh2Var3.getMessagesController().X1(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !wh2Var3.s, wh2Var3, false, false, null, null, null);
                                        wh2Var3.z0(j5);
                                        return;
                                }
                            }
                        }, true);
                    } else if (i7 == 0 && se2.w(2, this.n)) {
                        if (se2.w(3, this.n) && i3 > 0 && !se2.Y(this.n)) {
                            if (z12) {
                                i4 = 2131752498;
                                str3 = null;
                            } else {
                                str3 = null;
                                i4 = 2131752496;
                            }
                            z3 = true;
                            K2.b(2131232107, fg6.M0(i4, str3), new Runnable(this) {
                                public final wh2 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b = r4;
                                    wh2 wh2Var = this.b;
                                    long j5 = j2;
                                    switch (b) {
                                        case 0:
                                            wh2Var.j0(j5);
                                            return;
                                        case 1:
                                            wh2 wh2Var2 = this.b;
                                            wh2Var2.j0(j5);
                                            wh2Var2.getMessagesController().k(wh2Var2.N, wh2Var2.getMessagesController().X1(Long.valueOf(j5)), null, wh2Var2, false, null, null);
                                            return;
                                        case 2:
                                            wh2Var.j0(j5);
                                            return;
                                        default:
                                            wh2 wh2Var3 = this.b;
                                            wh2Var3.getMessagesController().e5(wh2Var3.N, wh2Var3.getMessagesController().X1(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !wh2Var3.s, wh2Var3, false, false, null, null, null);
                                            wh2Var3.z0(j5);
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            z3 = true;
                        }
                        K2.b(2131232116, fg6.M0(2131752387, "ChannelDeleteFromList"), new Runnable(this) {
                            public final wh2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r4;
                                wh2 wh2Var = this.b;
                                long j5 = j2;
                                switch (b) {
                                    case 0:
                                        wh2Var.j0(j5);
                                        return;
                                    case 1:
                                        wh2 wh2Var2 = this.b;
                                        wh2Var2.j0(j5);
                                        wh2Var2.getMessagesController().k(wh2Var2.N, wh2Var2.getMessagesController().X1(Long.valueOf(j5)), null, wh2Var2, false, null, null);
                                        return;
                                    case 2:
                                        wh2Var.j0(j5);
                                        return;
                                    default:
                                        wh2 wh2Var3 = this.b;
                                        wh2Var3.getMessagesController().e5(wh2Var3.N, wh2Var3.getMessagesController().X1(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !wh2Var3.s, wh2Var3, false, false, null, null, null);
                                        wh2Var3.z0(j5);
                                        return;
                                }
                            }
                        }, z3);
                    } else if (i7 == 1 && se2.w(4, this.n) && z2) {
                        if (this.n.creator || !(tLObject instanceof TLRPC.TL_channelParticipantCreator)) {
                            K2.b(2131232057, fg6.M0(2131751262, "EditAdminRights"), new af7(this, j2, tL_chatAdminRights3, str6, tLObject, (byte) 3), false);
                        }
                        K2.b(2131232336, fg6.M0(2131752274, "ChannelRemoveUserAdmin"), new Runnable(this) {
                            public final wh2 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void run() {
                                byte b = r4;
                                wh2 wh2Var = this.b;
                                long j5 = j2;
                                switch (b) {
                                    case 0:
                                        wh2Var.j0(j5);
                                        return;
                                    case 1:
                                        wh2 wh2Var2 = this.b;
                                        wh2Var2.j0(j5);
                                        wh2Var2.getMessagesController().k(wh2Var2.N, wh2Var2.getMessagesController().X1(Long.valueOf(j5)), null, wh2Var2, false, null, null);
                                        return;
                                    case 2:
                                        wh2Var.j0(j5);
                                        return;
                                    default:
                                        wh2 wh2Var3 = this.b;
                                        wh2Var3.getMessagesController().e5(wh2Var3.N, wh2Var3.getMessagesController().X1(Long.valueOf(j5)), new TLRPC.TL_chatAdminRights(), "", !wh2Var3.s, wh2Var3, false, false, null, null, null);
                                        wh2Var3.z0(j5);
                                        return;
                                }
                            }
                        }, true);
                    }
                    K2.Z(this.c.a1(view, false));
                    K2.j0 = 190;
                    if (K2.A() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z && z4) {
                        K2.c0();
                        return true;
                    }
                    return z4;
                }
            }
            str = str2;
            j2 = j3;
            i3 = (j2 > j ? 1 : (j2 == j ? 0 : -1));
            return i3 == 0 ? false : false;
        }
        return false;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(long j) {
        if (this.w) {
            TL_communities.TL_communities_toggleParticipantBanned tL_communities_toggleParticipantBanned = new TL_communities.TL_communities_toggleParticipantBanned();
            tL_communities_toggleParticipantBanned.participant = getMessagesController().j1(j);
            tL_communities_toggleParticipantBanned.community = getMessagesController().h1(this.N);
            tL_communities_toggleParticipantBanned.unban = true;
            getConnectionsManager().sendRequestTyped(tL_communities_toggleParticipantBanned, new sc((byte) 0), new ga2(this, (byte) 3));
            return;
        }
        TLRPC.TL_channels_editBanned tL_channels_editBanned = new TLRPC.TL_channels_editBanned();
        tL_channels_editBanned.participant = getMessagesController().j1(j);
        tL_channels_editBanned.channel = getMessagesController().h1(this.N);
        tL_channels_editBanned.banned_rights = new TLRPC.TL_chatBannedRights();
        getConnectionsManager().sendRequest(tL_channels_editBanned, new nf(this, (byte) 14));
    }

    public final int l0() {
        TLRPC.ChatFull chatFull = this.r;
        if (chatFull != null) {
            int i = chatFull.slowmode_seconds;
            if (i == 5) {
                return 1;
            }
            if (i == 10) {
                return 2;
            }
            if (i == 30) {
                return 3;
            }
            if (i == 60) {
                return 4;
            }
            if (i == 300) {
                return 5;
            }
            if (i == 900) {
                return 6;
            }
            if (i == 3600) {
                return 7;
            }
            return 0;
        }
        return 0;
    }

    public final int m0() {
        ArrayList<TLRPC.ChatParticipant> arrayList;
        TLRPC.ChatFull chatFull = this.r;
        if (chatFull == null) {
            return 0;
        }
        int i = chatFull.participants_count;
        TLRPC.ChatParticipants chatParticipants = chatFull.participants;
        if (chatParticipants != null && (arrayList = chatParticipants.participants) != null) {
            return Math.max(i, arrayList.size());
        }
        return i;
    }

    @Override
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        return h0(z);
    }

    @Override
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.h;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, yt7.V);
        getNotificationCenter().b(this, yt7.A1);
        u0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, yt7.V);
        getNotificationCenter().n(this, yt7.A1);
    }

    @Override
    public final void onPause() {
        super.onPause();
        UndoView undoView = this.h;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ul.X2(getParentActivity(), this.classGuid);
        sh2 sh2Var = this.a;
        if (sh2Var != null) {
            sh2Var.f();
        }
        pab pabVar = this.b;
        if (pabVar != null) {
            pabVar.requestLayout();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            G0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.B1 = true;
            if (!z2 && this.n1) {
                this.f.getSearchField().requestFocus();
                ul.G3(this.f.getSearchField());
                this.f.setVisibility(8);
            }
        }
    }

    public final boolean p0() {
        boolean z;
        if (this.r1 && r0()) {
            z = true;
        } else {
            z = false;
        }
        TLRPC.ChatFull chatFull = this.r;
        if (chatFull != null) {
            int i = chatFull.boosts_unrestrict;
            int i2 = this.s1;
            if (i != i2 || (!z ? i2 != 0 : i2 == 0)) {
                return true;
            }
        }
        return false;
    }

    public final boolean q0(int i) {
        if (i != this.V && i != this.W && i != this.X && i != this.Y && i != this.Z && i != this.a0 && i != this.k0 && i != this.b0 && i != this.c0 && i != this.d0) {
            return false;
        }
        return true;
    }

    public final boolean r0() {
        TLRPC.Chat chat = this.n;
        if (chat.megagroup && !chat.gigagroup && se2.y(13, chat)) {
            if (this.p1 <= 0) {
                TLRPC.TL_chatBannedRights tL_chatBannedRights = this.E;
                if (tL_chatBannedRights.send_plain || tL_chatBannedRights.send_media || tL_chatBannedRights.send_photos || tL_chatBannedRights.send_videos || tL_chatBannedRights.send_stickers || tL_chatBannedRights.send_audios || tL_chatBannedRights.send_docs || tL_chatBannedRights.send_voices || tL_chatBannedRights.send_roundvideos || tL_chatBannedRights.embed_links || tL_chatBannedRights.send_polls || tL_chatBannedRights.send_reactions) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void s0(int r34, android.view.View r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh2.s0(int, android.view.View):void");
    }

    public final void t0(long j) {
        if (j != 0) {
            this.N = j;
            this.n = qh7.s1(this.currentAccount).M0(Long.valueOf(j));
            y0();
        }
    }

    public final void u0() {
        TLRPC.ChatFull chatFull;
        TLRPC.ChatParticipants chatParticipants;
        if (!this.Q) {
            int i = 0;
            this.J = false;
            this.I = false;
            boolean z = this.w;
            int i2 = this.O;
            qm6 qm6Var = this.L;
            ArrayList arrayList = this.G;
            qm6 qm6Var2 = this.M;
            ArrayList arrayList2 = this.H;
            qm6 qm6Var3 = this.K;
            ArrayList arrayList3 = this.F;
            if (z && i2 == 2) {
                this.Q = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                qm6Var3.b();
                qm6Var2.b();
                qm6Var.b();
                HashMap hashMap = nx2.r(this.currentAccount).h0;
                ArrayList arrayList4 = nx2.r(this.currentAccount).i0;
                int size = arrayList4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList4.get(i3);
                    i3++;
                    ArrayList arrayList5 = (ArrayList) hashMap.get((String) obj);
                    int size2 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList5.get(i4);
                        i4++;
                        arrayList3.add(getMessagesController().X1(Long.valueOf(((TLRPC.TL_contact) obj2).user_id)));
                    }
                }
                F0();
                sh2 sh2Var = this.a;
                if (sh2Var != null) {
                    sh2Var.f();
                }
            } else if (!se2.T(this.n)) {
                this.Q = false;
                arrayList3.clear();
                arrayList.clear();
                arrayList2.clear();
                qm6Var3.b();
                qm6Var2.b();
                qm6Var.b();
                if (i2 == 1) {
                    TLRPC.ChatFull chatFull2 = this.r;
                    if (chatFull2 != null && (chatParticipants = chatFull2.participants) != null) {
                        int size3 = chatParticipants.participants.size();
                        while (i < size3) {
                            TLRPC.ChatParticipant chatParticipant = this.r.participants.participants.get(i);
                            if ((chatParticipant instanceof TLRPC.TL_chatParticipantCreator) || (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                                arrayList3.add(chatParticipant);
                            }
                            qm6Var3.k(chatParticipant.user_id, chatParticipant);
                            i++;
                        }
                    }
                } else if (i2 == 2 && (chatFull = this.r) != null && chatFull.participants != null) {
                    long j = getUserConfig().n;
                    int size4 = this.r.participants.participants.size();
                    while (i < size4) {
                        TLRPC.ChatParticipant chatParticipant2 = this.r.participants.participants.get(i);
                        int i5 = this.e1;
                        if (i5 == 0 || chatParticipant2.user_id != j) {
                            if (i5 == 1) {
                                if (getContactsController().x(chatParticipant2.user_id)) {
                                    arrayList2.add(chatParticipant2);
                                    qm6Var2.k(chatParticipant2.user_id, chatParticipant2);
                                } else if (!ijc.z(getMessagesController().X1(Long.valueOf(chatParticipant2.user_id)))) {
                                    arrayList3.add(chatParticipant2);
                                    qm6Var3.k(chatParticipant2.user_id, chatParticipant2);
                                }
                            } else if (getContactsController().x(chatParticipant2.user_id)) {
                                arrayList2.add(chatParticipant2);
                                qm6Var2.k(chatParticipant2.user_id, chatParticipant2);
                            } else {
                                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(chatParticipant2.user_id));
                                if (X1 != null && X1.bot) {
                                    arrayList.add(chatParticipant2);
                                    qm6Var.k(chatParticipant2.user_id, chatParticipant2);
                                } else {
                                    arrayList3.add(chatParticipant2);
                                    qm6Var3.k(chatParticipant2.user_id, chatParticipant2);
                                }
                            }
                        }
                        i++;
                    }
                }
                sh2 sh2Var2 = this.a;
                if (sh2Var2 != null) {
                    sh2Var2.f();
                }
                F0();
                sh2 sh2Var3 = this.a;
                if (sh2Var3 != null) {
                    sh2Var3.f();
                }
            } else {
                this.Q = true;
                pab pabVar = this.b;
                if (pabVar != null) {
                    pabVar.e(true, false);
                }
                sh2 sh2Var4 = this.a;
                if (sh2Var4 != null) {
                    sh2Var4.f();
                }
                ArrayList v0 = v0();
                ArrayList arrayList6 = new ArrayList();
                to1 to1Var = new to1(this, v0, arrayList6, (byte) 22);
                AtomicInteger atomicInteger = new AtomicInteger(0);
                for (int i6 = 0; i6 < v0.size(); i6++) {
                    arrayList6.add(null);
                    getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest((TLObject) v0.get(i6), new iv0(arrayList6, i6, atomicInteger, v0, to1Var, (byte) 3)), this.classGuid);
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final ArrayList v0() {
        TLRPC.Chat chat;
        TLRPC.TL_channels_getParticipants tL_channels_getParticipants = new TLRPC.TL_channels_getParticipants();
        ArrayList arrayList = new ArrayList();
        arrayList.add(tL_channels_getParticipants);
        tL_channels_getParticipants.channel = getMessagesController().h1(this.N);
        int i = this.O;
        if (i == 0) {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsKicked();
        } else if (i == 1) {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsAdmins();
        } else if (i == 2) {
            TLRPC.ChatFull chatFull = this.r;
            if (chatFull != null && chatFull.participants_count <= 200 && (chat = this.n) != null && chat.megagroup) {
                tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
            } else {
                boolean z = this.J;
                if (this.e1 == 1) {
                    if (!z) {
                        this.k1 = 2;
                        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
                        this.J = true;
                        arrayList.addAll(v0());
                    } else {
                        tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
                    }
                } else if (!z) {
                    this.k1 = 3;
                    tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsContacts();
                    this.J = true;
                    arrayList.addAll(v0());
                } else if (!this.I) {
                    tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsBots();
                    this.I = true;
                    arrayList.addAll(v0());
                } else {
                    tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsRecent();
                }
            }
        } else if (i == 3) {
            tL_channels_getParticipants.filter = new TLRPC.TL_channelParticipantsBanned();
        }
        tL_channels_getParticipants.filter.q = "";
        tL_channels_getParticipants.offset = 0;
        tL_channels_getParticipants.limit = 200;
        return arrayList;
    }

    public final void w0(TLRPC.User user) {
        int i;
        qm6 qm6Var;
        ArrayList arrayList;
        boolean z;
        UndoView undoView = this.h;
        long j = -this.N;
        boolean z2 = this.s;
        if (z2) {
            i = 9;
        } else {
            i = 10;
        }
        undoView.m(j, user, i);
        this.n.creator = false;
        int i2 = 0;
        boolean z3 = false;
        while (true) {
            qm6Var = this.K;
            arrayList = this.F;
            if (i2 >= 3) {
                break;
            }
            boolean z4 = true;
            if (i2 == 0) {
                qm6Var = this.M;
                arrayList = this.H;
            } else if (i2 == 1) {
                qm6Var = this.L;
                arrayList = this.G;
            }
            TLObject tLObject = (TLObject) qm6Var.f(user.id);
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator = new TLRPC.TL_channelParticipantCreator();
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_channelParticipantCreator.peer = tL_peerUser;
                long j2 = user.id;
                tL_peerUser.user_id = j2;
                qm6Var.k(j2, tL_channelParticipantCreator);
                int indexOf = arrayList.indexOf(tLObject);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_channelParticipantCreator);
                }
                z3 = true;
                z = true;
            } else {
                z = false;
            }
            long e = getUserConfig().e();
            TLObject tLObject2 = (TLObject) qm6Var.f(e);
            if (tLObject2 instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                tL_channelParticipantAdmin.peer = tL_peerUser2;
                tL_peerUser2.user_id = e;
                tL_channelParticipantAdmin.self = true;
                tL_channelParticipantAdmin.inviter_id = e;
                tL_channelParticipantAdmin.promoted_by = e;
                tL_channelParticipantAdmin.date = (int) (System.currentTimeMillis() / 1000);
                TLRPC.TL_chatAdminRights tL_chatAdminRights = new TLRPC.TL_chatAdminRights();
                tL_channelParticipantAdmin.admin_rights = tL_chatAdminRights;
                tL_chatAdminRights.add_admins = true;
                tL_chatAdminRights.manage_ranks = true;
                tL_chatAdminRights.pin_messages = true;
                tL_chatAdminRights.manage_topics = true;
                tL_chatAdminRights.invite_users = true;
                tL_chatAdminRights.ban_users = true;
                tL_chatAdminRights.delete_messages = true;
                tL_chatAdminRights.edit_messages = true;
                tL_chatAdminRights.post_messages = true;
                tL_chatAdminRights.change_info = true;
                if (!z2) {
                    tL_chatAdminRights.manage_call = true;
                }
                qm6Var.k(e, tL_channelParticipantAdmin);
                int indexOf2 = arrayList.indexOf(tLObject2);
                if (indexOf2 >= 0) {
                    arrayList.set(indexOf2, tL_channelParticipantAdmin);
                }
            } else {
                z4 = z;
            }
            if (z4) {
                Collections.sort(arrayList, new va((byte) 27));
            }
            i2++;
        }
        if (!z3) {
            TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator2 = new TLRPC.TL_channelParticipantCreator();
            TLRPC.TL_peerUser tL_peerUser3 = new TLRPC.TL_peerUser();
            tL_channelParticipantCreator2.peer = tL_peerUser3;
            long j3 = user.id;
            tL_peerUser3.user_id = j3;
            qm6Var.k(j3, tL_channelParticipantCreator2);
            arrayList.add(tL_channelParticipantCreator2);
            Collections.sort(arrayList, new va((byte) 26));
            F0();
        }
        this.a.f();
        ph2 ph2Var = this.m1;
        if (ph2Var != null) {
            ph2Var.a(user);
        }
    }

    public final void x0(long j, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, int i, boolean z2) {
        boolean z3;
        long j2 = this.N;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.E;
        if (tLObject == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        lf2 lf2Var = new lf2(j, j2, tL_chatAdminRights, tL_chatBannedRights2, tL_chatBannedRights, str, i, z, z3, null);
        lf2Var.Y0 = new gh2(this, tLObject, j, z2);
        presentFragment(lf2Var, z2);
    }

    public final void y0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wh2.y0():void");
    }

    public final void z0(long j) {
        qm6 qm6Var;
        ArrayList arrayList;
        TLRPC.ChatFull chatFull;
        qh2 A0 = A0();
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                qm6Var = this.M;
                arrayList = this.H;
            } else if (i == 1) {
                qm6Var = this.L;
                arrayList = this.G;
            } else {
                qm6Var = this.K;
                arrayList = this.F;
            }
            TLObject tLObject = (TLObject) qm6Var.f(j);
            if (tLObject != null) {
                qm6Var.l(j);
                arrayList.remove(tLObject);
                if (this.O == 0 && (chatFull = this.r) != null) {
                    chatFull.kicked_count--;
                }
                z = true;
            }
        }
        if (z) {
            D0(A0);
        }
        ie9 adapter = this.c.getAdapter();
        vh2 vh2Var = this.e;
        if (adapter == vh2Var) {
            u2a u2aVar = vh2Var.h;
            Object f = u2aVar.f.f(j);
            if (f != null) {
                u2aVar.e.remove(f);
            }
            Object f2 = u2aVar.h.f(j);
            if (f2 != null) {
                u2aVar.g.remove(f2);
            }
            Object f3 = vh2Var.e.f(j);
            if (f3 != null) {
                vh2Var.d.remove(f3);
            }
            vh2Var.f();
        }
    }
}
