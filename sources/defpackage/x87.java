package defpackage;

import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x87 {
    public v87 a;
    public v87 b;
    public v87 c;
    public qv1 d;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final boolean s;
    public final boolean t;
    public boolean u;
    public TLRPC.WebPage v;
    public URLSpan w;
    public lt1 x;

    public x87(boolean z, boolean z2, boolean z3) {
        boolean z4;
        this.i = z;
        if (!z && !z2) {
            z4 = false;
        } else {
            z4 = true;
        }
        this.s = z4;
        this.t = z3;
    }

    public static boolean a(String str, String str2) {
        if (str != null) {
            if (str2 != null) {
                Uri parse = Uri.parse(str);
                Uri parse2 = Uri.parse(str2);
                if (parse != parse2) {
                    if (parse != null && parse2 != null && parse.getHost() != null && parse.getHost().equalsIgnoreCase(parse2.getHost()) && parse.getPort() == parse2.getPort()) {
                        String path = parse.getPath();
                        String str3 = "";
                        if (path == null) {
                            path = "";
                        } else if (!path.endsWith("/")) {
                            path = path.concat("/");
                        }
                        String path2 = parse2.getPath();
                        if (path2 != null) {
                            if (path2.endsWith("/")) {
                                str3 = path2;
                            } else {
                                str3 = path2.concat("/");
                            }
                        }
                        if (path.equals(str3)) {
                            if (parse.getQuery() == null) {
                                if (parse2.getQuery() != null) {
                                    return false;
                                }
                                return true;
                            } else if (!parse.getQuery().equals(parse2.getQuery())) {
                                return false;
                            } else {
                                return true;
                            }
                        }
                        return false;
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final void b(t87 t87Var) {
        TLRPC.WebPage webPage;
        this.w = null;
        if (t87Var != null) {
            CharSequence charSequence = t87Var.v;
            if ((charSequence instanceof Spanned) && (webPage = this.v) != null && webPage.url != null) {
                Spanned spanned = (Spanned) charSequence;
                URLSpan[] uRLSpanArr = (URLSpan[]) spanned.getSpans(0, spanned.length(), URLSpan.class);
                for (int i = 0; i < uRLSpanArr.length; i++) {
                    if (a(uRLSpanArr[i].getURL(), this.v.url)) {
                        this.w = uRLSpanArr[i];
                        return;
                    }
                }
            }
        }
    }

    public final boolean c() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        v87 v87Var = this.b;
        if (v87Var == null || (arrayList3 = v87Var.e) == null || arrayList3.isEmpty()) {
            v87 v87Var2 = this.a;
            if (v87Var2 == null || (arrayList2 = v87Var2.e) == null || arrayList2.isEmpty()) {
                v87 v87Var3 = this.c;
                if (v87Var3 != null && (arrayList = v87Var3.e) != null && !arrayList.isEmpty()) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void d(ArrayList arrayList, long j) {
        SparseBooleanArray sparseBooleanArray;
        long j2;
        long j3;
        TLRPC.MessageFwdHeader messageFwdHeader;
        this.g = false;
        this.h = false;
        this.i = uh3.B(j);
        this.j = false;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < arrayList.size(); i++) {
                t87 t87Var = (t87) arrayList.get(i);
                if (!TextUtils.isEmpty(t87Var.z)) {
                    this.g = true;
                }
                if (!this.i && (messageFwdHeader = t87Var.k.fwd_from) != null && messageFwdHeader.from_id == null && !arrayList2.contains(messageFwdHeader.from_name)) {
                    arrayList2.add(messageFwdHeader.from_name);
                }
            }
            Boolean bool = Boolean.TRUE;
            v87 v87Var = this.b;
            if (v87Var != null) {
                sparseBooleanArray = v87Var.g;
            } else {
                sparseBooleanArray = null;
            }
            v87 v87Var2 = new v87(this, bool, 0, arrayList, j, sparseBooleanArray);
            this.b = v87Var2;
            if (v87Var2.e.isEmpty()) {
                this.b = null;
            }
            ArrayList arrayList3 = new ArrayList();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                t87 t87Var2 = (t87) arrayList.get(i2);
                if (t87Var2.p3()) {
                    j3 = t87Var2.k.from_id.user_id;
                } else {
                    TLRPC.Chat M0 = zg7.s1(t87Var2.K1).M0(Long.valueOf(t87Var2.k.peer_id.channel_id));
                    if (ne2.T(M0) && M0.megagroup && t87Var2.k3()) {
                        j2 = t87Var2.k.fwd_from.from_id.channel_id;
                    } else {
                        j2 = t87Var2.k.peer_id.channel_id;
                    }
                    j3 = -j2;
                }
                if (!arrayList3.contains(Long.valueOf(j3))) {
                    arrayList3.add(Long.valueOf(j3));
                }
            }
            if (arrayList2.size() + arrayList3.size() > 1) {
                this.j = true;
                return;
            }
            return;
        }
        this.b = null;
    }

    public final void e(int i, TLRPC.WebPage webPage, CharSequence charSequence, t87 t87Var, qv1 qv1Var, t87 t87Var2) {
        boolean z;
        CharSequence charSequence2;
        boolean z2;
        boolean z3;
        boolean z4;
        TLRPC.WebPage webPage2;
        boolean z5;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Message message;
        TLRPC.MessageMedia messageMedia2;
        boolean z6;
        boolean z7;
        boolean z8;
        TLRPC.Message message2;
        int i2;
        int i3;
        float f;
        this.o = false;
        this.p = false;
        this.n = true;
        if (this.v != webPage) {
            z = true;
        } else {
            z = false;
        }
        this.v = webPage;
        String str = null;
        if (TextUtils.isEmpty(charSequence) && this.v == null) {
            this.c = null;
        } else {
            if (charSequence == null) {
                charSequence2 = "";
            } else {
                charSequence2 = charSequence;
            }
            v87 v87Var = this.c;
            if (v87Var != null && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (v87Var == null && t87Var2 != null && (message2 = t87Var2.k) != null) {
                this.r = message2.invert_media;
                TLRPC.MessageMedia messageMedia3 = message2.media;
                if (messageMedia3 != null && messageMedia3.force_small_media) {
                    this.q = true;
                }
            }
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            CharSequence[] charSequenceArr = {new SpannableStringBuilder(ol.n1(charSequence2))};
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.peer_id = tL_peerUser;
            tL_peerUser.user_id = ygc.h(i).e();
            TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser2;
            tL_peerUser2.user_id = ygc.h(i).e();
            tL_message.entities = hw6.d0(i).Y(charSequenceArr, true, true);
            tL_message.message = charSequenceArr[0].toString();
            tL_message.invert_media = this.r;
            if (webPage != null) {
                tL_message.flags |= 512;
                TLRPC.TL_messageMediaWebPage tL_messageMediaWebPage = new TLRPC.TL_messageMediaWebPage();
                tL_message.media = tL_messageMediaWebPage;
                tL_messageMediaWebPage.webpage = webPage;
                boolean z9 = this.q;
                tL_messageMediaWebPage.force_large_media = !z9;
                tL_messageMediaWebPage.force_small_media = z9;
                if (webPage.photo != null) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                this.o = z8;
                this.p = t87.J4(webPage.document);
            } else {
                this.o = false;
            }
            tL_message.out = true;
            tL_message.unread = false;
            if (t87Var != null) {
                tL_message.replyMessage = t87Var.k;
                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                tL_message.reply_to = tL_messageReplyHeader;
                if (qv1Var != null) {
                    tL_messageReplyHeader.quote_text = qv1Var.i;
                    int i4 = tL_messageReplyHeader.flags;
                    tL_messageReplyHeader.flags = i4 | 64;
                    ArrayList<TLRPC.MessageEntity> arrayList = qv1Var.j;
                    tL_messageReplyHeader.quote_entities = arrayList;
                    if (arrayList != null) {
                        tL_messageReplyHeader.flags = i4 | 192;
                    }
                }
            }
            Boolean bool = Boolean.TRUE;
            t87 t87Var3 = new t87(i, tL_message, true, false);
            v87 v87Var2 = new v87(this, bool, 2, jg4.t(t87Var3), t87.B0(t87Var3.k), null);
            this.c = v87Var2;
            if (v87Var2.e.isEmpty()) {
                this.c = null;
            } else {
                t87 t87Var4 = (t87) this.c.e.get(0);
                CharSequence charSequence3 = t87Var4.v;
                if ((charSequence3 instanceof Spanned) && !TextUtils.isEmpty(charSequence3)) {
                    CharSequence charSequence4 = t87Var4.v;
                    URLSpan[] uRLSpanArr = (URLSpan[]) ((Spanned) charSequence4).getSpans(0, charSequence4.length(), URLSpan.class);
                    if (uRLSpanArr != null && uRLSpanArr.length > 1) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    this.n = z7;
                } else {
                    CharSequence charSequence5 = t87Var4.z;
                    if ((charSequence5 instanceof Spanned) && !TextUtils.isEmpty(charSequence5)) {
                        URLSpan[] uRLSpanArr2 = (URLSpan[]) ((Spanned) t87Var4.v).getSpans(0, t87Var4.z.length(), URLSpan.class);
                        if (uRLSpanArr2 != null && uRLSpanArr2.length > 1) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        this.n = z3;
                    }
                }
                if (!t87Var4.G0 && !t87Var4.N2 && (t87.n1(t87Var4.k) instanceof TLRPC.TL_messageMediaWebPage) && (t87.n1(t87Var4.k).webpage instanceof TLRPC.TL_webPage)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    webPage2 = t87.n1(t87Var4.k).webpage;
                } else {
                    webPage2 = null;
                }
                if (webPage2 != null) {
                    str = webPage2.type;
                }
                if (z4 && !t87Var4.v3() && webPage2 != null && ((webPage2.photo != null || t87.J4(webPage2.document)) && ((!TextUtils.isEmpty(webPage2.description) || !TextUtils.isEmpty(webPage2.title)) && !t87Var4.q4() && !"telegram_megagroup".equals(str) && !"telegram_background".equals(str) && !"telegram_voicechat".equals(str) && !"telegram_videochat".equals(str) && !"telegram_livestream".equals(str) && !"telegram_user".equals(str) && !"telegram_story".equals(str) && !"telegram_channel_boost".equals(str) && !"telegram_group_boost".equals(str) && !"telegram_chat".equals(str)))) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.o = z5;
                if (z2 && t87Var2 != null && (message = t87Var2.k) != null && (messageMedia2 = message.media) != null) {
                    if (!messageMedia2.force_small_media && (!t87Var4.A3() || t87Var2.k.media.force_large_media)) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    this.q = z6;
                } else if (z2) {
                    this.q = t87Var4.A3();
                }
                TLRPC.Message message3 = t87Var4.k;
                if (message3 != null && (messageMedia = message3.media) != null) {
                    boolean z10 = this.q;
                    messageMedia.force_large_media = !z10;
                    messageMedia.force_small_media = z10;
                }
            }
        }
        lt1 lt1Var = this.x;
        if (lt1Var != null) {
            x87 x87Var = lt1Var.d;
            int i5 = 0;
            while (true) {
                View[] viewArr = lt1Var.f.e;
                if (i5 < viewArr.length) {
                    View view = viewArr[i5];
                    if (view != null) {
                        p97 p97Var = (p97) view;
                        FrameLayout frameLayout = p97Var.G;
                        if (p97Var.a == 2) {
                            u97 u97Var = p97Var.I;
                            u97 u97Var2 = p97Var.H;
                            if (x87Var.n && !x87Var.o) {
                                i2 = 8;
                            } else {
                                i2 = 0;
                            }
                            frameLayout.setVisibility(i2);
                            int i6 = 4;
                            if (x87Var.p) {
                                i3 = 4;
                            } else {
                                i3 = 0;
                            }
                            u97Var2.setVisibility(i3);
                            if (x87Var.p) {
                                i6 = 0;
                            }
                            u97Var.setVisibility(i6);
                            ViewPropertyAnimator animate = frameLayout.animate();
                            if (x87Var.o) {
                                f = 1.0f;
                            } else {
                                f = 0.5f;
                            }
                            animate.alpha(f).start();
                            u97Var2.a(x87Var.q, true);
                            u97Var.a(x87Var.q, true);
                            p97Var.F.a(!x87Var.r, true);
                            p97Var.i();
                        }
                    }
                    i5++;
                } else {
                    return;
                }
            }
        }
    }

    public final void f(t87 t87Var, o87 o87Var, long j, qv1 qv1Var) {
        t87 t87Var2;
        qv1 qv1Var2;
        boolean z;
        v87 v87Var;
        int i;
        if (!this.i && t87Var != null && (i = t87Var.D) != 10 && i != 11 && i != 22 && i != 21 && i != 18 && i != 25 && i != 16) {
            t87Var2 = t87Var;
            qv1Var2 = qv1Var;
        } else {
            t87Var2 = null;
            qv1Var2 = null;
        }
        if (t87Var2 != null && (t87Var2.R4() || t87Var2.f4() || t87Var2.D == 30)) {
            z = true;
        } else {
            z = false;
        }
        this.u = z;
        if (t87Var2 == null && qv1Var2 == null) {
            this.a = null;
            this.d = null;
            return;
        }
        if (o87Var != null) {
            v87Var = new v87(this, null, 1, o87Var.d, j, null);
            this.a = v87Var;
        } else {
            t87 t87Var3 = t87Var2;
            if (t87Var3 == null) {
                t87Var3 = qv1Var2.a;
            }
            v87Var = new v87(this, null, 1, jg4.t(t87Var3), j, null);
            this.a = v87Var;
        }
        if (!v87Var.e.isEmpty()) {
            this.d = qv1Var2;
            if (qv1Var2 != null) {
                this.e = qv1Var2.b;
                this.f = qv1Var2.c;
                return;
            }
            return;
        }
        this.a = null;
    }
}
