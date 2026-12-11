package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class yd8 {
    public TL_stories.StoryItem a = null;
    public leb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public kfb i;
    public kfb j;
    public final zd8 k;

    public yd8(zd8 zd8Var) {
        this.k = zd8Var;
    }

    public final boolean a() {
        leb lebVar = this.b;
        if (lebVar != null) {
            return lebVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            if (!storyItem.noforwards) {
                if (storyItem.pinned) {
                    TLRPC.Chat M0 = li7.s1(this.k.c2).M0(Long.valueOf(-storyItem.dialogId));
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
        zd8 zd8Var = this.k;
        yd8 yd8Var = zd8Var.o1;
        if (yd8Var.a != null) {
            int i = (zd8Var.b1 > 0L ? 1 : (zd8Var.b1 == 0L ? 0 : -1));
            int i2 = zd8Var.c2;
            if (i > 0) {
                TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(zd8Var.b1));
                if (rjc.p(X1) != null) {
                    if (yd8Var.f) {
                        return String.format(Locale.US, "https://t.me/%1$s/s/live", rjc.p(X1));
                    }
                    return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", rjc.p(X1), Integer.valueOf(yd8Var.a.id));
                }
                return null;
            }
            TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-zd8Var.b1));
            if (ve2.K(M0, false) == null) {
                return null;
            }
            if (yd8Var.f) {
                return String.format(Locale.US, "https://t.me/%1$s/s/live", ve2.K(M0, false));
            }
            return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", ve2.K(M0, false), Integer.valueOf(yd8Var.a.id));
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
                return gp9.l(sb, this.a.media.photo.dc_id, "dc");
            } else if (messageMedia.document != null) {
                StringBuilder sb2 = new StringBuilder("doc#");
                sb2.append(this.a.media.document.id);
                sb2.append("at");
                return gp9.l(sb2, this.a.media.document.dc_id, "dc");
            } else {
                return "unknown";
            }
        } else if (this.b != null) {
            return "uploading from " + this.b.e;
        } else {
            return "unknown";
        }
    }

    public final kfb e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        kfb kfbVar = this.i;
        if (kfbVar == null && (storyItem = this.a) != null) {
            TLRPC.Document document = storyItem.music;
            kfb kfbVar2 = null;
            if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) am.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
                String str = tL_documentAttributeAudio.title;
                String str2 = tL_documentAttributeAudio.performer;
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    kfbVar2 = new kfb();
                    kfbVar2.f = true;
                    kfbVar2.g = document;
                    if (TextUtils.isEmpty(str)) {
                        kfbVar2.k = new SpannableStringBuilder(kfb.d()).append((CharSequence) " ").append((CharSequence) str2);
                    } else if (TextUtils.isEmpty(str2)) {
                        kfbVar2.k = new SpannableStringBuilder(kfb.d()).append((CharSequence) " ").append((CharSequence) str);
                    } else {
                        SpannableStringBuilder append = new SpannableStringBuilder(kfb.d()).append((CharSequence) " ").append((CharSequence) str2);
                        kfbVar2.k = append;
                        int length = append.length();
                        kfbVar2.k.append((CharSequence) " ・ ");
                        kfbVar2.k.setSpan(new CharacterStyle(), length, kfbVar2.k.length(), 33);
                        kfbVar2.k.append((CharSequence) str);
                    }
                }
            }
            this.i = kfbVar2;
            return kfbVar2;
        }
        return kfbVar;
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
            zd8 zd8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                gf4.H(zd8Var.c2);
                File K = gf4.K(meb.B(zd8Var.c2, this.a));
                if (K.exists()) {
                    return K;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File K2 = gf4.K(document);
                    if (K2.exists()) {
                        return K2;
                    }
                }
                ArrayList<TLRPC.Document> arrayList = this.a.media.alt_documents;
                int size = arrayList.size();
                while (i < size) {
                    TLRPC.Document document2 = arrayList.get(i);
                    i++;
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        File K3 = gf4.K(document3);
                        if (K3.exists()) {
                            return K3;
                        }
                    }
                }
                return gf4.K(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = gf4.x(photo.sizes, Integer.MAX_VALUE, false, null, false);
                gf4.H(zd8Var.c2);
                File L = gf4.L(x, null, true, true);
                if (!L.exists()) {
                    gf4.H(zd8Var.c2);
                    return gf4.L(x, null, false, true);
                }
                return L;
            }
        }
        return null;
    }

    public final kfb g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        CharSequence n2;
        TLRPC.Chat M02;
        CharSequence n22;
        CharSequence n23;
        String str;
        kfb kfbVar = this.j;
        if (kfbVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            int i = 0;
            kfb kfbVar2 = null;
            if (storyItem != null) {
                int i2 = this.k.c2;
                if (storyItem.fwd_from != null) {
                    kfbVar2 = new kfb();
                    kfbVar2.a = i2;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = fi3.n(peer);
                        kfbVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            kfbVar2.k = new SpannableStringBuilder(ca7.j6()).append((CharSequence) " ").append((CharSequence) rjc.r(li7.s1(i2).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = li7.s1(i2).M0(Long.valueOf(-n));
                            if (ve2.V(M03)) {
                                n23 = ca7.F();
                            } else {
                                n23 = ca7.n2();
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(n23).append((CharSequence) " ");
                            if (M03 != null) {
                                str = M03.title;
                            } else {
                                str = "";
                            }
                            kfbVar2.k = append.append((CharSequence) str);
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        kfbVar2.k = new SpannableStringBuilder(ca7.j6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    kfbVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        kfbVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    kfbVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (i < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(i) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(i);
                        }
                        i++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = li7.s1(i2).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        kfbVar2 = new kfb();
                        kfbVar2.b = Long.valueOf(-M02.id);
                        kfbVar2.e = true;
                        kfbVar2.a = i2;
                        kfbVar2.f = true;
                        kfbVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        if (ve2.V(M02)) {
                            n22 = ca7.F();
                        } else {
                            n22 = ca7.n2();
                        }
                        kfbVar2.k = new SpannableStringBuilder(n22).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = kfbVar2;
                return kfbVar2;
            }
            leb lebVar = this.b;
            if (lebVar != null) {
                kgb kgbVar = lebVar.c;
                if (kgbVar != null) {
                    if (kgbVar.n) {
                        kfbVar2 = new kfb();
                        kfbVar2.k = kgbVar.p;
                        String str2 = kgbVar.s;
                        kfbVar2.l = str2;
                        kfbVar2.f = TextUtils.isEmpty(str2);
                    } else if (kgbVar.u && (arrayList = kgbVar.v) != null && arrayList.size() > 0) {
                        ca7 ca7Var = (ca7) kgbVar.v.get(0);
                        long p = kgb.p(ca7Var);
                        if (p < 0 && (M0 = li7.s1(ca7Var.K1).M0(Long.valueOf(-p))) != null) {
                            kfbVar2 = new kfb();
                            kfbVar2.b = Long.valueOf(p);
                            kfbVar2.e = true;
                            kfbVar2.a = ca7Var.K1;
                            kfbVar2.f = true;
                            Boolean C = kgb.C(ca7Var);
                            if (C != null) {
                                if (C.booleanValue()) {
                                    i = ca7Var.k.fwd_from.channel_post;
                                } else {
                                    i = ca7Var.f1();
                                }
                            }
                            kfbVar2.d = Integer.valueOf(i);
                            if (ve2.V(M0)) {
                                n2 = ca7.F();
                            } else {
                                n2 = ca7.n2();
                            }
                            kfbVar2.k = new SpannableStringBuilder(n2).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = kfbVar2;
                return kfbVar2;
            }
        }
        return kfbVar;
    }

    public final boolean h() {
        leb lebVar;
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
        return !lebVar.c.Y;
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
        leb lebVar = this.b;
        if (lebVar != null) {
            return lebVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            if (!ca7.K4(document) && !"video/mp4".equals(document.mime_type)) {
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
        zd8 zd8Var = this.k;
        jd8 jd8Var = zd8Var.k0;
        yd8 yd8Var = zd8Var.o1;
        leb lebVar = yd8Var.b;
        if (lebVar != null) {
            CharSequence charSequence = lebVar.c.C0;
            this.h = charSequence;
            CharSequence m = ay3.m(charSequence, jd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            if (m == null) {
                valueOf = new SpannableStringBuilder();
            } else {
                valueOf = SpannableStringBuilder.valueOf(m);
            }
            TLRPC.User X1 = li7.s1(zd8Var.c2).X1(Long.valueOf(zd8Var.b1));
            if (zd8Var.b1 < 0 || li7.s1(zd8Var.c2).n5(X1)) {
                ca7.d(valueOf, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = yd8Var.a;
        if (storyItem != null) {
            if (storyItem.translated && storyItem.translatedText != null && TextUtils.equals(storyItem.translatedLng, xbc.C0())) {
                this.g = true;
                TLRPC.TL_textWithEntities tL_textWithEntities = yd8Var.a.translatedText;
                String str = tL_textWithEntities.text;
                this.h = str;
                CharSequence m2 = ay3.m(str, jd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 != null && tL_textWithEntities.entities != null) {
                    SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(ca7.D5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, jd8Var.b0.getPaint().getFontMetricsInt(), false));
                    SpannableStringBuilder.valueOf(ay3.m(valueOf2, jd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                    TLRPC.User X12 = li7.s1(zd8Var.c2).X1(Long.valueOf(zd8Var.b1));
                    if (zd8Var.b1 < 0 || li7.s1(zd8Var.c2).n5(X12)) {
                        i = 1;
                    }
                    if (i != 0) {
                        ca7.d(valueOf2, true);
                    }
                    ca7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
                    this.h = valueOf2;
                    return;
                }
                return;
            }
            String str2 = yd8Var.a.caption;
            this.h = str2;
            CharSequence m3 = ay3.m(str2, jd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 != null && yd8Var.a.entities != null) {
                SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(ca7.D5(new SpannableStringBuilder(yd8Var.a.caption), yd8Var.a.entities, jd8Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(ay3.m(valueOf3, jd8Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.User X13 = li7.s1(zd8Var.c2).X1(Long.valueOf(zd8Var.b1));
                if (zd8Var.b1 < 0 || li7.s1(zd8Var.c2).n5(X13)) {
                    i = 1;
                }
                if (i != 0) {
                    ca7.d(valueOf3, true);
                }
                ca7.b(valueOf3, yd8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf3;
            }
        }
    }
}
