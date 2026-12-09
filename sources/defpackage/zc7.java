package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public class zc7 extends e implements zu7 {
    public boolean E;
    public boolean F;
    public boolean G;
    public String H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public final qt S;
    public la9 T;
    public LinearLayout U;
    public int V;
    public boolean W;
    public ImageReceiver X;
    public boolean Y;
    public boolean Z;
    public TLRPC.ChatFull a;
    public final va7 a0;
    public final long b;
    public FrameLayout b0;
    public final int c;
    public vc7 c0;
    public xc7 d;
    public wg0 d0;
    public n54 e;
    public final boolean e0;
    public hf9 f;
    public eab f0;
    public ra6 h;
    public final pa7 n;
    public t9b r;
    public t9b s;
    public final hr w;
    public gab x;
    public final ArrayList y;

    public zc7(pa7 pa7Var) {
        super(null);
        long j;
        this.w = new hr(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new qt(0);
        this.a0 = new va7(this, (byte) 1);
        this.n = pa7Var;
        if (pa7Var.k.fwd_from == null) {
            j = pa7Var.x0();
            this.b = j;
            this.c = pa7Var.f1();
        } else {
            j = -pa7Var.a1();
            this.b = j;
            this.c = pa7Var.k.fwd_msg_id;
        }
        this.a = getMessagesController().N0(j);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.s8));
        hashSet.add(Integer.valueOf(nwb.gk));
    }

    public final void c0() {
        View subtitleTextView;
        hf9 hf9Var;
        hf9 hf9Var2;
        hf9 hf9Var3;
        hf9 hf9Var4;
        hf9 hf9Var5 = this.f;
        if (hf9Var5 != null) {
            int childCount = hf9Var5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                hf9Var = this.f;
                if (i2 >= childCount) {
                    break;
                }
                j0(hf9Var.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = hf9Var.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                hf9Var2 = this.f;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                j0(hf9Var2.X(i3));
                i3++;
            }
            int cachedChildCount = hf9Var2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                hf9Var3 = this.f;
                if (i4 >= cachedChildCount) {
                    break;
                }
                j0(hf9Var3.Q(i4));
                i4++;
            }
            int attachedScrapChildCount = hf9Var3.getAttachedScrapChildCount();
            while (true) {
                hf9Var4 = this.f;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                j0(hf9Var4.P(i));
                i++;
            }
            hf9Var4.getRecycledViewPool().a();
        }
        wg0 wg0Var = this.d0;
        if (wg0Var != null) {
            wg0Var.b = true;
        }
        vc7 vc7Var = this.c0;
        if (vc7Var == null) {
            subtitleTextView = null;
        } else {
            subtitleTextView = vc7Var.getSubtitleTextView();
        }
        if (subtitleTextView instanceof qua) {
            ((qua) subtitleTextView).setLinkTextColor(nwb.w0(nwb.Ej, getResourceProvider()));
        }
    }

    @Override
    public final android.view.View createView(android.content.Context r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zc7.createView(android.content.Context):android.view.View");
    }

    public final boolean d0(pa7 pa7Var) {
        if (pa7Var.x4() && (pa7Var.l instanceof TL_stories.TL_storyItemDeleted)) {
            lu2.u(null, 2131744193, m41.b0(this), 2131624233, 36);
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.V) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (this.a == null && chatFull.id == this.b) {
                k0();
                this.a = chatFull;
                i0();
                h0();
                l0();
            }
        }
    }

    public final void e0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        if (tL_error == null) {
            TL_stats.TL_publicForwards tL_publicForwards = (TL_stats.TL_publicForwards) tLObject;
            if ((tL_publicForwards.flags & 1) != 0) {
                this.H = tL_publicForwards.next_offset;
            } else {
                this.H = null;
            }
            int i = tL_publicForwards.count;
            if (i != 0) {
                this.V = i;
            } else if (this.V == 0) {
                this.V = tL_publicForwards.forwards.size();
            }
            if (this.H == null) {
                z = true;
            } else {
                z = false;
            }
            this.W = z;
            getMessagesController().d4(tL_publicForwards.chats, false);
            getMessagesController().k4(tL_publicForwards.users, false);
            ArrayList<TL_stats.PublicForward> arrayList = tL_publicForwards.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_stats.PublicForward publicForward = arrayList.get(i2);
                i2++;
                TL_stats.PublicForward publicForward2 = publicForward;
                boolean z2 = publicForward2 instanceof TL_stories.TL_publicForwardStory;
                ArrayList arrayList2 = this.y;
                if (z2) {
                    TL_stories.TL_publicForwardStory tL_publicForwardStory = (TL_stories.TL_publicForwardStory) publicForward2;
                    tL_publicForwardStory.story.dialogId = gi3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    pa7 pa7Var = new pa7(this.currentAccount, storyItem);
                    pa7Var.r0(false);
                    arrayList2.add(pa7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new pa7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            n54 n54Var = this.e;
            if (n54Var != null) {
                n54Var.c();
            }
        }
        this.G = true;
        this.F = false;
        m0();
    }

    public final void f0(TLObject tLObject, TLRPC.TL_error tL_error) {
        boolean z;
        if (tL_error == null) {
            TL_stats.TL_publicForwards tL_publicForwards = (TL_stats.TL_publicForwards) tLObject;
            if ((tL_publicForwards.flags & 1) != 0) {
                this.H = tL_publicForwards.next_offset;
            } else {
                this.H = null;
            }
            int i = tL_publicForwards.count;
            if (i != 0) {
                this.V = i;
            } else if (this.V == 0) {
                this.V = tL_publicForwards.forwards.size();
            }
            if (this.H == null) {
                z = true;
            } else {
                z = false;
            }
            this.W = z;
            getMessagesController().d4(tL_publicForwards.chats, false);
            getMessagesController().k4(tL_publicForwards.users, false);
            ArrayList<TL_stats.PublicForward> arrayList = tL_publicForwards.forwards;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_stats.PublicForward publicForward = arrayList.get(i2);
                i2++;
                TL_stats.PublicForward publicForward2 = publicForward;
                boolean z2 = publicForward2 instanceof TL_stories.TL_publicForwardStory;
                ArrayList arrayList2 = this.y;
                if (z2) {
                    TL_stories.TL_publicForwardStory tL_publicForwardStory = (TL_stories.TL_publicForwardStory) publicForward2;
                    tL_publicForwardStory.story.dialogId = gi3.n(tL_publicForwardStory.peer);
                    TL_stories.StoryItem storyItem = tL_publicForwardStory.story;
                    storyItem.messageId = storyItem.id;
                    pa7 pa7Var = new pa7(this.currentAccount, storyItem);
                    pa7Var.r0(false);
                    arrayList2.add(pa7Var);
                } else if (publicForward2 instanceof TL_stats.TL_publicForwardMessage) {
                    arrayList2.add(new pa7(this.currentAccount, ((TL_stats.TL_publicForwardMessage) publicForward2).message, false, true));
                }
            }
            n54 n54Var = this.e;
            if (n54Var != null) {
                n54Var.c();
            }
        }
        this.G = true;
        this.F = false;
        m0();
    }

    public final void g0(TLObject tLObject, TLRPC.TL_error tL_error) {
        TL_stats.StatsGraph statsGraph;
        TL_stats.StatsGraph statsGraph2;
        this.E = true;
        if (tL_error != null) {
            m0();
            return;
        }
        if (tLObject instanceof TL_stories.TL_stats_storyStats) {
            TL_stories.TL_stats_storyStats tL_stats_storyStats = (TL_stories.TL_stats_storyStats) tLObject;
            statsGraph = tL_stats_storyStats.views_graph;
            statsGraph2 = tL_stats_storyStats.reactions_by_emotion_graph;
        } else {
            TL_stats.TL_messageStats tL_messageStats = (TL_stats.TL_messageStats) tLObject;
            statsGraph = tL_messageStats.views_graph;
            statsGraph2 = tL_messageStats.reactions_by_emotion_graph;
        }
        this.r = hab.g0(statsGraph, kh6.M0(2131743115, null), 1, false);
        this.s = hab.g0(statsGraph2, kh6.M0(2131746051, null), 2, false);
        t9b t9bVar = this.r;
        if (t9bVar != null && t9bVar.d.a.length <= 5) {
            this.E = false;
            TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = new TL_stats.TL_loadAsyncGraph();
            t9b t9bVar2 = this.r;
            tL_loadAsyncGraph.token = t9bVar2.g;
            long[] jArr = t9bVar2.d.a;
            tL_loadAsyncGraph.x = jArr[jArr.length - 1];
            tL_loadAsyncGraph.flags |= 1;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_loadAsyncGraph, new zb5(this, this.r.g + "_" + tL_loadAsyncGraph.x, tL_loadAsyncGraph, (byte) 14), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        m0();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        qua quaVar;
        ArrayList arrayList = new ArrayList();
        c20 c20Var = new c20(this, (byte) 11);
        vc7 vc7Var = this.c0;
        View view = null;
        if (vc7Var != null) {
            quaVar = vc7Var.getTitleTextView();
        } else {
            quaVar = null;
        }
        arrayList.add(new nxb(quaVar, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.Dj));
        vc7 vc7Var2 = this.c0;
        if (vc7Var2 != null) {
            view = vc7Var2.getSubtitleTextView();
        }
        arrayList.add(new nxb(nwb.Ej, view));
        arrayList.add(new nxb(this.f, 0, new Class[]{jp6.class}, new String[]{"statusColor"}, (Drawable[]) null, c20Var, nwb.y6));
        arrayList.add(new nxb(this.f, 0, new Class[]{jp6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, c20Var, nwb.n6));
        arrayList.add(new nxb(this.actionBar, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.G8));
        arrayList.add(new nxb(this.actionBar, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.E8));
        arrayList.add(new nxb(this.actionBar, 1073741832, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.F8));
        hab.n0(this.r, arrayList, c20Var);
        hab.n0(this.s, arrayList, c20Var);
        return arrayList;
    }

    public final void h0() {
        if (this.F) {
            return;
        }
        this.F = true;
        xc7 xc7Var = this.d;
        if (xc7Var != null) {
            xc7Var.f();
        }
        pa7 pa7Var = this.n;
        String str = "";
        if (pa7Var.x4()) {
            TL_stats.TL_getStoryPublicForwards tL_getStoryPublicForwards = new TL_stats.TL_getStoryPublicForwards();
            tL_getStoryPublicForwards.limit = 100;
            tL_getStoryPublicForwards.id = pa7Var.l.id;
            tL_getStoryPublicForwards.peer = getMessagesController().j1(-this.b);
            String str2 = this.H;
            if (str2 != null) {
                str = str2;
            }
            tL_getStoryPublicForwards.offset = str;
            getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getStoryPublicForwards, new tc7(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
            return;
        }
        TL_stats.TL_getMessagePublicForwards tL_getMessagePublicForwards = new TL_stats.TL_getMessagePublicForwards();
        tL_getMessagePublicForwards.limit = 100;
        TLRPC.MessageFwdHeader messageFwdHeader = pa7Var.k.fwd_from;
        if (messageFwdHeader != null) {
            tL_getMessagePublicForwards.msg_id = messageFwdHeader.saved_from_msg_id;
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-pa7Var.a1());
        } else {
            tL_getMessagePublicForwards.msg_id = pa7Var.f1();
            tL_getMessagePublicForwards.channel = getMessagesController().h1(-pa7.B0(pa7Var.k));
        }
        String str3 = this.H;
        if (str3 != null) {
            str = str3;
        }
        tL_getMessagePublicForwards.offset = str;
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_getMessagePublicForwards, new tc7(this, (byte) 2), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void i0() {
        TL_stats.TL_getMessageStats tL_getMessageStats;
        pa7 pa7Var = this.n;
        if (pa7Var.x4()) {
            TL_stories.TL_stats_getStoryStats tL_stats_getStoryStats = new TL_stories.TL_stats_getStoryStats();
            tL_stats_getStoryStats.id = pa7Var.l.id;
            tL_stats_getStoryStats.peer = getMessagesController().j1(-this.b);
            tL_getMessageStats = tL_stats_getStoryStats;
        } else {
            TL_stats.TL_getMessageStats tL_getMessageStats2 = new TL_stats.TL_getMessageStats();
            TLRPC.MessageFwdHeader messageFwdHeader = pa7Var.k.fwd_from;
            if (messageFwdHeader != null) {
                tL_getMessageStats2.msg_id = messageFwdHeader.saved_from_msg_id;
                tL_getMessageStats2.channel = getMessagesController().h1(-pa7Var.a1());
                tL_getMessageStats = tL_getMessageStats2;
            } else {
                tL_getMessageStats2.msg_id = pa7Var.f1();
                tL_getMessageStats2.channel = getMessagesController().h1(-pa7.B0(pa7Var.k));
                tL_getMessageStats = tL_getMessageStats2;
            }
        }
        getConnectionsManager().sendRequest(tL_getMessageStats, new tc7(this, (byte) 0), null, null, 0, this.a.stats_dc, 1, true);
    }

    @Override
    public boolean isLightStatusBar() {
        if (vo2.h(nwb.w0(nwb.d6, getResourceProvider())) > 0.699999988079071d) {
            return true;
        }
        return false;
    }

    public final void j0(View view) {
        if (view instanceof jp6) {
            jp6 jp6Var = (jp6) view;
            int w0 = nwb.w0(nwb.y6, getResourceProvider());
            int w02 = nwb.w0(nwb.n6, getResourceProvider());
            jp6Var.P = true;
            jp6Var.I = w0;
            jp6Var.J = w02;
            jp6Var.d(0);
        } else if (view instanceof r9b) {
            ((r9b) view).d();
            lxb.h(nwb.d6, getResourceProvider(), view);
        } else {
            boolean z = view instanceof ska;
            if (z && (view.getBackground() instanceof zo2) && (((zo2) view.getBackground()).a instanceof ColorDrawable)) {
                ((ColorDrawable) ((zo2) view.getBackground()).a).setColor(nwb.w0(nwb.a7, getResourceProvider()));
                view.invalidate();
            } else if (z) {
                zo2 zo2Var = new zo2(new ColorDrawable(nwb.w0(nwb.a7, getResourceProvider())), nwb.X0(a.b, 2131231235, nwb.b7), 0, 0);
                zo2Var.x = true;
                view.setBackground(zo2Var);
            } else if (view instanceof cm1) {
                ((cm1) view).a();
            } else if (view instanceof yc7) {
                int i = yc7.d;
                ((yc7) view).a();
                lxb.h(nwb.d6, getResourceProvider(), view);
            }
        }
        if (view instanceof f54) {
            lxb.h(nwb.d6, getResourceProvider(), view);
        }
    }

    public final void k0() {
        pa7 pa7Var = this.n;
        boolean x4 = pa7Var.x4();
        vc7 vc7Var = this.c0;
        if (x4) {
            vc7Var.setTitle(kh6.M0(2131744045, null));
            vc7 vc7Var2 = this.c0;
            if (vc7Var2.getSubtitleTextView() != null) {
                vc7Var2.getSubtitleTextView().setVisibility(8);
            }
            vc7 vc7Var3 = this.c0;
            vc7Var3.b = true;
            vc7Var3.setStoriesForceState(1);
            ArrayList arrayList = pa7Var.p0;
            if (arrayList != null) {
                this.c0.getAvatarImageView().j(ws5.f(hf4.x(arrayList, bm.a1(false), false, null, false), pa7Var.n0), "50_50", ws5.f(hf4.x(pa7Var.p0, 50, false, null, false), pa7Var.n0), "b1", 0, this.n);
                this.c0.setClipChildren(false);
                this.c0.getAvatarImageView().setScaleX(0.96f);
                this.c0.getAvatarImageView().setScaleY(0.96f);
                return;
            }
            return;
        }
        vc7Var.setTitle(kh6.M0(2131746763, null));
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.b));
        if (M0 != null && !this.Z) {
            this.c0.setChatAvatar(M0);
        }
    }

    public final void l0() {
        TLRPC.ChatFull chatFull;
        if (this.e0 && (chatFull = this.a) != null && chatFull.can_view_stats) {
            s6 x = this.actionBar.x();
            ArrayList arrayList = x.e;
            if (arrayList != null) {
                arrayList.clear();
            }
            x.removeAllViews();
            x.a(0, 2131231250).e(1, 2131232388, kh6.M0(2131743144, null));
        }
    }

    public final void m0() {
        qt qtVar = this.S;
        qtVar.clear();
        this.I = -1;
        this.J = -1;
        this.K = -1;
        this.L = -1;
        this.M = -1;
        this.N = -1;
        this.P = -1;
        this.O = -1;
        this.R = 0;
        if (this.G && this.E) {
            bm.r(this.a0);
            if (this.b0.getVisibility() == 8) {
                this.U.animate().alpha(0.0f).setListener(new cx4(this, (byte) 25));
                this.b0.setVisibility(0);
                this.b0.setAlpha(0.0f);
                this.b0.animate().alpha(1.0f).start();
            }
            int i = this.R;
            this.P = i;
            this.O = i + 1;
            this.R = i + 3;
            qtVar.add(Integer.valueOf(i + 2));
            if (this.r != null) {
                int i2 = this.R;
                this.M = i2;
                this.R = i2 + 2;
                qtVar.add(Integer.valueOf(i2 + 1));
            }
            if (this.s != null) {
                int i3 = this.R;
                this.N = i3;
                this.R = i3 + 2;
                qtVar.add(Integer.valueOf(i3 + 1));
            }
            ArrayList arrayList = this.y;
            if (!arrayList.isEmpty()) {
                int i4 = this.R;
                int i5 = i4 + 1;
                this.R = i5;
                this.I = i4;
                this.J = i5;
                int size = arrayList.size() + i5;
                this.K = size;
                this.Q = size;
                this.R = size + 2;
                qtVar.add(Integer.valueOf(size + 1));
                if (!this.W) {
                    int i6 = this.R;
                    this.R = i6 + 1;
                    this.L = i6;
                }
            }
        }
        xc7 xc7Var = this.d;
        if (xc7Var != null) {
            xc7Var.f();
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        if (this.a != null) {
            i0();
            h0();
        } else {
            xi7.s1(this.currentAccount).e3(this.classGuid, this.b, true);
        }
        dv7.f(this.currentAccount).b(this, dv7.V);
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv7.f(this.currentAccount).n(this, dv7.V);
    }

    @Override
    public final void onResume() {
        super.onResume();
        bm.Y2(getParentActivity(), this.classGuid);
        xc7 xc7Var = this.d;
        if (xc7Var != null) {
            xc7Var.f();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            vc7 vc7Var = this.c0;
            if (vc7Var != null) {
                vc7Var.i(nwb.w0(nwb.Dj, getResourceProvider()), nwb.w0(nwb.Ej, getResourceProvider()));
            }
            c0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public zc7(long j, pa7 pa7Var, boolean z) {
        super(null);
        this.w = new hr(15);
        this.y = new ArrayList();
        this.H = null;
        this.S = new qt(0);
        this.a0 = new va7(this, (byte) 1);
        this.n = pa7Var;
        this.c = 0;
        this.b = j;
        this.a = getMessagesController().N0(j);
        this.e0 = z;
    }
}
