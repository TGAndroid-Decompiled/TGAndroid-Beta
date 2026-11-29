package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import java.io.File;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class w88 {
    public TL_stories.StoryItem a = null;
    public y8b b = null;
    public TL_stories.StoryItem c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public CharSequence h;
    public y9b i;
    public y9b j;
    public final x88 k;

    public w88(x88 x88Var) {
        this.k = x88Var;
    }

    public final boolean a() {
        y8b y8bVar = this.b;
        if (y8bVar != null) {
            return y8bVar.c.H0;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null) {
            if (!storyItem.noforwards) {
                if (storyItem.pinned) {
                    TLRPC.Chat N0 = ye7.t1(this.k.s2).N0(Long.valueOf(-storyItem.dialogId));
                    if (N0 != null && N0.noforwards) {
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
        x88 x88Var = this.k;
        w88 w88Var = x88Var.E1;
        if (w88Var.a != null) {
            int i = (x88Var.r1 > 0L ? 1 : (x88Var.r1 == 0L ? 0 : -1));
            int i2 = x88Var.s2;
            if (i > 0) {
                TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(x88Var.r1));
                if (nec.p(Y1) != null) {
                    if (w88Var.f) {
                        return String.format(Locale.US, "https://t.me/%1$s/s/live", nec.p(Y1));
                    }
                    return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", nec.p(Y1), Integer.valueOf(w88Var.a.id));
                }
                return null;
            }
            TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-x88Var.r1));
            if (de2.K(N0, false) == null) {
                return null;
            }
            if (w88Var.f) {
                return String.format(Locale.US, "https://t.me/%1$s/s/live", de2.K(N0, false));
            }
            return String.format(Locale.US, "https://t.me/%1$s/s/%2$s", de2.K(N0, false), Integer.valueOf(w88Var.a.id));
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
                return mk9.l(sb, this.a.media.photo.dc_id, "dc");
            } else if (messageMedia.document != null) {
                StringBuilder sb2 = new StringBuilder("doc#");
                sb2.append(this.a.media.document.id);
                sb2.append("at");
                return mk9.l(sb2, this.a.media.document.dc_id, "dc");
            } else {
                return "unknown";
            }
        } else if (this.b != null) {
            return "uploading from " + this.b.e;
        } else {
            return "unknown";
        }
    }

    public final y9b e() {
        TL_stories.StoryItem storyItem;
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio;
        y9b y9bVar = this.i;
        if (y9bVar == null && (storyItem = this.a) != null) {
            TLRPC.Document document = storyItem.music;
            y9b y9bVar2 = null;
            if (document != null && (tL_documentAttributeAudio = (TLRPC.TL_documentAttributeAudio) hm.V(TLRPC.TL_documentAttributeAudio.class, document.attributes)) != null) {
                String str = tL_documentAttributeAudio.title;
                String str2 = tL_documentAttributeAudio.performer;
                if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2)) {
                    y9bVar2 = new y9b();
                    y9bVar2.f = true;
                    y9bVar2.g = document;
                    if (TextUtils.isEmpty(str)) {
                        y9bVar2.k = new SpannableStringBuilder(y9b.d()).append((CharSequence) " ").append((CharSequence) str2);
                    } else if (TextUtils.isEmpty(str2)) {
                        y9bVar2.k = new SpannableStringBuilder(y9b.d()).append((CharSequence) " ").append((CharSequence) str);
                    } else {
                        SpannableStringBuilder append = new SpannableStringBuilder(y9b.d()).append((CharSequence) " ").append((CharSequence) str2);
                        y9bVar2.k = append;
                        int length = append.length();
                        y9bVar2.k.append((CharSequence) " ・ ");
                        y9bVar2.k.setSpan(new CharacterStyle(), length, y9bVar2.k.length(), 33);
                        y9bVar2.k.append((CharSequence) str);
                    }
                }
            }
            this.i = y9bVar2;
            return y9bVar2;
        }
        return y9bVar;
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
            x88 x88Var = this.k;
            if (messageMedia != null && messageMedia.getDocument() != null) {
                ad4.G(x88Var.s2);
                File I = ad4.I(z8b.B(x88Var.s2, this.a));
                if (I.exists()) {
                    return I;
                }
                TLRPC.Document document = this.a.media.document;
                if (document != null) {
                    File I2 = ad4.I(document);
                    if (I2.exists()) {
                        return I2;
                    }
                }
                ArrayList<TLRPC.Document> arrayList = this.a.media.alt_documents;
                int size = arrayList.size();
                while (i < size) {
                    TLRPC.Document document2 = arrayList.get(i);
                    i++;
                    TLRPC.Document document3 = document2;
                    if (document3 != null) {
                        File I3 = ad4.I(document3);
                        if (I3.exists()) {
                            return I3;
                        }
                    }
                }
                return ad4.I(this.a.media.getDocument());
            }
            TLRPC.MessageMedia messageMedia2 = this.a.media;
            if (messageMedia2 != null && (photo = messageMedia2.photo) != null) {
                TLRPC.PhotoSize w = ad4.w(photo.sizes, Integer.MAX_VALUE, false, null, false);
                ad4.G(x88Var.s2);
                File J = ad4.J(w, null, true, true);
                if (!J.exists()) {
                    ad4.G(x88Var.s2);
                    return ad4.J(w, null, false, true);
                }
                return J;
            }
        }
        return null;
    }

    public final y9b g() {
        ArrayList arrayList;
        TLRPC.Chat N0;
        CharSequence m2;
        TLRPC.Chat N02;
        CharSequence m22;
        CharSequence m23;
        String str;
        y9b y9bVar = this.j;
        if (y9bVar == null) {
            TL_stories.StoryItem storyItem = this.a;
            int i = 0;
            y9b y9bVar2 = null;
            if (storyItem != null) {
                int i2 = this.k.s2;
                if (storyItem.fwd_from != null) {
                    y9bVar2 = new y9b();
                    y9bVar2.a = i2;
                    TL_stories.StoryFwdHeader storyFwdHeader = storyItem.fwd_from;
                    TLRPC.Peer peer = storyFwdHeader.from;
                    if (peer != null) {
                        long n = fh3.n(peer);
                        y9bVar2.b = Long.valueOf(n);
                        if (n >= 0) {
                            y9bVar2.k = new SpannableStringBuilder(s67.g6()).append((CharSequence) " ").append((CharSequence) nec.r(ye7.t1(i2).Y1(Long.valueOf(n))));
                        } else {
                            TLRPC.Chat N03 = ye7.t1(i2).N0(Long.valueOf(-n));
                            if (de2.V(N03)) {
                                m23 = s67.F();
                            } else {
                                m23 = s67.m2();
                            }
                            SpannableStringBuilder append = new SpannableStringBuilder(m23).append((CharSequence) " ");
                            if (N03 != null) {
                                str = N03.title;
                            } else {
                                str = "";
                            }
                            y9bVar2.k = append.append((CharSequence) str);
                        }
                    } else if (storyFwdHeader.from_name != null) {
                        y9bVar2.k = new SpannableStringBuilder(s67.g6()).append((CharSequence) " ").append((CharSequence) storyItem.fwd_from.from_name);
                    }
                    y9bVar2.f = true;
                    TL_stories.StoryFwdHeader storyFwdHeader2 = storyItem.fwd_from;
                    if ((storyFwdHeader2.flags & 4) != 0) {
                        y9bVar2.c = Integer.valueOf(storyFwdHeader2.story_id);
                    }
                    y9bVar2.c();
                } else if (storyItem.media_areas != null) {
                    TL_stories.TL_mediaAreaChannelPost tL_mediaAreaChannelPost = null;
                    while (i < storyItem.media_areas.size()) {
                        if (storyItem.media_areas.get(i) instanceof TL_stories.TL_mediaAreaChannelPost) {
                            tL_mediaAreaChannelPost = (TL_stories.TL_mediaAreaChannelPost) storyItem.media_areas.get(i);
                        }
                        i++;
                    }
                    if (tL_mediaAreaChannelPost != null && (N02 = ye7.t1(i2).N0(Long.valueOf(tL_mediaAreaChannelPost.channel_id))) != null) {
                        y9bVar2 = new y9b();
                        y9bVar2.b = Long.valueOf(-N02.id);
                        y9bVar2.e = true;
                        y9bVar2.a = i2;
                        y9bVar2.f = true;
                        y9bVar2.d = Integer.valueOf(tL_mediaAreaChannelPost.msg_id);
                        if (de2.V(N02)) {
                            m22 = s67.F();
                        } else {
                            m22 = s67.m2();
                        }
                        y9bVar2.k = new SpannableStringBuilder(m22).append((CharSequence) " ").append((CharSequence) N02.title);
                    }
                }
                this.j = y9bVar2;
                return y9bVar2;
            }
            y8b y8bVar = this.b;
            if (y8bVar != null) {
                zab zabVar = y8bVar.c;
                if (zabVar != null) {
                    if (zabVar.n) {
                        y9bVar2 = new y9b();
                        y9bVar2.k = zabVar.p;
                        String str2 = zabVar.s;
                        y9bVar2.l = str2;
                        y9bVar2.f = TextUtils.isEmpty(str2);
                    } else if (zabVar.u && (arrayList = zabVar.v) != null && arrayList.size() > 0) {
                        s67 s67Var = (s67) zabVar.v.get(0);
                        long p = zab.p(s67Var);
                        if (p < 0 && (N0 = ye7.t1(s67Var.K1).N0(Long.valueOf(-p))) != null) {
                            y9bVar2 = new y9b();
                            y9bVar2.b = Long.valueOf(p);
                            y9bVar2.e = true;
                            y9bVar2.a = s67Var.K1;
                            y9bVar2.f = true;
                            Boolean C = zab.C(s67Var);
                            if (C != null) {
                                if (C.booleanValue()) {
                                    i = s67Var.k.fwd_from.channel_post;
                                } else {
                                    i = s67Var.e1();
                                }
                            }
                            y9bVar2.d = Integer.valueOf(i);
                            if (de2.V(N0)) {
                                m2 = s67.F();
                            } else {
                                m2 = s67.m2();
                            }
                            y9bVar2.k = new SpannableStringBuilder(m2).append((CharSequence) " ").append((CharSequence) N0.title);
                        }
                    }
                }
                this.j = y9bVar2;
                return y9bVar2;
            }
        }
        return y9bVar;
    }

    public final boolean h() {
        y8b y8bVar;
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
        return !y8bVar.c.Y;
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
        y8b y8bVar = this.b;
        if (y8bVar != null) {
            return y8bVar.s;
        }
        TL_stories.StoryItem storyItem = this.a;
        if (storyItem != null && (messageMedia = storyItem.media) != null && messageMedia.getDocument() != null) {
            TLRPC.Document document = this.a.media.getDocument();
            if (!s67.J4(document) && !"video/mp4".equals(document.mime_type)) {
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
        x88 x88Var = this.k;
        h88 h88Var = x88Var.A0;
        w88 w88Var = x88Var.E1;
        y8b y8bVar = w88Var.b;
        if (y8bVar != null) {
            CharSequence charSequence = y8bVar.c.C0;
            this.h = charSequence;
            CharSequence m = uw3.m(charSequence, h88Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m;
            if (m == null) {
                valueOf = new SpannableStringBuilder();
            } else {
                valueOf = SpannableStringBuilder.valueOf(m);
            }
            TLRPC.User Y1 = ye7.t1(x88Var.s2).Y1(Long.valueOf(x88Var.r1));
            if (x88Var.r1 < 0 || ye7.t1(x88Var.s2).n5(Y1)) {
                s67.d(valueOf, true);
                return;
            }
            return;
        }
        TL_stories.StoryItem storyItem = w88Var.a;
        if (storyItem != null) {
            if (storyItem.translated && storyItem.translatedText != null && TextUtils.equals(storyItem.translatedLng, s6c.H0())) {
                this.g = true;
                TLRPC.TL_textWithEntities tL_textWithEntities = w88Var.a.translatedText;
                String str = tL_textWithEntities.text;
                this.h = str;
                CharSequence m2 = uw3.m(str, h88Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
                this.h = m2;
                if (m2 != null && tL_textWithEntities.entities != null) {
                    SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(s67.A5(new SpannableStringBuilder(tL_textWithEntities.text), tL_textWithEntities.entities, h88Var.b0.getPaint().getFontMetricsInt(), false));
                    SpannableStringBuilder.valueOf(uw3.m(valueOf2, h88Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                    TLRPC.User Y12 = ye7.t1(x88Var.s2).Y1(Long.valueOf(x88Var.r1));
                    if (x88Var.r1 < 0 || ye7.t1(x88Var.s2).n5(Y12)) {
                        i = 1;
                    }
                    if (i != 0) {
                        s67.d(valueOf2, true);
                    }
                    s67.b(valueOf2, tL_textWithEntities.entities, false, true, true, false, i ^ 1);
                    this.h = valueOf2;
                    return;
                }
                return;
            }
            String str2 = w88Var.a.caption;
            this.h = str2;
            CharSequence m3 = uw3.m(str2, h88Var.b0.getPaint().getFontMetricsInt(), false, null, 0);
            this.h = m3;
            if (m3 != null && w88Var.a.entities != null) {
                SpannableStringBuilder valueOf3 = SpannableStringBuilder.valueOf(s67.A5(new SpannableStringBuilder(w88Var.a.caption), w88Var.a.entities, h88Var.b0.getPaint().getFontMetricsInt(), false));
                SpannableStringBuilder.valueOf(uw3.m(valueOf3, h88Var.b0.getPaint().getFontMetricsInt(), false, null, 0));
                TLRPC.User Y13 = ye7.t1(x88Var.s2).Y1(Long.valueOf(x88Var.r1));
                if (x88Var.r1 < 0 || ye7.t1(x88Var.s2).n5(Y13)) {
                    i = 1;
                }
                if (i != 0) {
                    s67.d(valueOf3, true);
                }
                s67.b(valueOf3, w88Var.a.entities, false, true, true, false, i ^ 1);
                this.h = valueOf3;
            }
        }
    }
}
