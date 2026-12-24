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
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_messages_searchGlobal;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
public final class xp4 extends FrameLayout implements e8c, f38, hg4 {
    public static final SpannableStringBuilder[] w0 = new SpannableStringBuilder[3];
    public nq4 H;
    public long I;
    public long J;
    public long K;
    public long L;
    public String M;
    public boolean N;
    public final Activity O;
    public final e P;
    public boolean Q;
    public boolean R;
    public int S;
    public int T;
    public String U;
    public int V;
    public final op4 W;
    public final fp0 a;
    public final pp4 a0;
    public final ew b;
    public final vp4 b0;
    public final omb c;
    public final rp4 c0;
    public to9 d;
    public final tp4 d0;
    public fp4 e;
    public final rp4 e0;
    public final ArrayList f;
    public final rp4 f0;
    public final ArrayList g0;
    public final SparseArray h;
    public final ArrayList h0;
    public boolean i0;
    public final z04 j0;
    public final ip4 k0;
    public mp4 l0;
    public ofa m0;
    public final ArrayList n;
    public final di6 n0;
    public final jp4 o0;
    public final rp p0;
    public final np4 q0;
    public final HashMap r;
    public final dp4 r0;
    public byte s;
    public wp4 s0;
    public boolean t0;
    public int u0;
    public boolean v0;
    public int w;
    public String x;
    public String y;

    public xp4(e eVar) {
        super(eVar.getParentActivity());
        this.a = new fp0(0, this, m93.h, 380L, false);
        this.f = new ArrayList();
        this.h = new SparseArray();
        this.n = new ArrayList();
        this.r = new HashMap();
        this.s = (byte) 3;
        this.W = new op4(0, 0L);
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.j0 = new z04(this, (byte) 5);
        this.k0 = new ip4(this);
        this.p0 = new rp((int[]) null);
        this.r0 = new dp4(this, (byte) 0);
        this.P = eVar;
        Activity parentActivity = eVar.getParentActivity();
        this.O = parentActivity;
        n9c.h(l8c.X5, null, this);
        ew ewVar = new ew((byte) 19, parentActivity, this);
        this.b = ewVar;
        ewVar.setOnItemClickListener(new ep4(this, (byte) 0));
        ewVar.setOnItemLongClickListener(new ei3(this));
        di6 di6Var = new di6();
        this.n0 = di6Var;
        ewVar.setLayoutManager(di6Var);
        jp4 jp4Var = new jp4((byte) 0, parentActivity, this);
        this.o0 = jp4Var;
        addView(jp4Var);
        addView(ewVar);
        ewVar.setSectionsType(2);
        ewVar.setSkipDrawSection(true);
        ewVar.setOnScrollListener(new kp4(this));
        np4 np4Var = new np4(parentActivity);
        this.q0 = np4Var;
        String u = xo6.u((int) (System.currentTimeMillis() / 1000), false);
        if (!TextUtils.equals(np4Var.c, u)) {
            np4Var.c = u;
            np4Var.a.t(u, true, true);
        }
        addView(np4Var, mgf.d(-1, 33.0f, 49, 0.0f, -2.0f, 0.0f, 0.0f));
        this.a0 = new pp4(this);
        this.b0 = new vp4(this, getContext());
        this.c0 = new rp4(this, getContext(), 1);
        this.d0 = new tp4(this, getContext());
        this.e0 = new rp4(this, getContext(), 4);
        this.f0 = new rp4(this, getContext(), 2);
        omb ombVar = new omb(parentActivity, jp4Var, 1, null);
        this.c = ombVar;
        addView(ombVar);
        ewVar.setEmptyView(ombVar);
        ombVar.setVisibility(8);
        a();
    }

    public static CharSequence b(fi7 fi7Var, boolean z) {
        return c(fi7Var, z, 0, null);
    }

