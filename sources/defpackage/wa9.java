package defpackage;

import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_contacts_exportContactToken;
import org.telegram.tlgen.TLMethod_contacts_exportNoPaidMessagesToken;
import org.telegram.tlgen.TLMethod_messages_setShareTheme;
public final class wa9 implements tw7 {
    public static final LongSparseArray[] J = new LongSparseArray[4];
    public boolean E;
    public boolean F;
    public TLRPC.ShareTheme I;
    public final int a;
    public final hb9 b;
    public final ua9 c;
    public boolean e;
    public TLRPC.TL_exportedNoPaidMessagesToken f;
    public long h;
    public int n;
    public TLRPC.TL_exportedContactToken r;
    public long s;
    public TLRPC.ShareTheme w;
    public int x;
    public boolean y;
    public byte d = 0;
    public final ta9 G = new Runnable(this) {
        public final wa9 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            wa9 wa9Var = this.b;
            switch (b) {
                case 0:
                    wa9Var.p();
                    return;
                default:
                    wa9Var.o();
                    return;
            }
        }
    };
    public final ta9 H = new Runnable(this) {
        public final wa9 b;

        {
            this.b = this;
        }

        @Override
        public final void run() {
            byte b = r2;
            wa9 wa9Var = this.b;
            switch (b) {
                case 0:
                    wa9Var.p();
                    return;
                default:
                    wa9Var.o();
                    return;
            }
        }
    };

    public wa9(int i, hb9 hb9Var, ua9 ua9Var) {
        this.a = i;
        this.b = hb9Var;
        this.c = ua9Var;
    }

    public static LongSparseArray h(int i) {
        LongSparseArray[] longSparseArrayArr = J;
        if (longSparseArrayArr[i] == null) {
            longSparseArrayArr[i] = new LongSparseArray();
        }
        return longSparseArrayArr[i];
    }

    public static byte[] q(TLObject tLObject) {
        try {
            SerializedData serializedData = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData);
            byte[] byteArray = serializedData.toByteArray();
            serializedData.cleanup();
            return byteArray;
        } catch (Exception e) {
            zf4.g(e, true);
            return null;
        }
    }

    public final void a(TLRPC.ShareTheme shareTheme) {
        ArrayList<TLRPC.Reaction> arrayList;
        float f;
        this.I = shareTheme;
        boolean z = shareTheme instanceof TLRPC.TL_shareThemeGift;
        boolean z2 = false;
        hb9 hb9Var = this.b;
        if (z) {
            TL_stars.StarGift starGift = ((TLRPC.TL_shareThemeGift) shareTheme).stargift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
                ArrayList arrayList2 = hb9Var.w1;
                int i = 0;
                while (true) {
                    if (i < arrayList2.size()) {
                        if (((TL_stars.TL_starGiftUnique) arrayList2.get(i)).id == tL_starGiftUnique.id) {
                            break;
                        }
                        i++;
                    } else {
                        i = -1;
                        break;
                    }
                }
                if (i < 0) {
                    arrayList2.add(0, tL_starGiftUnique);
                    i = 0;
                }
                eb9 eb9Var = hb9Var.G;
                if (eb9Var.a == 2 && eb9Var.q == i) {
                    return;
                }
                hb9Var.g2 = true;
                hb9Var.J.clear();
                Runnable runnable = hb9Var.f2;
                if (runnable != null) {
                    runnable.run();
                }
                hb9Var.M7 = i;
                if (hb9Var.h2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                hb9Var.O7 = f;
                hb9Var.P7 = 1.0f;
                hb9Var.I0(hb9Var.getWidth() / 2.0f, (hb9Var.l() / 2.0f) + hb9Var.m(), i);
                hb9Var.g2 = false;
                return;
            }
        }
        if (shareTheme instanceof TLRPC.TL_shareThemeEmojiBackdrop) {
            TLRPC.TL_shareThemeEmojiBackdrop tL_shareThemeEmojiBackdrop = (TLRPC.TL_shareThemeEmojiBackdrop) shareTheme;
            int i2 = tL_shareThemeEmojiBackdrop.flags;
            if ((i2 & 1) != 0) {
                z2 = true;
            }
            int i3 = tL_shareThemeEmojiBackdrop.backdrop_id;
            if ((i2 & 2) != 0) {
                arrayList = tL_shareThemeEmojiBackdrop.emojis;
            } else {
                arrayList = null;
            }
            hb9Var.e(i3, arrayList, z2);
            return;
        }
        hb9Var.d(hb9.G9);
    }

    public final void b() {
        this.w = null;
        bm.r(this.H);
        int i = this.a;
        LongSparseArray h = h(i);
        long j = this.c.f;
        va9 va9Var = (va9) h.get(j);
        if (va9Var != null && va9Var.b == 0) {
            h(i).remove(j);
        }
    }

    public final TLRPC.TL_exportedNoPaidMessagesToken c() {
        String string = f().getString("qrNoPaidToken", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken = new TLRPC.TL_exportedNoPaidMessagesToken();
        tL_exportedNoPaidMessagesToken.token = string;
        tL_exportedNoPaidMessagesToken.url = f().getString("qrNoPaidUrl", null);
        return tL_exportedNoPaidMessagesToken;
    }

    public final String d(TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken) {
        ua9 ua9Var = this.c;
        String str = ua9Var.a;
        if (TextUtils.isEmpty(tL_exportedNoPaidMessagesToken.url) && str != null && !ua9Var.d) {
            return str + "?free=" + tL_exportedNoPaidMessagesToken.token;
        } else if (TextUtils.isEmpty(tL_exportedNoPaidMessagesToken.url)) {
            return null;
        } else {
            return tL_exportedNoPaidMessagesToken.url;
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.ChatFull chatFull;
        long j = this.c.f;
        if (i == xw7.m0) {
            r();
        } else if (i == xw7.G0) {
            if (((Long) objArr[0]).longValue() == j) {
                i(((TLRPC.UserFull) objArr[1]).share_theme);
            }
        } else if (i == xw7.V && (chatFull = (TLRPC.ChatFull) objArr[0]) != null && (-chatFull.id) == j) {
            i(chatFull.share_theme);
        }
    }

    public final TLRPC.InputPeer e() {
        ua9 ua9Var = this.c;
        if (ua9Var.e) {
            return new TLRPC.TL_inputPeerSelf();
        }
        TLRPC.InputPeer l1 = pk7.u1(this.a).l1(ua9Var.f);
        if (l1 instanceof TLRPC.TL_inputPeerEmpty) {
            return null;
        }
        return l1;
    }

    public final SharedPreferences f() {
        return pk7.u1(this.a).a4;
    }

    public final void g() {
        int i = this.a;
        pk7 u1 = pk7.u1(i);
        long j = this.c.f;
        if (j > 0) {
            TLRPC.User Z1 = u1.Z1(Long.valueOf(j));
            if (Z1 != null) {
                xw7.f(i).b(this, xw7.G0);
                u1.q3(0, Z1, true);
                return;
            }
            return;
        }
        TLRPC.Chat M0 = u1.M0(Long.valueOf(-j));
        if (M0 == null) {
            return;
        }
        xw7.f(i).b(this, xw7.V);
        en7.a0(i).H0(M0.id, bf2.T(M0), null, true, false, 0);
    }

    public final void i(TLRPC.ShareTheme shareTheme) {
        long j = this.c.f;
        if (!this.F) {
            if (shareTheme == null) {
                shareTheme = new TLRPC.TL_shareThemeDefault();
            }
            int i = this.a;
            va9 va9Var = (va9) h(i).get(j);
            if (va9Var != null) {
                TLRPC.ShareTheme shareTheme2 = va9Var.a;
                byte[] q = q(shareTheme);
                byte[] q2 = q(shareTheme2);
                if (q != null && Arrays.equals(q, q2)) {
                    h(i).remove(j);
                } else if (va9Var.b != 0 && SystemClock.elapsedRealtime() - va9Var.b >= 10000) {
                    h(i).remove(j);
                } else {
                    k(va9Var.a);
                    return;
                }
            }
            if (!this.y) {
                TLRPC.ShareTheme shareTheme3 = this.I;
                if (shareTheme3 == null) {
                    hb9 hb9Var = this.b;
                    hb9Var.setInstantTheme(true);
                    a(shareTheme);
                    hb9Var.setInstantTheme(false);
                    return;
                }
                byte[] q3 = q(shareTheme);
                byte[] q4 = q(shareTheme3);
                if (q3 != null && Arrays.equals(q3, q4)) {
                    return;
                }
                a(shareTheme);
            }
        }
    }

    public final void j() {
        TLRPC.TL_shareThemeGift tL_shareThemeGift;
        this.y = true;
        boolean z = false;
        this.E = false;
        ua9 ua9Var = this.c;
        if (!ua9Var.g) {
            return;
        }
        hb9 hb9Var = this.b;
        TL_stars.TL_starGiftUnique themeGift = hb9Var.getThemeGift();
        ArrayList<TLRPC.Reaction> pickedEmoji = hb9Var.getPickedEmoji();
        TLRPC.TL_shareThemeGift tL_shareThemeGift2 = null;
        r6 = null;
        r6 = null;
        TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat = null;
        tL_shareThemeGift2 = null;
        if (themeGift != null) {
            if (ua9Var.e) {
                if (!TextUtils.isEmpty(themeGift.slug)) {
                    ?? tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                    tL_inputSavedStarGiftSlug.slug = themeGift.slug;
                    tL_inputSavedStarGiftChat = tL_inputSavedStarGiftSlug;
                }
            } else {
                long themeGiftSavedId = hb9Var.getThemeGiftSavedId();
                TLRPC.InputPeer e = e();
                if (themeGiftSavedId != 0 && e != null) {
                    TL_stars.TL_inputSavedStarGiftChat tL_inputSavedStarGiftChat2 = new TL_stars.TL_inputSavedStarGiftChat();
                    tL_inputSavedStarGiftChat2.peer = e;
                    tL_inputSavedStarGiftChat2.saved_id = themeGiftSavedId;
                    tL_inputSavedStarGiftChat = tL_inputSavedStarGiftChat2;
                }
            }
            if (tL_inputSavedStarGiftChat == null) {
                b();
                return;
            }
            ?? tL_inputShareThemeGift = new TLRPC.TL_inputShareThemeGift();
            tL_inputShareThemeGift.stargift = tL_inputSavedStarGiftChat;
            tL_shareThemeGift2 = new TLRPC.TL_shareThemeGift();
            tL_shareThemeGift2.stargift = themeGift;
            tL_shareThemeGift = tL_inputShareThemeGift;
        } else {
            int themeBackdropIndex = hb9Var.getThemeBackdropIndex();
            if (themeBackdropIndex >= 0 && themeBackdropIndex != hb9.G9) {
                z = true;
            }
            if (z) {
                if (we0.h == null) {
                    b();
                    this.E = true;
                    return;
                }
            } else if (pickedEmoji.isEmpty()) {
                tL_shareThemeGift = new TLRPC.TL_shareThemeDefault();
            }
            ?? tL_shareThemeEmojiBackdrop = new TLRPC.TL_shareThemeEmojiBackdrop();
            if (z) {
                tL_shareThemeEmojiBackdrop.flags |= 1;
                tL_shareThemeEmojiBackdrop.backdrop_id = we0.h[themeBackdropIndex];
            }
            if (!pickedEmoji.isEmpty()) {
                tL_shareThemeEmojiBackdrop.flags |= 2;
                tL_shareThemeEmojiBackdrop.emojis = pickedEmoji;
            }
            tL_shareThemeGift = tL_shareThemeEmojiBackdrop;
        }
        if (tL_shareThemeGift2 == null) {
            tL_shareThemeGift2 = tL_shareThemeGift;
        }
        this.I = tL_shareThemeGift2;
        ?? obj = new Object();
        obj.a = tL_shareThemeGift2;
        h(this.a).put(ua9Var.f, obj);
        k(this.I);
        this.w = tL_shareThemeGift;
        ta9 ta9Var = this.H;
        bm.r(ta9Var);
        bm.h3(ta9Var, 700L);
    }

    public final void k(TLRPC.ShareTheme shareTheme) {
        int i = this.a;
        pk7 u1 = pk7.u1(i);
        long j = this.c.f;
        if (j > 0) {
            TLRPC.UserFull a2 = u1.a2(j);
            if (a2 != null) {
                a2.share_theme = shareTheme;
                en7.a0(i).p2(a2, false);
                return;
            }
            return;
        }
        TLRPC.ChatFull N0 = u1.N0(-j);
        if (N0 != null) {
            N0.share_theme = shareTheme;
            en7.a0(i).S1(N0, false);
        }
    }

    public final void l() {
        this.F = true;
        int i = this.a;
        xw7.f(i).n(this, xw7.m0);
        xw7.f(i).n(this, xw7.G0);
        xw7.f(i).n(this, xw7.V);
        bm.r(this.G);
        bm.r(this.H);
        o();
        if (this.n != 0) {
            ConnectionsManager.getInstance(i).cancelRequest(this.n, true);
            this.n = 0;
        }
    }

    public final void m() {
        this.s = SystemClock.elapsedRealtime();
        pk7 u1 = pk7.u1(this.a);
        qc7 qc7Var = new qc7(this, (byte) 23);
        if (u1.Q4) {
            return;
        }
        TLRPC.TL_exportedContactToken tL_exportedContactToken = u1.R4;
        if (tL_exportedContactToken != null && tL_exportedContactToken.expires > System.currentTimeMillis() / 1000) {
            qc7Var.a(u1.R4);
            return;
        }
        u1.Q4 = true;
        u1.getConnectionsManager().sendRequest(new TLMethod_contacts_exportContactToken(), new ig7(u1, qc7Var, System.currentTimeMillis(), (byte) 8));
    }

    public final void n(boolean z, boolean z2) {
        int i = this.n;
        int i2 = this.a;
        if (i != 0) {
            ConnectionsManager.getInstance(i2).cancelRequest(this.n, true);
        }
        TLMethod_contacts_exportNoPaidMessagesToken tLMethod_contacts_exportNoPaidMessagesToken = new TLMethod_contacts_exportNoPaidMessagesToken();
        tLMethod_contacts_exportNoPaidMessagesToken.revoke = z;
        tLMethod_contacts_exportNoPaidMessagesToken.temporary = z2;
        int sendRequestTyped = ConnectionsManager.getInstance(i2).sendRequestTyped(tLMethod_contacts_exportNoPaidMessagesToken, new tc((byte) 0), new zg2(this, r6, z2, (byte) 2));
        this.n = sendRequestTyped;
        int[] iArr = {sendRequestTyped};
    }

    public final void o() {
        if (this.w != null) {
            TLMethod_messages_setShareTheme tLMethod_messages_setShareTheme = new TLMethod_messages_setShareTheme();
            TLRPC.InputPeer e = e();
            tLMethod_messages_setShareTheme.peer = e;
            tLMethod_messages_setShareTheme.theme = this.w;
            this.w = null;
            if (e == null) {
                return;
            }
            int i = this.x;
            int i2 = this.a;
            if (i != 0) {
                ConnectionsManager.getInstance(i2).cancelRequest(this.x, true);
            }
            LongSparseArray h = h(i2);
            ua9 ua9Var = this.c;
            va9 va9Var = (va9) h.get(ua9Var.f);
            long j = ua9Var.f;
            int i3 = this.a;
            int sendRequestTyped = ConnectionsManager.getInstance(i3).sendRequestTyped(tLMethod_messages_setShareTheme, new tc((byte) 0), new hh(this, r7, va9Var, i3, j));
            this.x = sendRequestTyped;
            int[] iArr = {sendRequestTyped};
        }
    }

    public final void p() {
        TLRPC.TL_exportedNoPaidMessagesToken tL_exportedNoPaidMessagesToken;
        ta9 ta9Var = this.G;
        bm.r(ta9Var);
        if (this.F) {
            return;
        }
        if (this.d == 1 && this.n == 0 && (this.f == null || SystemClock.elapsedRealtime() - this.h >= 30000 || ((tL_exportedNoPaidMessagesToken = this.f) != null && tL_exportedNoPaidMessagesToken.expires != 0 && ConnectionsManager.getInstance(this.a).getCurrentTime() >= this.f.expires - 5))) {
            n(false, true);
        }
        if (this.c.d && ((this.r == null || System.currentTimeMillis() / 1000 >= this.r.expires) && SystemClock.elapsedRealtime() - this.s >= 5000)) {
            m();
        }
        bm.h3(ta9Var, 1000L);
    }

    public final void r() {
        long j;
        int i = this.a;
        TLRPC.GlobalPrivacySettings globalPrivacySettings = yx2.r(i).Y;
        if (globalPrivacySettings == null) {
            yx2.r(i).B();
            j = 0;
        } else {
            j = globalPrivacySettings.noncontact_peers_paid_stars;
        }
        hb9 hb9Var = this.b;
        hb9Var.setFeeStars(j);
        if (j > 0 && !this.e) {
            this.e = true;
            if (!this.c.d && this.d == 0 && f().getBoolean("qrNoPaidPermanent", false)) {
                this.d = (byte) 2;
                hb9Var.w0 = true;
                hb9Var.x0 = false;
                hb9Var.C0 = 1.0f;
                hb9Var.E0 = 1.0f;
                hb9Var.D0 = 1.0f;
                hb9Var.G0 = true;
                hb9Var.H0 = 1.0f;
                hb9Var.B2 = null;
                hb9Var.C2 = -1;
                hb9Var.t1(false);
                hb9Var.invalidate();
                TLRPC.TL_exportedNoPaidMessagesToken c = c();
                this.f = c;
                if (c != null) {
                    hb9Var.setFreeLink(d(c));
                }
                n(false, false);
            }
        }
    }
}
