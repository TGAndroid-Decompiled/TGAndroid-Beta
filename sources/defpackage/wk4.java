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
public final class wk4 extends FrameLayout implements oxb, kv7, nb4 {
    public static final SpannableStringBuilder[] t0 = new SpannableStringBuilder[3];
    public nl4 E;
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
    public final ok4 T;
    public final pk4 U;
    public final uk4 V;
    public final rk4 W;
    public final on0 a;
    public final tk4 a0;
    public final cv b;
    public final rk4 b0;
    public final tcb c;
    public final rk4 c0;
    public zf9 d;
    public final ArrayList d0;
    public fk4 e;
    public final ArrayList e0;
    public final ArrayList f;
    public boolean f0;
    public final bx3 g0;
    public final SparseArray h;
    public final ik4 h0;
    public mk4 i0;
    public c6a j0;
    public final lb6 k0;
    public final jk4 l0;
    public final qo m0;
    public final ArrayList n;
    public final nk4 n0;
    public final ty3 o0;
    public vk4 p0;
    public boolean q0;
    public final HashMap r;
    public int r0;
    public byte s;
    public boolean s0;
    public int w;
    public String x;
    public String y;

    public wk4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new on0(0, this, f73.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.T = new ok4(0, 0L);
        this.d0 = new ArrayList();
        this.e0 = new ArrayList();
        this.g0 = new bx3(this, (byte) 5);
        this.h0 = new ik4(this);
        this.m0 = new qo((int[]) null);
        this.o0 = new ty3(this, (byte) 26);
        this.M = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.L = parentActivity;
        xyb.h(vxb.X5, null, this);
        cv cvVar = new cv((byte) 20, parentActivity, this);
        this.b = cvVar;
        cvVar.setOnItemClickListener(new u(this, (byte) 29));
        cvVar.setOnItemLongClickListener(new t64(this));
        lb6 lb6Var = new lb6();
        this.k0 = lb6Var;
        cvVar.setLayoutManager(lb6Var);
        jk4 jk4Var = new jk4((byte) 0, parentActivity, this);
        this.l0 = jk4Var;
        addView(jk4Var);
        addView(cvVar);
        cvVar.setSectionsType(2);
        cvVar.setSkipDrawSection(true);
        cvVar.setOnScrollListener(new kk4(this));
        nk4 nk4Var = new nk4(parentActivity);
        this.n0 = nk4Var;
        String u = fi6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(nk4Var.c, u)) {
            nk4Var.c = u;
            nk4Var.a.t(u, true, true);
        }
        addView(nk4Var, x2f.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.U = new pk4(this);
        this.V = new uk4(this, getContext());
        this.W = new rk4(this, getContext(), 1);
        this.a0 = new tk4(this, getContext());
        this.b0 = new rk4(this, getContext(), 4);
        this.c0 = new rk4(this, getContext(), 2);
        tcb tcbVar = new tcb(parentActivity, jk4Var, 1, null);
        this.c = tcbVar;
        addView(tcbVar);
        cvVar.setEmptyView(tcbVar);
        tcbVar.setVisibility(8);
        a();
    }

    public static CharSequence b(xa7 xa7Var, boolean z) {
        return c(xa7Var, z, 0, null);
    }

