package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class wa8 {
    public TL_stories.StoryItem a = null;
    public cbb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public ccb i;
    public ccb j;
    public final xa8 k;

    public wa8(xa8 xa8Var) {
        this.k = xa8Var;
    }

    public final boolean a() {
        cbb cbbVar = this.b;
        if (cbbVar != null) {
            return cbbVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            if (!storyItem.noforwards) {
                if (storyItem.pinned) {
                    TLRPC.Chat M0 = fg7.s1(this.k.s2).M0(Long.valueOf(-storyItem.dialogId));
                    if (M0 != null && M0.noforwards) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final String b() {
        xa8 xa8Var = this.k;
        wa8 wa8Var = xa8Var.E1;
        if (wa8Var.a != null) {
            int i = (xa8Var.r1 > 0L ? 1 : (xa8Var.r1 == 0L ? 0 : -1));
            int i2 = xa8Var.s2;
            if (i > 0) {
                TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(xa8Var.r1));
                if (ogc.p(X1) != null) {
                    if (wa8Var.f) {
                        return String.format(Locale.US, "https://t.me/%1$s/s/live", ogc.p(X1));
                    }
                    return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", ogc.p(X1), Integer.valueOf(wa8Var.a.id));
                }
                return null;
            }
            TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-xa8Var.r1));
            if (ae2.K(M0, false) == null) {
                return null;
            }
            if (wa8Var.f) {
                return String.format(Locale.US, "https://t.me/%1$s/s/live", ae2.K(M0, false));
            }
            return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", ae2.K(M0, false), Integer.valueOf(wa8Var.a.id));
        }
        return null;
    }

    public final String c() {
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            return storyItem.attachPath;
        }
        return null;
    }

    public final String d() {
        TLRPC.MessageMedia messageMedia;
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null) {
            if (messageMedia.photo != null) {
                StringBuilder sb = new StringBuilder("photo#");
                sb.append(this.a.media.photo.id);
                sb.append("at");
                return mm9.k(sb, this.a.media.photo.dc_id, "dc");
            } else if (messageMedia.document != null) {
                StringBuilder sb2 = new StringBuilder("doc#");
                sb2.append(this.a.media.document.id);
                sb2.append("at");
                return mm9.k(sb2, this.a.media.document.dc_id, "dc");
            } else {
                return "unknown";
            }
        } else if (this.b != null) {
            return "uploading from " + this.b.e;
        } else {
            return "unknown";
        }
    }

    public final ccb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        ccb ccbVar = this.i;
        if (ccbVar == null && (storyItem = this.a) != null) {
            TLRPC.Document document = storyItem.music;
            ccb ccbVar2 = null;
            if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) gl.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
                String str = tL_documentAttributeAudio.title;
                String str2 = tL_documentAttributeAudio.performer;
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    ccbVar2 = new ccb();
                    ccbVar2.f = true;
                    ccbVar2.g = document;
                    if (TextUtils.isEmpty(str)) {
                        ccbVar2.k = new SpannableStringBuilder(ccb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    } else if (TextUtils.isEmpty(str2)) {
                        ccbVar2.k = new SpannableStringBuilder(ccb.d()).append((CharSequence) " ").append((CharSequence) str);
                    } else {
                        SpannableStringBuilder append = new SpannableStringBuilder(ccb.d()).append((CharSequence) " ").append((CharSequence) str2);
                        ccbVar2.k = append;
                        int length = append.length();
                        ccbVar2.k.append((CharSequence) " ・ ");
                        ccbVar2.k.setSpan(new CharacterStyle(), length, ccbVar2.k.length(), 33);
                        ccbVar2.k.append((CharSequence) str);
                    }
                }
            }
            this.i = ccbVar2;
            return ccbVar2;
        }
        return ccbVar;
    }

    public final File f() {
        TLRPC.Photo photo;
        if (c() != null) {
            return new File(c());
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            TLRPC.MessageMedia messageMedia = storyItem.media;
            int i = 0;
            xa8 xa8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                vd4.H(xa8Var.s2);
                File J = vd4.J(dbb.B(xa8Var.s2, this.a));
                if (J.exists()) {
                    return J;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File J2 = vd4.J(document);
                    if (J2.exists()) {
                        return J2;
                    }
                }
                ArrayList<TLRPC.Document> arrayList = this.a.media.alt_documents;
                int size = arrayList.size();
                while (i < size) {
                    TLRPC.Document document2 = arrayList.get(i);
                    i++;
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        File J3 = vd4.J(document3);
                        if (J3.exists()) {
                            return J3;
                        }
                    }
                }
                return vd4.J(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = vd4.x(photo.sizes, Integer.MAX_VALUE, false, null, false);
                vd4.H(xa8Var.s2);
                File L = vd4.L(x, null, true, true);
                if (!L.exists()) {
                    vd4.H(xa8Var.s2);
                    return vd4.L(x, null, false, true);
                }
                return L;
            }
        }
        return null;
    }

    public final ccb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        CharSequence m2;
        TLRPC.Chat M02;
        CharSequence m22;
        CharSequence m23;
        String str;
        ccb ccbVar = this.j;
        if (ccbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            int i = 0;
            ccb ccbVar2 = null;
            if (storyItem != null) {
                int i2 = this.k.s2;
                if (storyItem.fwd_from != null) {
                    ccbVar2 = new ccb();
                    ccbVar2.a = i2;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = bh3.n(peer);
                        ccbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            ccbVar2.k = new SpannableStringBuilder(a87.g6()).append((CharSequence) " ").append((CharSequence) ogc.r(fg7.s1(i2).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = fg7.s1(i2).M0(Long.valueOf(-n));
                            if (ae2.V(M03)) {
                                m23 = a87.F();
                            } else {
                                m23 = a87.m2();
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(m23).append((CharSequence) " ");
                            if (M03 != null) {
                                str = M03.title;
                            } else {
                                str = "";
                            }
                            ccbVar2.k = append.append((CharSequence) str);
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        ccbVar2.k = new SpannableStringBuilder(a87.g6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    ccbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        ccbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    ccbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (i < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(i) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(i);
                        }
                        i++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = fg7.s1(i2).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        ccbVar2 = new ccb();
                        ccbVar2.b = Long.valueOf(-M02.id);
                        ccbVar2.e = true;
                        ccbVar2.a = i2;
                        ccbVar2.f = true;
                        ccbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        if (ae2.V(M02)) {
                            m22 = a87.F();
                        } else {
                            m22 = a87.m2();
                        }
                        ccbVar2.k = new SpannableStringBuilder(m22).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = ccbVar2;
                return ccbVar2;
            }
            cbb cbbVar = this.b;
            if (cbbVar != null) {
                cdb cdbVar = cbbVar.c;
                if (cdbVar != null) {
                    if (cdbVar.n) {
                        ccbVar2 = new ccb();
                        ccbVar2.k = cdbVar.p;
                        String str2 = cdbVar.s;
                        ccbVar2.l = str2;
                        ccbVar2.f = TextUtils.isEmpty(str2);
                    } else if (cdbVar.u && (arrayList = cdbVar.v) != null && arrayList.size() > 0) {
                        a87 a87Var = (a87) cdbVar.v.get(0);
                        long p = cdb.p(a87Var);
                        if (p < 0 && (M0 = fg7.s1(a87Var.K1).M0(Long.valueOf(-p))) != null) {
                            ccbVar2 = new ccb();
                            ccbVar2.b = Long.valueOf(p);
                            ccbVar2.e = true;
                            ccbVar2.a = a87Var.K1;
                            ccbVar2.f = true;
                            Boolean C = cdb.C(a87Var);
                            if (C != null) {
                                if (C.booleanValue()) {
                                    i = a87Var.k.fwd_from.channel_post;
                                } else {
                                    i = a87Var.e1();
                                }
                            }
                            ccbVar2.d = Integer.valueOf(i);
                            if (ae2.V(M0)) {
                                m2 = a87.F();
                            } else {
                                m2 = a87.m2();
                            }
                            ccbVar2.k = new SpannableStringBuilder(m2).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = ccbVar2;
                return ccbVar2;
            }
        }
        return ccbVar;
    }

    public final boolean h() {
        cbb cbbVar;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        if (!this.e) {
            return false;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && (document = messageMedia.getDocument()) != null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeVideo) && documentAttribute.nosound) {
                    return false;
                }
            }
            return true;
        }
        if (this.b == null) {
            return true;
        }
        return !cbbVar.c.Y;
    }

    public final boolean i(long j) {
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            TLRPC.MessageMedia messageMedia = storyItem.media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaVideoStream) && j == ((TLRPC.TL_messageMediaVideoStream) messageMedia).call.id) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean j() {
        String str;
        TLRPC.MessageMedia messageMedia;
        cbb cbbVar = this.b;
        if (cbbVar != null) {
            return cbbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            if (!a87.J4(document) && !"video/mp4".equals(document.mime_type)) {
                return false;
            }
            return true;
        }
        TL_stories.StoryItem storyItem2 = this.a;
        if (storyItem2 == null || storyItem2.media != null || (str = storyItem2.attachPath) == null) {
            return false;
        }
        return str.toLowerCase().endsWith(".mp4");
    }

    public final void k(TL_stories.StoryItem storyItem) {
        boolean z;
        TLRPC.MessageMedia messageMedia;
        this.a = storyItem;
        this.j = null;
        this.i = null;
        this.b = null;
        this.d = storyItem instanceof TL_stories.TL_storyItemSkipped;
        this.e = j();
        TL_stories.StoryItem storyItem2 = this.a;
        if (storyItem2 != null && (messageMedia = storyItem2.media) != null && (messageMedia instanceof TLRPC.TL_messageMediaVideoStream)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
    }

    public final void l() {
        SpannableStringBuilder valueOf;
        int i = 0;
        this.g = false;
        xa8 xa8Var = this.k;
        ga8 ga8Var = xa8Var.A0;
        wa8 wa8Var = xa8Var.E1;
        cbb cbbVar = wa8Var.b;
        if (cbbVar != null) {
            CharSequence charSequence = cbbVar.c.C0;
            this.h = charSequence;
            CharSequence m = zw3.m(charSequence, ga8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            if (m == null) {
                valueOf = new SpannableStringBuilder();
            } else {
                valueOf = SpannableStringBuilder.valueOf(m);
            }
            TLRPC.User X1 = fg7.s1(xa8Var.s2).X1(Long.valueOf(xa8Var.r1));
            if (xa8Var.r1 < 0 || fg7.s1(xa8Var.s2).m5(X1)) {
                a87.d(valueOf, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = wa8Var.a;
        if (storyItem != null) {
            if (storyItem.translated && storyItem.translatedText != null && TextUtils.equals(storyItem.translatedLng, u8c.B0())) {
                this.g = true;
                TLRPC.TL_textWithEntities tL_textWithEntities = wa8Var.a.translatedText;
                String str = tL_textWithEntities.text;
                this.h = str;
                CharSequence m2 = zw3.m(str, ga8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 != null && tL_textWithEntities.entities != null) {
                    SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(a87.A5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, ga8Var.b0.getPaint().getFontMetricsInt(), false));
                    SpannableStringBuilder.valueOf(zw3.m(valueOf2, ga8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                    TLRPC.User X12 = fg7.s1(xa8Var.s2).X1(Long.valueOf(xa8Var.r1));
                    if (xa8Var.r1 < 0 || fg7.s1(xa8Var.s2).m5(X12)) {
                        i = 1;
                    }
                    if (i != 0) {
                        a87.d(valueOf2, true);
                    }
                    a87.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
                    this.h = valueOf2;
                    return;
                }
                return;
            }
            String str2 = wa8Var.a.caption;
            this.h = str2;
            CharSequence m3 = zw3.m(str2, ga8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 != null && wa8Var.a.entities != null) {
                SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(a87.A5(new SpannableStringBuilder(wa8Var.a.caption), wa8Var.a.entities, ga8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(zw3.m(valueOf3, ga8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.User X13 = fg7.s1(xa8Var.s2).X1(Long.valueOf(xa8Var.r1));
                if (xa8Var.r1 < 0 || fg7.s1(xa8Var.s2).m5(X13)) {
                    i = 1;
                }
                if (i != 0) {
                    a87.d(valueOf3, true);
                }
                a87.b(valueOf3, wa8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf3;
            }
        }
    }
}
