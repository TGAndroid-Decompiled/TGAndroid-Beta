package defpackage;

import android.app.Activity;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class zk4 extends FrameLayout implements xxb, ov7, qb4 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public ql4 E;
    public long F;
    public long G;
    public long H;
    public long I;
    public String J;
    public boolean K;
    public final Activity L;
    public final e M;
    public boolean N;
    public boolean O;
    public int P;
    public int Q;
    public String R;
    public int S;
    public final rk4 T;
    public final sk4 U;
    public final xk4 V;
    public final uk4 W;
    public final on0 a;
    public final wk4 a0;
    public final cv b;
    public final uk4 b0;
    public final xcb c;
    public final uk4 c0;
    public dg9 d;
    public final ArrayList d0;
    public ik4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final ex3 g0;
    public final SparseArray h;
    public final lk4 h0;
    public pk4 i0;
    public g6a j0;
    public final ob6 k0;
    public final mk4 l0;
    public final qo m0;
    public final ArrayList n;
    public final qk4 n0;
    public final wy3 o0;
    public yk4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public zk4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new on0(0, this, f73.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new rk4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new ex3(this, (byte) 5);
        this.h0 = new lk4(this);
        this.m0 = new qo((int[]) null);
        this.o0 = new wy3(this, (byte) 26);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        gzb.h(eyb.X5, null, this);
        cv cvVar = new cv((byte) 20, parentActivity, this);
        this.b = cvVar;
        cvVar.setOnItemClickListener(new u(this, (byte) 29));
        cvVar.setOnItemLongClickListener(new w64(this));
        ob6 ob6Var = new ob6();
        this.k0 = ob6Var;
        cvVar.setLayoutManager(ob6Var);
        mk4 mk4Var = new mk4((byte) 0, parentActivity, this);
        this.l0 = mk4Var;
        addView(mk4Var);
        addView(cvVar);
        cvVar.setSectionsType(2);
        cvVar.setSkipDrawSection(true);
        cvVar.setOnScrollListener(new nk4(this));
        qk4 qk4Var = new qk4(parentActivity);
        this.n0 = qk4Var;
        String u = ii6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(qk4Var.c, u)) {
            qk4Var.c = u;
            qk4Var.a.t(u, true, true);
        }
        addView(qk4Var, j3f.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new sk4(this);
        this.V = new xk4(this, getContext());
        this.W = new uk4(this, getContext(), 1);
        this.a0 = new wk4(this, getContext());
        this.b0 = new uk4(this, getContext(), 4);
        this.c0 = new uk4(this, getContext(), 2);
        xcb xcbVar = new xcb(parentActivity, mk4Var, 1, null);
        this.c = xcbVar;
        addView(xcbVar);
        cvVar.setEmptyView(xcbVar);
        xcbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(bb7 bb7Var, boolean z) {
        return c(bb7Var, z, 0, null);
    }

    public static CharSequence c(bb7 bb7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.User user;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        TLRPC.User user2;
        Paint.FontMetricsInt fontMetricsInt;
        TLRPC.TL_forumTopic f;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        Paint.FontMetricsInt fontMetricsInt4;
        TLRPC.TL_forumTopic f2;
        int i2;
        int i3;
        if (bb7Var != null && (message = bb7Var.k) != null) {
            if (bb7.c4(message)) {
                da9 c = ea9.f(bb7Var.K1).c(bb7.J1(bb7Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (bb7Var.s4()) {
                if (bb7Var.b1) {
                    return ii6.M0(2131744818, null);
                }
                if (bb7Var.U0) {
                    return ii6.M0(2131744819, null);
                }
                return ii6.M0(2131744820, null);
            }
            SpannableStringBuilder[] spannableStringBuilderArr = t0;
            if (spannableStringBuilderArr[i] == null) {
                spannableStringBuilderArr[i] = new SpannableStringBuilder(">");
                if (i == 0) {
                    i2 = 2131230878;
                } else if (i == 1) {
                    i2 = 2131232239;
                } else if (i == 2) {
                    i2 = 2131232238;
                } else {
                    return "";
                }
                Drawable mutate = a.b.getDrawable(i2).mutate();
                if (i == 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                ip2 ip2Var = new ip2(i3, mutate);
                if (i == 1 || i == 2) {
                    ip2Var.I = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(ip2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = bb7Var.k;
            if (message2.saved_peer_id != null) {
                if (bb7Var.Q1() >= 0) {
                    user2 = mj7.s1(glc.t0).X1(Long.valueOf(bb7Var.Q1()));
                    chat = null;
                } else if (bb7Var.Q1() < 0) {
                    chat = mj7.s1(glc.t0).M0(Long.valueOf(-bb7Var.Q1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = mj7.s1(glc.t0).X1(Long.valueOf(bb7Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (bb7Var.k.from_id.chat_id != 0) {
                    chat = mj7.s1(glc.t0).M0(Long.valueOf(bb7Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (bb7Var.k.from_id.channel_id != 0) {
                        chat = mj7.s1(glc.t0).M0(Long.valueOf(bb7Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (bb7Var.k.peer_id.channel_id != 0) {
                    chat2 = mj7.s1(glc.t0).M0(Long.valueOf(bb7Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (bb7Var.k.peer_id.chat_id != 0) {
                        chat2 = mj7.s1(glc.t0).M0(Long.valueOf(bb7Var.k.peer_id.chat_id));
                    } else {
                        chat2 = null;
                    }
                }
                if (!bf2.V(chat2) && !z) {
                    chat2 = null;
                }
                user2 = user;
            }
            if (user2 != null) {
                if (chat2 != null) {
                    CharSequence charSequence2 = chat2.title;
                    if (bf2.c0(chat2) && (f2 = mj7.s1(glc.t0).j4.f(chat2.id, bb7.c2(bb7Var.K1, bb7Var.k, true, false))) != null) {
                        charSequence2 = ps4.j(f2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = ry3.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = tlc.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(ry3.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = tlc.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = ry3.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (bf2.c0(chat) && (f = mj7.s1(glc.t0).j4.f(chat.id, bb7.c2(bb7Var.K1, bb7Var.k, true, false))) != null) {
                    charSequence3 = ps4.j(f, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = ry3.m(charSequence3, fontMetricsInt, false, null, 0);
            }
            if (charSequence != null) {
                return charSequence;
            }
            return "";
        }
        return "";
    }

    public final void a() {
        int i;
        float f = this.a.e;
        qk4 qk4Var = this.n0;
        qk4Var.setTranslationY((1.0f - f) * (-bm.M(24.0f)));
        qk4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        qk4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.Y6));
        hashSet.add(Integer.valueOf(eyb.Z6));
        hashSet.add(Integer.valueOf(eyb.e7));
        hashSet.add(Integer.valueOf(eyb.N8));
        hashSet.add(Integer.valueOf(eyb.W8));
        hashSet.add(Integer.valueOf(eyb.X8));
        hashSet.add(Integer.valueOf(eyb.w9));
        hashSet.add(Integer.valueOf(eyb.v9));
        hashSet.add(Integer.valueOf(eyb.t9));
        hashSet.add(Integer.valueOf(eyb.u9));
        hashSet.add(Integer.valueOf(eyb.s9));
        hashSet.add(Integer.valueOf(eyb.r9));
        hashSet.add(Integer.valueOf(eyb.q9));
        hashSet.add(Integer.valueOf(eyb.p9));
        hashSet.add(Integer.valueOf(eyb.o9));
        hashSet.add(Integer.valueOf(eyb.n9));
        hashSet.add(Integer.valueOf(eyb.m9));
        hashSet.add(Integer.valueOf(eyb.k9));
        hashSet.add(Integer.valueOf(eyb.j9));
        hashSet.add(Integer.valueOf(eyb.d9));
        hashSet.add(Integer.valueOf(eyb.g9));
        hashSet.add(Integer.valueOf(eyb.a9));
        hashSet.add(Integer.valueOf(eyb.c9));
        hashSet.add(Integer.valueOf(eyb.T8));
        hashSet.add(Integer.valueOf(eyb.R8));
        hashSet.add(Integer.valueOf(eyb.V8));
        hashSet.add(Integer.valueOf(eyb.U8));
        hashSet.add(Integer.valueOf(eyb.Q8));
        hashSet.add(Integer.valueOf(eyb.P8));
        hashSet.add(Integer.valueOf(eyb.O8));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.si));
        hashSet.add(Integer.valueOf(eyb.ti));
        hashSet.add(Integer.valueOf(eyb.E6));
        hashSet.add(Integer.valueOf(eyb.D6));
        hashSet.add(Integer.valueOf(eyb.t6));
        hashSet.add(Integer.valueOf(eyb.kj));
        hashSet.add(Integer.valueOf(eyb.ri));
        hashSet.add(Integer.valueOf(eyb.u6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zk4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.n4) {
            cv cvVar = this.b;
            int childCount = cvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (cvVar.getChildAt(i3) instanceof ki3) {
                    ((ki3) cvVar.getChildAt(i3)).i0(0, true);
                }
                cvVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, bb7 bb7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (bb7Var != null) {
            if (this.p0.u()) {
                this.p0.i(bb7Var, view, i2);
            } else if (view instanceof ki3) {
                this.p0.p(bb7Var);
            } else {
                byte b = this.E.d;
                lk4 lk4Var = this.h0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.M;
                if (b == 0) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, lk4Var);
                    this.S = PhotoViewer.r0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof joa) {
                            joa joaVar = (joa) view;
                            TLRPC.Document F0 = bb7Var.F0();
                            if (joaVar.H) {
                                if (bb7Var.x()) {
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(bb7Var);
                                    if (indexOf < 0) {
                                        ArrayList t = jo4.t(bb7Var);
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        PhotoViewer.r0().n1(t, 0, 0L, 0L, 0L, lk4Var);
                                        this.S = PhotoViewer.r0().c;
                                        return;
                                    }
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, lk4Var);
                                    this.S = PhotoViewer.r0().c;
                                    return;
                                }
                                bm.t2(bb7Var, this.L, eVar);
                            } else if (!joaVar.G) {
                                bb7 message = joaVar.getMessage();
                                message.P = true;
                                xf4.H(k5.a(glc.t0).a).Z(F0, message, 0, 0);
                                joaVar.f(true);
                            } else {
                                xf4.H(k5.a(glc.t0).a).g(F0);
                                joaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = bb7Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(bb7Var) == null) {
                                        eVar.createArticleViewer(false).L(bb7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    ky3.D0(this.M, bb7Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((moa) view).F;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            cg4.g(e, true);
                        }
                    }
                } else if (view instanceof foa) {
                    ((foa) view).a();
                }
            }
        }
    }

    public final void f(bb7 bb7Var, View view, int i) {
        if (!this.p0.u()) {
            this.p0.h();
        }
        if (this.p0.u()) {
            this.p0.i(bb7Var, view, i);
        }
    }

    public final void g(String str) {
        if (bm.G3(str)) {
            dk.n0(this.M, str, true, true);
        } else {
            v11.u(this.L, str);
        }
    }

    public ArrayList<izb> getThemeDescriptions() {
        ArrayList<izb> arrayList = new ArrayList<>();
        arrayList.add(new izb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.b5));
        arrayList.add(new izb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.U6));
        int i = eyb.c7;
        cv cvVar = this.b;
        arrayList.add(new izb(cvVar, 8192, new Class[]{joa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i));
        int i2 = eyb.e7;
        arrayList.add(new izb(cvVar, 16384, new Class[]{joa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(cvVar, 8, new Class[]{joa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (hzb) null, eyb.ij));
        arrayList.add(new izb(cvVar, 0, new Class[]{nh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (hzb) null, eyb.b6));
        arrayList.add(new izb(cvVar, 8192, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(cvVar, 16384, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(cvVar, 8192, new Class[]{moa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(cvVar, 16384, new Class[]{moa.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i2));
        xcb xcbVar = this.c;
        arrayList.add(new izb(xcbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.A6));
        arrayList.add(new izb(xcbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.s6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final ql4 ql4Var, final boolean z, String str, boolean z2) {
        final String str2;
        byte b;
        boolean z3;
        boolean z4;
        ArrayList arrayList;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        Locale locale = Locale.ENGLISH;
        if (ql4Var == null) {
            b = -1;
        } else {
            b = ql4Var.d;
        }
        final String str3 = j + j2 + j3 + j4 + ((int) b) + str2 + z;
        String str4 = this.y;
        if (str4 != null && str4.equals(str3)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 && z2) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.E = ql4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        ik4 ik4Var = this.e;
        if (ik4Var != null) {
            bm.r(ik4Var);
        }
        ex3 ex3Var = this.g0;
        bm.r(ex3Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.e0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.d0;
            xcb xcbVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (ql4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
                if (!z2 || arrayList4.isEmpty()) {
                    arrayList = arrayList4;
                } else {
                    return;
                }
            } else {
                arrayList4.clear();
                this.n.clear();
                this.r.clear();
                this.N = true;
                xcbVar.setVisibility(0);
                dg9 dg9Var = this.d;
                if (dg9Var != null) {
                    dg9Var.f();
                }
                this.Q++;
                cv cvVar = this.b;
                if (cvVar.getPinnedHeader() != null) {
                    arrayList = arrayList4;
                    cvVar.getPinnedHeader().setAlpha(0.0f);
                } else {
                    arrayList = arrayList4;
                }
                arrayList3.clear();
                arrayList2.clear();
                if (!z4) {
                    return;
                }
            }
            this.N = true;
            dg9 dg9Var2 = this.d;
            if (dg9Var2 != null) {
                dg9Var2.f();
            }
            if (!z5) {
                ex3Var.run();
                xcbVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                pk4 pk4Var = this.i0;
                if (pk4Var != null) {
                    ((tj3) pk4Var).i(false, null, null, false);
                }
            }
            final int i = this.Q + 1;
            this.Q = i;
            final int i2 = glc.t0;
            ?? r0 = new Runnable() {
                @Override
                public final void run() {
                    long j6;
                    int i3;
                    int i4;
                    long j7;
                    int i5;
                    int i6;
                    TLRPC.MessagesFilter messagesFilter;
                    TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal;
                    TLRPC.MessagesFilter messagesFilter2;
                    final zk4 zk4Var = zk4.this;
                    ArrayList arrayList5 = zk4Var.f;
                    final long j8 = j;
                    int i7 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    String str5 = str2;
                    final ql4 ql4Var2 = ql4Var;
                    int i8 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i7 != 0 && j9 == 0) {
                        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                        tL_messages_search.q = str5;
                        tL_messages_search.limit = 20;
                        if (ql4Var2 == null) {
                            messagesFilter2 = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter2 = ql4Var2.e;
                        }
                        tL_messages_search.filter = messagesFilter2;
                        tL_messages_search.peer = mj7.s1(k5.a(i8).a).j1(j8);
                        if (j10 > 0) {
                            tL_messages_search.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            tL_messages_search.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(zk4Var.x) && !arrayList5.isEmpty()) {
                                tL_messages_search.offset_id = ((bb7) o40.h(1, arrayList5)).f1();
                                i3 = i8;
                                j7 = j10;
                                tL_messages_searchGlobal = tL_messages_search;
                            }
                        } else {
                            str5 = str5;
                        }
                        tL_messages_search.offset_id = 0;
                        i3 = i8;
                        j7 = j10;
                        tL_messages_searchGlobal = tL_messages_search;
                    } else {
                        boolean isEmpty = TextUtils.isEmpty(str5);
                        boolean z7 = z;
                        if (!isEmpty) {
                            ArrayList arrayList7 = new ArrayList();
                            j7 = j10;
                            i5 = 20;
                            j6 = j11;
                            i3 = i8;
                            i6 = 1;
                            am7.a0(i8).P0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
                            i4 = z7 ? 1 : 0;
                            arrayList6 = arrayList7;
                        } else {
                            j6 = j11;
                            i3 = i8;
                            i4 = z7 ? 1 : 0;
                            j7 = j10;
                            i5 = 20;
                            i6 = 1;
                        }
                        TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = new TLRPC.TL_messages_searchGlobal();
                        tL_messages_searchGlobal2.limit = i5;
                        tL_messages_searchGlobal2.q = str5;
                        if (ql4Var2 == null) {
                            messagesFilter = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter = ql4Var2.e;
                        }
                        tL_messages_searchGlobal2.filter = messagesFilter;
                        tL_messages_searchGlobal2.community = mj7.s1(i3).h1(j9);
                        if (j7 > 0) {
                            tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tL_messages_searchGlobal2.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(zk4Var.x) && !arrayList5.isEmpty()) {
                            bb7 bb7Var = (bb7) o40.h(i6, arrayList5);
                            tL_messages_searchGlobal2.offset_id = bb7Var.f1();
                            tL_messages_searchGlobal2.offset_rate = zk4Var.w;
                            tL_messages_searchGlobal2.offset_peer = mj7.s1(i3).j1(bb7.C1(bb7Var.k.peer_id));
                        } else {
                            tL_messages_searchGlobal2.offset_rate = 0;
                            tL_messages_searchGlobal2.offset_id = 0;
                            tL_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        }
                        tL_messages_searchGlobal2.flags |= i6;
                        tL_messages_searchGlobal2.folder_id = i4;
                        tL_messages_searchGlobal = tL_messages_searchGlobal2;
                    }
                    final ArrayList arrayList8 = arrayList6;
                    zk4Var.x = str5;
                    zk4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    sl4.I1(zk4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i9 = i;
                    final String str6 = str5;
                    final int i10 = i3;
                    final long j12 = j7;
                    connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new smc() {
                        @Override
                        public final void a(Object obj, Object obj2) {
                            final TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) obj;
                            final TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            final ArrayList arrayList10 = new ArrayList();
                            final int i11 = i10;
                            final String str7 = str6;
                            if (tL_error == null) {
                                int size = messages_messages.messages.size();
                                for (int i12 = 0; i12 < size; i12++) {
                                    bb7 bb7Var2 = new bb7(i11, messages_messages.messages.get(i12), false, true);
                                    bb7Var2.O5(str7, true);
                                    arrayList10.add(bb7Var2);
                                }
                            }
                            final zk4 zk4Var2 = zk4.this;
                            final int i13 = i9;
                            final boolean z8 = z6;
                            final ql4 ql4Var3 = ql4Var2;
                            final long j13 = j8;
                            final long j14 = j12;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            bm.f3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.kk4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            bm.g3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            mk4 mk4Var = this.l0;
            if (ql4Var == null) {
                mk4Var.setViewType(1);
                return;
            }
            byte b2 = ql4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.J)) {
                    mk4Var.setViewType(1);
                } else {
                    mk4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                mk4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    mk4Var.setViewType(5);
                }
            } else {
                mk4Var.setViewType(4);
            }
        }
    }

    public final void i(pk4 pk4Var, boolean z) {
        this.i0 = pk4Var;
        if (z && pk4Var != null) {
            ArrayList arrayList = this.d0;
            if (!arrayList.isEmpty()) {
                ((tj3) pk4Var).i(false, arrayList, this.e0, this.f0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.s0 = z;
        setPadding(0, i, 0, i2);
        cv cvVar = this.b;
        if (z) {
            cvVar.x1(0, i, 0, i2);
        } else {
            cvVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) cvVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.s0 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = glc.t0;
        this.r0 = i;
        sv7.f(i).b(this, sv7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.r0).n(this, sv7.n4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dg9 dg9Var;
        byte b = this.s;
        byte b2 = 3;
        if (bm.R1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (dg9Var = this.d) == this.V) {
            this.s0 = true;
            dg9Var.f();
            this.s0 = false;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.s0) {
            return;
        }
        super.requestLayout();
    }

    public void setBlurredBackgroundDrawableFactory(tm0 tm0Var) {
        xm0 xm0Var = new xm0(null);
        xm0Var.e = new g10((byte) 17);
        xm0Var.d(385875968, 402653183);
        xm0Var.c(385875968, 402653183);
        xm0Var.b(0, 0);
        xm0Var.f = 1.0f;
        xm0Var.h = 1.0f;
        qk4 qk4Var = this.n0;
        rm0 c = tm0Var.c(qk4Var, xm0Var, false);
        qk4Var.b = c;
        c.s(bm.M(11.5f));
        qk4Var.b.r(bm.M(5.0f));
    }

    public void setChatPreviewDelegate(g6a g6aVar) {
        this.j0 = g6aVar;
    }

    public void setUiCallback(yk4 yk4Var) {
        this.p0 = yk4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override
    public final void updateColors() {
        try {
            qk4 qk4Var = this.n0;
            if (qk4Var != null) {
                qk4Var.updateColors();
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void E(float f, int i) {
    }
}