    public static CharSequence c(xa7 xa7Var, boolean z, int i, TextPaint textPaint) {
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
        if (xa7Var != null && (message = xa7Var.k) != null) {
            if (xa7.c4(message)) {
                z99 c = aa9.f(xa7Var.K1).c(xa7.J1(xa7Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (xa7Var.s4()) {
                if (xa7Var.b1) {
                    return fi6.M0(2131744818, null);
                }
                if (xa7Var.U0) {
                    return fi6.M0(2131744819, null);
                }
                return fi6.M0(2131744820, null);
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
            TLRPC.Message message2 = xa7Var.k;
            if (message2.saved_peer_id != null) {
                if (xa7Var.Q1() >= 0) {
                    user2 = ij7.s1(wkc.t0).X1(Long.valueOf(xa7Var.Q1()));
                    chat = null;
                } else if (xa7Var.Q1() < 0) {
                    chat = ij7.s1(wkc.t0).M0(Long.valueOf(-xa7Var.Q1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = ij7.s1(wkc.t0).X1(Long.valueOf(xa7Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (xa7Var.k.from_id.chat_id != 0) {
                    chat = ij7.s1(wkc.t0).M0(Long.valueOf(xa7Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (xa7Var.k.from_id.channel_id != 0) {
                        chat = ij7.s1(wkc.t0).M0(Long.valueOf(xa7Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (xa7Var.k.peer_id.channel_id != 0) {
                    chat2 = ij7.s1(wkc.t0).M0(Long.valueOf(xa7Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (xa7Var.k.peer_id.chat_id != 0) {
                        chat2 = ij7.s1(wkc.t0).M0(Long.valueOf(xa7Var.k.peer_id.chat_id));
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
                    if (bf2.c0(chat2) && (f2 = ij7.s1(wkc.t0).j4.f(chat2.id, xa7.c2(xa7Var.K1, xa7Var.k, true, false))) != null) {
                        charSequence2 = ms4.j(f2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = oy3.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = klc.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(oy3.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = klc.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = oy3.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (bf2.c0(chat) && (f = ij7.s1(wkc.t0).j4.f(chat.id, xa7.c2(xa7Var.K1, xa7Var.k, true, false))) != null) {
                    charSequence3 = ms4.j(f, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = oy3.m(charSequence3, fontMetricsInt, false, null, 0);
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
        nk4 nk4Var = this.n0;
        nk4Var.setTranslationY((1.0f - f) * (-bm.M(24.0f)));
        nk4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        nk4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.Y6));
        hashSet.add(Integer.valueOf(vxb.Z6));
        hashSet.add(Integer.valueOf(vxb.e7));
        hashSet.add(Integer.valueOf(vxb.N8));
        hashSet.add(Integer.valueOf(vxb.W8));
        hashSet.add(Integer.valueOf(vxb.X8));
        hashSet.add(Integer.valueOf(vxb.w9));
        hashSet.add(Integer.valueOf(vxb.v9));
        hashSet.add(Integer.valueOf(vxb.t9));
        hashSet.add(Integer.valueOf(vxb.u9));
        hashSet.add(Integer.valueOf(vxb.s9));
        hashSet.add(Integer.valueOf(vxb.r9));
        hashSet.add(Integer.valueOf(vxb.q9));
        hashSet.add(Integer.valueOf(vxb.p9));
        hashSet.add(Integer.valueOf(vxb.o9));
        hashSet.add(Integer.valueOf(vxb.n9));
        hashSet.add(Integer.valueOf(vxb.m9));
        hashSet.add(Integer.valueOf(vxb.k9));
        hashSet.add(Integer.valueOf(vxb.j9));
        hashSet.add(Integer.valueOf(vxb.d9));
        hashSet.add(Integer.valueOf(vxb.g9));
        hashSet.add(Integer.valueOf(vxb.a9));
        hashSet.add(Integer.valueOf(vxb.c9));
        hashSet.add(Integer.valueOf(vxb.T8));
        hashSet.add(Integer.valueOf(vxb.R8));
        hashSet.add(Integer.valueOf(vxb.V8));
        hashSet.add(Integer.valueOf(vxb.U8));
        hashSet.add(Integer.valueOf(vxb.Q8));
        hashSet.add(Integer.valueOf(vxb.P8));
        hashSet.add(Integer.valueOf(vxb.O8));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.si));
        hashSet.add(Integer.valueOf(vxb.ti));
        hashSet.add(Integer.valueOf(vxb.E6));
        hashSet.add(Integer.valueOf(vxb.D6));
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.kj));
        hashSet.add(Integer.valueOf(vxb.ri));
        hashSet.add(Integer.valueOf(vxb.u6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wk4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.n4) {
            cv cvVar = this.b;
            int childCount = cvVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (cvVar.getChildAt(i3) instanceof ji3) {
                    ((ji3) cvVar.getChildAt(i3)).i0(0, true);
                }
                cvVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, xa7 xa7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (xa7Var != null) {
            if (this.p0.u()) {
                this.p0.i(xa7Var, view, i2);
            } else if (view instanceof ji3) {
                this.p0.p(xa7Var);
            } else {
                byte b = this.E.d;
                ik4 ik4Var = this.h0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.M;
                if (b == 0) {
                    PhotoViewer.r0().T1(null, eVar, null);
                    PhotoViewer.r0().n1(arrayList, i, 0L, 0L, 0L, ik4Var);
                    this.S = PhotoViewer.r0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof foa) {
                            foa foaVar = (foa) view;
                            TLRPC.Document F0 = xa7Var.F0();
                            if (foaVar.H) {
                                if (xa7Var.x()) {
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(xa7Var);
                                    if (indexOf < 0) {
                                        ArrayList t = go4.t(xa7Var);
                                        PhotoViewer.r0().T1(null, eVar, null);
                                        PhotoViewer.r0().n1(t, 0, 0L, 0L, 0L, ik4Var);
                                        this.S = PhotoViewer.r0().c;
                                        return;
                                    }
                                    PhotoViewer.r0().T1(null, eVar, null);
                                    PhotoViewer.r0().n1(arrayList, indexOf, 0L, 0L, 0L, ik4Var);
                                    this.S = PhotoViewer.r0().c;
                                    return;
                                }
                                bm.t2(xa7Var, this.L, eVar);
                            } else if (!foaVar.G) {
                                xa7 message = foaVar.getMessage();
                                message.P = true;
                                uf4.H(k5.a(wkc.t0).a).Z(F0, message, 0, 0);
                                foaVar.f(true);
                            } else {
                                uf4.H(k5.a(wkc.t0).a).g(F0);
                                foaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = xa7Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.I1;
                                    if (launchActivity == null || launchActivity.O() == null || LaunchActivity.I1.O().k(xa7Var) == null) {
                                        eVar.createArticleViewer(false).L(xa7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    hy3.D0(this.M, xa7Var, this.h0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((ioa) view).F;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                    }
                } else if (view instanceof boa) {
                    ((boa) view).a();
                }
            }
        }
    }

    public final void f(xa7 xa7Var, View view, int i) {
        if (!this.p0.u()) {
            this.p0.h();
        }
        if (this.p0.u()) {
            this.p0.i(xa7Var, view, i);
        }
    }

    public final void g(String str) {
        if (bm.G3(str)) {
            dk.n0(this.M, str, true, true);
        } else {
            v11.u(this.L, str);
        }
    }

    public ArrayList<zyb> getThemeDescriptions() {
        ArrayList<zyb> arrayList = new ArrayList<>();
        arrayList.add(new zyb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.b5));
        arrayList.add(new zyb(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.U6));
        int i = vxb.c7;
        cv cvVar = this.b;
        arrayList.add(new zyb(cvVar, 8192, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i));
        int i2 = vxb.e7;
        arrayList.add(new zyb(cvVar, 16384, new Class[]{foa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(cvVar, 8, new Class[]{foa.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (yyb) null, vxb.ij));
        arrayList.add(new zyb(cvVar, 0, new Class[]{kh6.class}, new String[]{"progressBar"}, (Drawable[]) null, (yyb) null, vxb.b6));
        arrayList.add(new zyb(cvVar, 8192, new Class[]{boa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(cvVar, 16384, new Class[]{boa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(cvVar, 8192, new Class[]{ioa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(cvVar, 16384, new Class[]{ioa.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i2));
        tcb tcbVar = this.c;
        arrayList.add(new zyb(tcbVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.A6));
        arrayList.add(new zyb(tcbVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.s6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final nl4 nl4Var, final boolean z, String str, boolean z2) {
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
        if (nl4Var == null) {
            b = -1;
        } else {
            b = nl4Var.d;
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
        this.E = nl4Var;
        this.F = j;
        this.G = j2;
        this.I = j3;
        this.H = j4;
        this.J = str2;
        this.K = z;
        fk4 fk4Var = this.e;
        if (fk4Var != null) {
            bm.r(fk4Var);
        }
        bx3 bx3Var = this.g0;
        bm.r(bx3Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.e0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.d0;
            tcb tcbVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (nl4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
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
                tcbVar.setVisibility(0);
                zf9 zf9Var = this.d;
                if (zf9Var != null) {
                    zf9Var.f();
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
            zf9 zf9Var2 = this.d;
            if (zf9Var2 != null) {
                zf9Var2.f();
            }
            if (!z5) {
                bx3Var.run();
                tcbVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                mk4 mk4Var = this.i0;
                if (mk4Var != null) {
                    ((sj3) mk4Var).i(false, null, null, false);
                }
            }
            final int i = this.Q + 1;
            this.Q = i;
            final int i2 = wkc.t0;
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
                    final wk4 wk4Var = wk4.this;
                    ArrayList arrayList5 = wk4Var.f;
                    final long j8 = j;
                    int i7 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    String str5 = str2;
                    final nl4 nl4Var2 = nl4Var;
                    int i8 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i7 != 0 && j9 == 0) {
                        TLRPC.TL_messages_search tL_messages_search = new TLRPC.TL_messages_search();
                        tL_messages_search.q = str5;
                        tL_messages_search.limit = 20;
                        if (nl4Var2 == null) {
                            messagesFilter2 = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter2 = nl4Var2.e;
                        }
                        tL_messages_search.filter = messagesFilter2;
                        tL_messages_search.peer = ij7.s1(k5.a(i8).a).j1(j8);
                        if (j10 > 0) {
                            tL_messages_search.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            tL_messages_search.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(wk4Var.x) && !arrayList5.isEmpty()) {
                                tL_messages_search.offset_id = ((xa7) o40.h(1, arrayList5)).f1();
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
                            wl7.a0(i8).O0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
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
                        if (nl4Var2 == null) {
                            messagesFilter = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter = nl4Var2.e;
                        }
                        tL_messages_searchGlobal2.filter = messagesFilter;
                        tL_messages_searchGlobal2.community = ij7.s1(i3).h1(j9);
                        if (j7 > 0) {
                            tL_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tL_messages_searchGlobal2.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(wk4Var.x) && !arrayList5.isEmpty()) {
                            xa7 xa7Var = (xa7) o40.h(i6, arrayList5);
                            tL_messages_searchGlobal2.offset_id = xa7Var.f1();
                            tL_messages_searchGlobal2.offset_rate = wk4Var.w;
                            tL_messages_searchGlobal2.offset_peer = ij7.s1(i3).j1(xa7.C1(xa7Var.k.peer_id));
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
                    wk4Var.x = str5;
                    wk4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    pl4.I1(wk4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i9 = i;
                    final String str6 = str5;
                    final int i10 = i3;
                    final long j12 = j7;
                    connectionsManager.sendRequestTyped(tL_messages_searchGlobal, new jmc() {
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
                                    xa7 xa7Var2 = new xa7(i11, messages_messages.messages.get(i12), false, true);
                                    xa7Var2.O5(str7, true);
                                    arrayList10.add(xa7Var2);
                                }
                            }
                            final wk4 wk4Var2 = wk4.this;
                            final int i13 = i9;
                            final boolean z8 = z6;
                            final nl4 nl4Var3 = nl4Var2;
                            final long j13 = j8;
                            final long j14 = j12;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            bm.f3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.hk4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            bm.g3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            jk4 jk4Var = this.l0;
            if (nl4Var == null) {
                jk4Var.setViewType(1);
                return;
            }
            byte b2 = nl4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.J)) {
                    jk4Var.setViewType(1);
                } else {
                    jk4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                jk4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    jk4Var.setViewType(5);
                }
            } else {
                jk4Var.setViewType(4);
            }
        }
    }

    public final void i(mk4 mk4Var, boolean z) {
        this.i0 = mk4Var;
        if (z && mk4Var != null) {
            ArrayList arrayList = this.d0;
            if (!arrayList.isEmpty()) {
                ((sj3) mk4Var).i(false, arrayList, this.e0, this.f0);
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
        int i = wkc.t0;
        this.r0 = i;
        ov7.f(i).b(this, ov7.n4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.r0).n(this, ov7.n4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        zf9 zf9Var;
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
        if (b != b2 && (zf9Var = this.d) == this.V) {
            this.s0 = true;
            zf9Var.f();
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
        nk4 nk4Var = this.n0;
        rm0 c = tm0Var.c(nk4Var, xm0Var, false);
        nk4Var.b = c;
        c.s(bm.M(11.5f));
        nk4Var.b.r(bm.M(5.0f));
    }

    public void setChatPreviewDelegate(c6a c6aVar) {
        this.j0 = c6aVar;
    }

    public void setUiCallback(vk4 vk4Var) {
        this.p0 = vk4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.q0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            nk4 nk4Var = this.n0;
            if (nk4Var != null) {
                nk4Var.updateColors();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override
    public final void F(float f, int i) {
    }
}