    public static CharSequence c(fi7 fi7Var, boolean z, int i, TextPaint textPaint) {
        TLRPC.Message message;
        TLRPC.User user;
        TLRPC.Chat chat;
        TLRPC.Chat chat2;
        TLRPC.User user2;
        Paint.FontMetricsInt fontMetricsInt;
        TLRPC.TL_forumTopic g;
        Paint.FontMetricsInt fontMetricsInt2;
        Paint.FontMetricsInt fontMetricsInt3;
        Paint.FontMetricsInt fontMetricsInt4;
        TLRPC.TL_forumTopic g2;
        int i2;
        int i3;
        if (fi7Var != null && (message = fi7Var.k) != null) {
            if (fi7.m4(message)) {
                ui9 c = vi9.f(fi7Var.K1).c(fi7.M1(fi7Var.k));
                if (c != null) {
                    return c.b;
                }
                return "";
            }
            CharSequence charSequence = null;
            if (fi7Var.C4()) {
                if (fi7Var.b1) {
                    return xo6.M0(2131744708, null);
                }
                if (fi7Var.U0) {
                    return xo6.M0(2131744709, null);
                }
                return xo6.M0(2131744710, null);
            }
            SpannableStringBuilder[] spannableStringBuilderArr = w0;
            if (spannableStringBuilderArr[i] == null) {
                spannableStringBuilderArr[i] = new SpannableStringBuilder(">");
                if (i == 0) {
                    i2 = 2131230879;
                } else if (i == 1) {
                    i2 = 2131232244;
                } else if (i == 2) {
                    i2 = 2131232243;
                } else {
                    return "";
                }
                Drawable mutate = a.b.getDrawable(i2).mutate();
                if (i == 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                pr2 pr2Var = new pr2(i3, mutate);
                if (i == 1 || i == 2) {
                    pr2Var.L = 0.85f;
                }
                SpannableStringBuilder spannableStringBuilder = spannableStringBuilderArr[i];
                spannableStringBuilder.setSpan(pr2Var, 0, spannableStringBuilder.length(), 0);
            }
            TLRPC.Message message2 = fi7Var.k;
            if (message2.saved_peer_id != null) {
                if (fi7Var.W1() >= 0) {
                    user2 = pq7.v1(hwc.w0).a2(Long.valueOf(fi7Var.W1()));
                    chat = null;
                } else if (fi7Var.W1() < 0) {
                    chat = pq7.v1(hwc.w0).N0(Long.valueOf(-fi7Var.W1()));
                    user2 = null;
                    chat2 = null;
                } else {
                    user2 = null;
                    chat = null;
                }
                chat2 = chat;
            } else {
                if (message2.from_id.user_id != 0) {
                    user = pq7.v1(hwc.w0).a2(Long.valueOf(fi7Var.k.from_id.user_id));
                } else {
                    user = null;
                }
                if (fi7Var.k.from_id.chat_id != 0) {
                    chat = pq7.v1(hwc.w0).N0(Long.valueOf(fi7Var.k.peer_id.chat_id));
                } else {
                    chat = null;
                }
                if (chat == null) {
                    if (fi7Var.k.from_id.channel_id != 0) {
                        chat = pq7.v1(hwc.w0).N0(Long.valueOf(fi7Var.k.peer_id.channel_id));
                    } else {
                        chat = null;
                    }
                }
                if (fi7Var.k.peer_id.channel_id != 0) {
                    chat2 = pq7.v1(hwc.w0).N0(Long.valueOf(fi7Var.k.peer_id.channel_id));
                } else {
                    chat2 = null;
                }
                if (chat2 == null) {
                    if (fi7Var.k.peer_id.chat_id != 0) {
                        chat2 = pq7.v1(hwc.w0).N0(Long.valueOf(fi7Var.k.peer_id.chat_id));
                    } else {
                        chat2 = null;
                    }
                }
                if (!hh2.V(chat2) && !z) {
                    chat2 = null;
                }
                user2 = user;
            }
            if (user2 != null) {
                if (chat2 != null) {
                    CharSequence charSequence2 = chat2.title;
                    if (hh2.c0(chat2) && (g2 = pq7.v1(hwc.w0).m4.g(chat2.id, fi7.i2(fi7Var.K1, fi7Var.k, true, false))) != null) {
                        charSequence2 = px4.j(g2, null, null);
                    }
                    if (textPaint == null) {
                        fontMetricsInt3 = null;
                    } else {
                        fontMetricsInt3 = textPaint.getFontMetricsInt();
                    }
                    CharSequence m = u24.m(charSequence2, fontMetricsInt3, false, null, 0);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    String k = uwc.k(user2, true);
                    if (textPaint == null) {
                        fontMetricsInt4 = null;
                    } else {
                        fontMetricsInt4 = textPaint.getFontMetricsInt();
                    }
                    spannableStringBuilder2.append(u24.m(k, fontMetricsInt4, false, null, 0)).append((char) 8202).append((CharSequence) spannableStringBuilderArr[i]).append((char) 8202).append(m);
                    charSequence = spannableStringBuilder2;
                } else {
                    String r = uwc.r(user2);
                    if (textPaint == null) {
                        fontMetricsInt2 = null;
                    } else {
                        fontMetricsInt2 = textPaint.getFontMetricsInt();
                    }
                    charSequence = u24.m(r, fontMetricsInt2, false, null, 0);
                }
            } else if (chat != null) {
                CharSequence charSequence3 = chat.title;
                if (hh2.c0(chat) && (g = pq7.v1(hwc.w0).m4.g(chat.id, fi7.i2(fi7Var.K1, fi7Var.k, true, false))) != null) {
                    charSequence3 = px4.j(g, null, null);
                }
                if (textPaint == null) {
                    fontMetricsInt = null;
                } else {
                    fontMetricsInt = textPaint.getFontMetricsInt();
                }
                charSequence = u24.m(charSequence3, fontMetricsInt, false, null, 0);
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
        np4 np4Var = this.q0;
        np4Var.setTranslationY((1.0f - f) * (-cn.M(24.0f)));
        np4Var.setAlpha(f);
        if (f > 0.0f) {
            i = 0;
        } else {
            i = 4;
        }
        np4Var.setVisibility(i);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.Y6));
        hashSet.add(Integer.valueOf(l8c.Z6));
        hashSet.add(Integer.valueOf(l8c.e7));
        hashSet.add(Integer.valueOf(l8c.N8));
        hashSet.add(Integer.valueOf(l8c.W8));
        hashSet.add(Integer.valueOf(l8c.X8));
        hashSet.add(Integer.valueOf(l8c.w9));
        hashSet.add(Integer.valueOf(l8c.v9));
        hashSet.add(Integer.valueOf(l8c.t9));
        hashSet.add(Integer.valueOf(l8c.u9));
        hashSet.add(Integer.valueOf(l8c.s9));
        hashSet.add(Integer.valueOf(l8c.r9));
        hashSet.add(Integer.valueOf(l8c.q9));
        hashSet.add(Integer.valueOf(l8c.p9));
        hashSet.add(Integer.valueOf(l8c.o9));
        hashSet.add(Integer.valueOf(l8c.n9));
        hashSet.add(Integer.valueOf(l8c.m9));
        hashSet.add(Integer.valueOf(l8c.k9));
        hashSet.add(Integer.valueOf(l8c.j9));
        hashSet.add(Integer.valueOf(l8c.d9));
        hashSet.add(Integer.valueOf(l8c.g9));
        hashSet.add(Integer.valueOf(l8c.a9));
        hashSet.add(Integer.valueOf(l8c.c9));
        hashSet.add(Integer.valueOf(l8c.T8));
        hashSet.add(Integer.valueOf(l8c.R8));
        hashSet.add(Integer.valueOf(l8c.V8));
        hashSet.add(Integer.valueOf(l8c.U8));
        hashSet.add(Integer.valueOf(l8c.Q8));
        hashSet.add(Integer.valueOf(l8c.P8));
        hashSet.add(Integer.valueOf(l8c.O8));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.si));
        hashSet.add(Integer.valueOf(l8c.ti));
        hashSet.add(Integer.valueOf(l8c.E6));
        hashSet.add(Integer.valueOf(l8c.D6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.kj));
        hashSet.add(Integer.valueOf(l8c.ri));
        hashSet.add(Integer.valueOf(l8c.u6));
    }

    public final void d(java.util.ArrayList r12, long r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xp4.d(java.util.ArrayList, long):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.r4) {
            ew ewVar = this.b;
            int childCount = ewVar.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                if (ewVar.getChildAt(i3) instanceof cm3) {
                    ((cm3) ewVar.getChildAt(i3)).g0(0, true);
                }
                ewVar.getChildAt(i3).invalidate();
            }
        }
    }

    public final void e(int i, View view, fi7 fi7Var, int i2) {
        TLRPC.WebPage webPage;
        String str;
        if (fi7Var != null) {
            if (this.s0.r()) {
                this.s0.g(fi7Var, view, i2);
            } else if (view instanceof cm3) {
                this.s0.k(fi7Var);
            } else {
                byte b = this.H.d;
                ip4 ip4Var = this.k0;
                ArrayList arrayList = this.f;
                String str2 = null;
                e eVar = this.P;
                if (b == 0) {
                    PhotoViewer.r0().U1(null, eVar, null);
                    PhotoViewer.r0().o1(arrayList, i, 0L, 0L, 0L, ip4Var);
                    this.V = PhotoViewer.r0().c;
                } else if (b != 3 && b != 5) {
                    if (b == 1) {
                        if (view instanceof aya) {
                            aya ayaVar = (aya) view;
                            TLRPC.Document I0 = fi7Var.I0();
                            if (ayaVar.K) {
                                if (fi7Var.x()) {
                                    PhotoViewer.r0().U1(null, eVar, null);
                                    int indexOf = arrayList.indexOf(fi7Var);
                                    if (indexOf < 0) {
                                        ArrayList r = yz6.r(fi7Var);
                                        PhotoViewer.r0().U1(null, eVar, null);
                                        PhotoViewer.r0().o1(r, 0, 0L, 0L, 0L, ip4Var);
                                        this.V = PhotoViewer.r0().c;
                                        return;
                                    }
                                    PhotoViewer.r0().U1(null, eVar, null);
                                    PhotoViewer.r0().o1(arrayList, indexOf, 0L, 0L, 0L, ip4Var);
                                    this.V = PhotoViewer.r0().c;
                                    return;
                                }
                                cn.u2(fi7Var, this.O, eVar);
                            } else if (!ayaVar.J) {
                                fi7 message = ayaVar.getMessage();
                                message.P = true;
                                ok4.I(k5.a(hwc.w0).a).a0(I0, message, 0, 0);
                                ayaVar.f(true);
                            } else {
                                ok4.I(k5.a(hwc.w0).a).g(I0);
                                ayaVar.f(true);
                            }
                        }
                    } else if (b == 2) {
                        try {
                            TLRPC.MessageMedia messageMedia = fi7Var.k.media;
                            if (messageMedia != null) {
                                webPage = messageMedia.webpage;
                            } else {
                                webPage = null;
                            }
                            if (webPage != null && !(webPage instanceof TLRPC.TL_webPageEmpty)) {
                                if (webPage.cached_page != null) {
                                    LaunchActivity launchActivity = LaunchActivity.O1;
                                    if (launchActivity == null || launchActivity.P() == null || LaunchActivity.O1.P().k(fi7Var) == null) {
                                        eVar.createArticleViewer(false).L(fi7Var, null, null, null);
                                        return;
                                    }
                                    return;
                                }
                                String str3 = webPage.embed_url;
                                if (str3 != null && str3.length() != 0) {
                                    n24.E0(this.P, fi7Var, this.k0, webPage.site_name, webPage.description, webPage.url, webPage.embed_url, webPage.embed_width, webPage.embed_height, -1, false);
                                    return;
                                }
                                str = webPage.url;
                            } else {
                                str = null;
                            }
                            if (str == null) {
                                ArrayList arrayList2 = ((dya) view).I;
                                if (arrayList2.size() > 0) {
                                    str2 = ((CharSequence) arrayList2.get(0)).toString();
                                }
                                str = str2;
                            }
                            if (str != null) {
                                g(str);
                            }
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                    }
                } else if (view instanceof wxa) {
                    ((wxa) view).a();
                }
            }
        }
    }

    public final void f(fi7 fi7Var, View view, int i) {
        if (!this.s0.r()) {
            this.s0.c();
        }
        if (this.s0.r()) {
            this.s0.g(fi7Var, view, i);
        }
    }

    public final void g(String str) {
        if (cn.H3(str)) {
            el.n0(this.P, str, true, true);
        } else {
            m31.u(this.O, str);
        }
    }

    public ArrayList<p9c> getThemeDescriptions() {
        ArrayList<p9c> arrayList = new ArrayList<>();
        arrayList.add(new p9c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.b5));
        arrayList.add(new p9c(this, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.U6));
        int i = l8c.c7;
        ew ewVar = this.b;
        arrayList.add(new p9c(ewVar, 8192, new Class[]{aya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i));
        int i2 = l8c.e7;
        arrayList.add(new p9c(ewVar, 16384, new Class[]{aya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(ewVar, 8, new Class[]{aya.class}, new String[]{"thumbImageView"}, (Drawable[]) null, (o9c) null, l8c.ij));
        arrayList.add(new p9c(ewVar, 0, new Class[]{co6.class}, new String[]{"progressBar"}, (Drawable[]) null, (o9c) null, l8c.b6));
        arrayList.add(new p9c(ewVar, 8192, new Class[]{wxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(ewVar, 16384, new Class[]{wxa.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(ewVar, 8192, new Class[]{dya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(ewVar, 16384, new Class[]{dya.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i2));
        omb ombVar = this.c;
        arrayList.add(new p9c(ombVar.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.A6));
        arrayList.add(new p9c(ombVar.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.s6));
        return arrayList;
    }

    public final void h(final long j, final long j2, final long j3, final long j4, final nq4 nq4Var, final boolean z, String str, boolean z2) {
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
        if (nq4Var == null) {
            b = -1;
        } else {
            b = nq4Var.d;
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
        this.H = nq4Var;
        this.I = j;
        this.J = j2;
        this.L = j3;
        this.K = j4;
        this.M = str2;
        this.N = z;
        fp4 fp4Var = this.e;
        if (fp4Var != null) {
            cn.r(fp4Var);
        }
        z04 z04Var = this.j0;
        cn.r(z04Var);
        if (!z3 || !z2) {
            ArrayList arrayList2 = this.h0;
            final boolean z5 = z3;
            ArrayList arrayList3 = this.g0;
            omb ombVar = this.c;
            ArrayList arrayList4 = this.f;
            long j5 = 0;
            if (!z4 && (nq4Var != null || j2 != 0 || j != 0 || j3 != 0 || j4 != 0)) {
                if (!z2 || arrayList4.isEmpty()) {
                    arrayList = arrayList4;
                } else {
                    return;
                }
            } else {
                arrayList4.clear();
                this.n.clear();
                this.r.clear();
                this.Q = true;
                ombVar.setVisibility(0);
                to9 to9Var = this.d;
                if (to9Var != null) {
                    to9Var.f();
                }
                this.T++;
                ew ewVar = this.b;
                if (ewVar.getPinnedHeader() != null) {
                    arrayList = arrayList4;
                    ewVar.getPinnedHeader().setAlpha(0.0f);
                } else {
                    arrayList = arrayList4;
                }
                arrayList3.clear();
                arrayList2.clear();
                if (!z4) {
                    return;
                }
            }
            this.Q = true;
            to9 to9Var2 = this.d;
            if (to9Var2 != null) {
                to9Var2.f();
            }
            if (!z5) {
                z04Var.run();
                ombVar.e(true, !z2);
            }
            if (TextUtils.isEmpty(str2)) {
                arrayList2.clear();
                arrayList3.clear();
                mp4 mp4Var = this.l0;
                if (mp4Var != null) {
                    ((mn3) mp4Var).h(false, null, null, false);
                }
            }
            final int i = this.T + 1;
            this.T = i;
            final int i2 = hwc.w0;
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
                    TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal;
                    TLRPC.MessagesFilter messagesFilter2;
                    final xp4 xp4Var = xp4.this;
                    ArrayList arrayList5 = xp4Var.f;
                    final long j8 = j;
                    int i7 = (j8 > 0L ? 1 : (j8 == 0L ? 0 : -1));
                    long j9 = j2;
                    String str5 = str2;
                    final nq4 nq4Var2 = nq4Var;
                    int i8 = i2;
                    long j10 = j3;
                    long j11 = j4;
                    final boolean z6 = z5;
                    ArrayList arrayList6 = null;
                    if (i7 != 0 && j9 == 0) {
                        TLMethod_messages_search tLMethod_messages_search = new TLMethod_messages_search();
                        tLMethod_messages_search.q = str5;
                        tLMethod_messages_search.limit = 20;
                        if (nq4Var2 == null) {
                            messagesFilter2 = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter2 = nq4Var2.e;
                        }
                        tLMethod_messages_search.filter = messagesFilter2;
                        tLMethod_messages_search.peer = pq7.v1(k5.a(i8).a).m1(j8);
                        if (j10 > 0) {
                            tLMethod_messages_search.min_date = (int) (j10 / 1000);
                        }
                        if (j11 > 0) {
                            tLMethod_messages_search.max_date = (int) (j11 / 1000);
                        }
                        if (z6) {
                            str5 = str5;
                            if (str5.equals(xp4Var.x) && !arrayList5.isEmpty()) {
                                tLMethod_messages_search.offset_id = ((fi7) y50.g(1, arrayList5)).i1();
                                i3 = i8;
                                j7 = j10;
                                tLMethod_messages_searchGlobal = tLMethod_messages_search;
                            }
                        } else {
                            str5 = str5;
                        }
                        tLMethod_messages_search.offset_id = 0;
                        i3 = i8;
                        j7 = j10;
                        tLMethod_messages_searchGlobal = tLMethod_messages_search;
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
                            et7.a0(i8).P0(0, str5, arrayList7, new ArrayList(), new ArrayList(), null, z7 ? 1 : 0);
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
                        TLMethod_messages_searchGlobal tLMethod_messages_searchGlobal2 = new TLMethod_messages_searchGlobal();
                        tLMethod_messages_searchGlobal2.limit = i5;
                        tLMethod_messages_searchGlobal2.q = str5;
                        if (nq4Var2 == null) {
                            messagesFilter = new TLRPC.TL_inputMessagesFilterEmpty();
                        } else {
                            messagesFilter = nq4Var2.e;
                        }
                        tLMethod_messages_searchGlobal2.filter = messagesFilter;
                        tLMethod_messages_searchGlobal2.community = pq7.v1(i3).i1(j9);
                        if (j7 > 0) {
                            tLMethod_messages_searchGlobal2.min_date = (int) (j7 / 1000);
                        }
                        if (j6 > 0) {
                            tLMethod_messages_searchGlobal2.max_date = (int) (j6 / 1000);
                        }
                        if (z6 && str5.equals(xp4Var.x) && !arrayList5.isEmpty()) {
                            fi7 fi7Var = (fi7) y50.g(i6, arrayList5);
                            tLMethod_messages_searchGlobal2.offset_id = fi7Var.i1();
                            tLMethod_messages_searchGlobal2.offset_rate = xp4Var.w;
                            tLMethod_messages_searchGlobal2.offset_peer = pq7.v1(i3).m1(fi7.F1(fi7Var.k.peer_id));
                        } else {
                            tLMethod_messages_searchGlobal2.offset_rate = 0;
                            tLMethod_messages_searchGlobal2.offset_id = 0;
                            tLMethod_messages_searchGlobal2.offset_peer = new TLRPC.TL_inputPeerEmpty();
                        }
                        tLMethod_messages_searchGlobal2.flags |= i6;
                        tLMethod_messages_searchGlobal2.folder_id = i4;
                        tLMethod_messages_searchGlobal = tLMethod_messages_searchGlobal2;
                    }
                    final ArrayList arrayList8 = arrayList6;
                    xp4Var.x = str5;
                    xp4Var.y = str3;
                    final ArrayList arrayList9 = new ArrayList();
                    pq4.J1(xp4Var.x, arrayList9);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i3);
                    final int i9 = i;
                    final String str6 = str5;
                    final int i10 = i3;
                    final long j12 = j7;
                    connectionsManager.sendRequestTyped(tLMethod_messages_searchGlobal, new dyc() {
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
                                    fi7 fi7Var2 = new fi7(i11, messages_messages.messages.get(i12), false, true);
                                    fi7Var2.Y5(str7, true);
                                    arrayList10.add(fi7Var2);
                                }
                            }
                            final xp4 xp4Var2 = xp4.this;
                            final int i13 = i9;
                            final boolean z8 = z6;
                            final nq4 nq4Var3 = nq4Var2;
                            final long j13 = j8;
                            final long j14 = j12;
                            final ArrayList arrayList11 = arrayList8;
                            final ArrayList arrayList12 = arrayList9;
                            cn.g3(new Runnable() {
                                @Override
                                public final void run() {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.hp4.run():void");
                                }
                            });
                        }
                    });
                }
            };
            this.e = r0;
            cn.h3(r0, (!z5 || arrayList.isEmpty()) ? 350L : 350L);
            jp4 jp4Var = this.o0;
            if (nq4Var == null) {
                jp4Var.setViewType(1);
                return;
            }
            byte b2 = nq4Var.d;
            if (b2 == 0) {
                if (!TextUtils.isEmpty(this.M)) {
                    jp4Var.setViewType(1);
                } else {
                    jp4Var.setViewType(2);
                }
            } else if (b2 == 1) {
                jp4Var.setViewType(3);
            } else if (b2 != 3 && b2 != 5) {
                if (b2 == 2) {
                    jp4Var.setViewType(5);
                }
            } else {
                jp4Var.setViewType(4);
            }
        }
    }

    public final void i(mp4 mp4Var, boolean z) {
        this.l0 = mp4Var;
        if (z && mp4Var != null) {
            ArrayList arrayList = this.g0;
            if (!arrayList.isEmpty()) {
                ((mn3) mp4Var).h(false, arrayList, this.h0, this.i0);
            }
        }
    }

    public final void j(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.v0 = z;
        setPadding(0, i, 0, i2);
        ew ewVar = this.b;
        if (z) {
            ewVar.y1(0, i, 0, i2);
        } else {
            ewVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ewVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.v0 = false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = hwc.w0;
        this.u0 = i;
        j38.f(i).b(this, j38.r4);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.u0).n(this, j38.r4);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        to9 to9Var;
        byte b = this.s;
        byte b2 = 3;
        if (cn.S1()) {
            this.s = (byte) 3;
        } else if (getResources().getConfiguration().orientation == 2) {
            b2 = 6;
            this.s = (byte) 6;
        } else {
            this.s = (byte) 3;
        }
        if (b != b2 && (to9Var = this.d) == this.b0) {
            this.v0 = true;
            to9Var.f();
            this.v0 = false;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.v0) {
            return;
        }
        super.requestLayout();
    }

    public void setBlurredBackgroundDrawableFactory(ko0 ko0Var) {
        no0 no0Var = new no0(null);
        no0Var.e = new a00((byte) 20);
        no0Var.f(385875968, 402653183);
        no0Var.e(385875968, 402653183);
        no0Var.d(0, 0);
        no0Var.f = 1.0f;
        no0Var.h = 1.0f;
        np4 np4Var = this.q0;
        io0 c = ko0Var.c(np4Var, no0Var, false);
        np4Var.b = c;
        c.s(cn.M(11.5f));
        np4Var.b.r(cn.M(5.0f));
    }

    public void setChatPreviewDelegate(ofa ofaVar) {
        this.m0 = ofaVar;
    }

    public void setUiCallback(wp4 wp4Var) {
        this.s0 = wp4Var;
    }

    public void setUseFromUserAsAvatar(boolean z) {
        this.t0 = z;
    }

    @Override
    public final void updateColors() {
        try {
            np4 np4Var = this.q0;
            if (np4Var != null) {
                np4Var.updateColors();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            a();
        }
    }

    @Override
    public final void v0(float f, int i) {
    }
}
