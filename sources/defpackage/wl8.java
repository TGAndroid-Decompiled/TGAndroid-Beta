package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class wl8 {
    public TL_stories.StoryItem a = null;
    public unb b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public uob i;
    public uob j;
    public final xl8 k;

    public wl8(xl8 xl8Var) {
        this.k = xl8Var;
    }

    public final boolean a() {
        unb unbVar = this.b;
        if (unbVar != null) {
            return unbVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            if (!storyItem.noforwards) {
                if (storyItem.pinned) {
                    TLRPC.Chat M0 = ep7.s1(this.k.g2).M0(Long.valueOf(-storyItem.dialogId));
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
        xl8 xl8Var = this.k;
        wl8 wl8Var = xl8Var.s1;
        if (wl8Var.a != null) {
            int i = (xl8Var.f1 > 0L ? 1 : (xl8Var.f1 == 0L ? 0 : -1));
            int i2 = xl8Var.g2;
            if (i > 0) {
                TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(xl8Var.f1));
                if (muc.p(X1) != null) {
                    if (wl8Var.f) {
                        return String.format(Locale.US, "https://t.me/%1$s/s/live", muc.p(X1));
                    }
                    return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", muc.p(X1), Integer.valueOf(wl8Var.a.id));
                }
                return null;
            }
            TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-xl8Var.f1));
            if (dg2.K(M0, false) == null) {
                return null;
            }
            if (wl8Var.f) {
                return String.format(Locale.US, "https://t.me/%1$s/s/live", dg2.K(M0, false));
            }
            return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", dg2.K(M0, false), Integer.valueOf(wl8Var.a.id));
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
                return cyb.h(sb, this.a.media.photo.dc_id, "dc");
            } else if (messageMedia.document != null) {
                StringBuilder sb2 = new StringBuilder("doc#");
                sb2.append(this.a.media.document.id);
                sb2.append("at");
                return cyb.h(sb2, this.a.media.document.dc_id, "dc");
            } else {
                return "unknown";
            }
        } else if (this.b != null) {
            return "uploading from " + this.b.e;
        } else {
            return "unknown";
        }
    }

    public final uob e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        uob uobVar = this.i;
        if (uobVar == null && (storyItem = this.a) != null) {
            TLRPC.Document document = storyItem.music;
            uob uobVar2 = null;
            if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) cm.W(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
                String str = tL_documentAttributeAudio.title;
                String str2 = tL_documentAttributeAudio.performer;
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    uobVar2 = new uob();
                    uobVar2.f = true;
                    uobVar2.g = document;
                    if (TextUtils.isEmpty(str)) {
                        uobVar2.k = new SpannableStringBuilder(uob.d()).append((CharSequence) " ").append((CharSequence) str2);
                    } else if (TextUtils.isEmpty(str2)) {
                        uobVar2.k = new SpannableStringBuilder(uob.d()).append((CharSequence) " ").append((CharSequence) str);
                    } else {
                        SpannableStringBuilder append = new SpannableStringBuilder(uob.d()).append((CharSequence) " ").append((CharSequence) str2);
                        uobVar2.k = append;
                        int length = append.length();
                        uobVar2.k.append((CharSequence) " ・ ");
                        uobVar2.k.setSpan(new CharacterStyle(), length, uobVar2.k.length(), 33);
                        uobVar2.k.append((CharSequence) str);
                    }
                }
            }
            this.i = uobVar2;
            return uobVar2;
        }
        return uobVar;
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
            xl8 xl8Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                kj4.H(xl8Var.g2);
                File K = kj4.K(vnb.B(xl8Var.g2, this.a));
                if (K.exists()) {
                    return K;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File K2 = kj4.K(document);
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
                        File K3 = kj4.K(document3);
                        if (K3.exists()) {
                            return K3;
                        }
                    }
                }
                return kj4.K(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize x = kj4.x(photo.sizes, Integer.MAX_VALUE, false, null, false);
                kj4.H(xl8Var.g2);
                File L = kj4.L(x, null, true, true);
                if (!L.exists()) {
                    kj4.H(xl8Var.g2);
                    return kj4.L(x, null, false, true);
                }
                return L;
            }
        }
        return null;
    }

    public final uob g() {
        ArrayList arrayList;
        TLRPC.Chat M0;
        CharSequence q2;
        TLRPC.Chat M02;
        CharSequence q22;
        CharSequence q23;
        String str;
        uob uobVar = this.j;
        if (uobVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            int i = 0;
            uob uobVar2 = null;
            if (storyItem != null) {
                int i2 = this.k.g2;
                if (storyItem.fwd_from != null) {
                    uobVar2 = new uob();
                    uobVar2.a = i2;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = gl3.n(peer);
                        uobVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            uobVar2.k = new SpannableStringBuilder(ug7.o6()).append((CharSequence) " ").append((CharSequence) muc.r(ep7.s1(i2).X1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat M03 = ep7.s1(i2).M0(Long.valueOf(-n));
                            if (dg2.V(M03)) {
                                q23 = ug7.F();
                            } else {
                                q23 = ug7.q2();
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(q23).append((CharSequence) " ");
                            if (M03 != null) {
                                str = M03.title;
                            } else {
                                str = "";
                            }
                            uobVar2.k = append.append((CharSequence) str);
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        uobVar2.k = new SpannableStringBuilder(ug7.o6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    uobVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        uobVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    uobVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (i < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(i) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(i);
                        }
                        i++;
                    }
                    if (tL_mediaAreaChannelPost != null && (M02 = ep7.s1(i2).M0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        uobVar2 = new uob();
                        uobVar2.b = Long.valueOf(-M02.id);
                        uobVar2.e = true;
                        uobVar2.a = i2;
                        uobVar2.f = true;
                        uobVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        if (dg2.V(M02)) {
                            q22 = ug7.F();
                        } else {
                            q22 = ug7.q2();
                        }
                        uobVar2.k = new SpannableStringBuilder(q22).append((CharSequence) " ").append((CharSequence) M02.title);
                    }
                }
                this.j = uobVar2;
                return uobVar2;
            }
            unb unbVar = this.b;
            if (unbVar != null) {
                aqb aqbVar = unbVar.c;
                if (aqbVar != null) {
                    if (aqbVar.n) {
                        uobVar2 = new uob();
                        uobVar2.k = aqbVar.p;
                        String str2 = aqbVar.s;
                        uobVar2.l = str2;
                        uobVar2.f = TextUtils.isEmpty(str2);
                    } else if (aqbVar.u && (arrayList = aqbVar.v) != null && arrayList.size() > 0) {
                        ug7 ug7Var = (ug7) aqbVar.v.get(0);
                        long p = aqb.p(ug7Var);
                        if (p < 0 && (M0 = ep7.s1(ug7Var.K1).M0(Long.valueOf(-p))) != null) {
                            uobVar2 = new uob();
                            uobVar2.b = Long.valueOf(p);
                            uobVar2.e = true;
                            uobVar2.a = ug7Var.K1;
                            uobVar2.f = true;
                            Boolean C = aqb.C(ug7Var);
                            if (C != null) {
                                if (C.booleanValue()) {
                                    i = ug7Var.k.fwd_from.channel_post;
                                } else {
                                    i = ug7Var.f1();
                                }
                            }
                            uobVar2.d = Integer.valueOf(i);
                            if (dg2.V(M0)) {
                                q2 = ug7.F();
                            } else {
                                q2 = ug7.q2();
                            }
                            uobVar2.k = new SpannableStringBuilder(q2).append((CharSequence) " ").append((CharSequence) M0.title);
                        }
                    }
                }
                this.j = uobVar2;
                return uobVar2;
            }
        }
        return uobVar;
    }

    public final boolean h() {
        unb unbVar;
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
        return !unbVar.c.Y;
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
        unb unbVar = this.b;
        if (unbVar != null) {
            return unbVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            if (!ug7.P4(document) && !"video/mp4".equals(document.mime_type)) {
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
        xl8 xl8Var = this.k;
        il8 il8Var = xl8Var.o0;
        wl8 wl8Var = xl8Var.s1;
        unb unbVar = wl8Var.b;
        if (unbVar != null) {
            CharSequence charSequence = unbVar.c.C0;
            this.h = charSequence;
            CharSequence m = m14.m(charSequence, il8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            if (m == null) {
                valueOf = new SpannableStringBuilder();
            } else {
                valueOf = SpannableStringBuilder.valueOf(m);
            }
            TLRPC.User X1 = ep7.s1(xl8Var.g2).X1(Long.valueOf(xl8Var.f1));
            if (xl8Var.f1 < 0 || ep7.s1(xl8Var.g2).n5(X1)) {
                ug7.d(valueOf, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = wl8Var.a;
        if (storyItem != null) {
            if (storyItem.translated && storyItem.translatedText != null && TextUtils.equals(storyItem.translatedLng, rmc.C0())) {
                this.g = true;
                TLRPC.TL_textWithEntities tL_textWithEntities = wl8Var.a.translatedText;
                String str = tL_textWithEntities.text;
                this.h = str;
                CharSequence m2 = m14.m(str, il8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 != null && tL_textWithEntities.entities != null) {
                    SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(ug7.H5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, il8Var.e0.getPaint().getFontMetricsInt(), false));
                    SpannableStringBuilder.valueOf(m14.m(valueOf2, il8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
                    TLRPC.User X12 = ep7.s1(xl8Var.g2).X1(Long.valueOf(xl8Var.f1));
                    if (xl8Var.f1 < 0 || ep7.s1(xl8Var.g2).n5(X12)) {
                        i = 1;
                    }
                    if (i != 0) {
                        ug7.d(valueOf2, true);
                    }
                    ug7.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
                    this.h = valueOf2;
                    return;
                }
                return;
            }
            String str2 = wl8Var.a.caption;
            this.h = str2;
            CharSequence m3 = m14.m(str2, il8Var.e0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 != null && wl8Var.a.entities != null) {
                SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(ug7.H5(new SpannableStringBuilder(wl8Var.a.caption), wl8Var.a.entities, il8Var.e0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(m14.m(valueOf3, il8Var.e0.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.User X13 = ep7.s1(xl8Var.g2).X1(Long.valueOf(xl8Var.f1));
                if (xl8Var.f1 < 0 || ep7.s1(xl8Var.g2).n5(X13)) {
                    i = 1;
                }
                if (i != 0) {
                    ug7.d(valueOf3, true);
                }
                ug7.b(valueOf3, wl8Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf3;
            }
        }
    }
}
