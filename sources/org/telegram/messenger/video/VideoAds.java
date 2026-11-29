package org.telegram.messenger.video;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.LruCache;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private v31 bulletin;
    private d41 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private bw5 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private jn8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new fhc(this, (byte) 1);

    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final mn showCrossAnimated;
        private final mn showTimerAnimated;
        private final long startTime;
        private final io timer;
        private final mn timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            io ioVar = new io(false, true, true);
            this.timer = ioVar;
            Paint paint = new Paint(1);
            this.paint = paint;
            this.paused = false;
            this.alpha = 255;
            this.parentView = view;
            this.startTime = System.currentTimeMillis() - j;
            this.min_display_duration = i * 1000;
            this.max_display_duration = i2 * 1000;
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            paint.setColor(-1);
            ioVar.setCallback(view);
            ioVar.b = 17;
            ioVar.w(hm.L(12.0f));
            ioVar.x(hm.n1("fonts/num.otf"));
            ioVar.N = hm.q.x;
            ioVar.u(-1);
            r53 r53Var = r53.h;
            this.showCrossAnimated = new mn(view, 0L, 420L, r53Var);
            this.showTimerAnimated = new mn(view, 0L, 420L, r53Var);
            this.timerScaleAnimated = new mn(view, 0L, 420L, r53Var);
        }

        @Override
        public void draw(Canvas canvas) {
            long currentTimeMillis;
            boolean z;
            float f;
            float centerX = getBounds().centerX();
            float centerY = getBounds().centerY();
            if (this.paused) {
                currentTimeMillis = this.pausedTime;
            } else {
                currentTimeMillis = System.currentTimeMillis();
            }
            long j = (currentTimeMillis - this.minusTime) - this.startTime;
            long max = Math.max(0L, this.min_display_duration - j);
            long j2 = this.min_display_duration;
            float f2 = ((float) max) / ((float) j2);
            int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
            boolean z2 = false;
            if (i < 0) {
                z = true;
            } else {
                z = false;
            }
            float d = this.showTimerAnimated.d(z);
            String valueOf = String.valueOf((int) Math.ceil(max / 1000.0d));
            mn mnVar = this.timerScaleAnimated;
            if (valueOf.length() >= 3) {
                f = 0.825f;
            } else if (valueOf.length() >= 2) {
                f = 0.875f;
            } else {
                f = 1.0f;
            }
            float e = mnVar.e(false, f);
            canvas.save();
            canvas.scale(e, e, centerX, centerY);
            this.timer.t(valueOf, true, true);
            this.timer.o(centerX - 1.0f, centerY - 1.0f, centerX + 1.0f, centerY + 1.0f);
            io ioVar = this.timer;
            ioVar.C = (int) (this.alpha * d);
            ioVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * d));
            this.paint.setStrokeWidth(hm.L(2.0f));
            RectF rectF = hm.P;
            rectF.set(centerX - hm.L(9.0f), centerY - hm.L(9.0f), hm.L(9.0f) + centerX, hm.L(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, this.paint);
            mn mnVar2 = this.showCrossAnimated;
            if ((1.0f - f2) * 360.0f > 75.0f) {
                z2 = true;
            }
            float d2 = mnVar2.d(z2);
            float R1 = hm.R1(centerX, hm.L(8.0f) + centerX, d);
            float R12 = hm.R1(centerY, centerY - hm.L(8.0f), d);
            float R13 = hm.R1(0.35f, 1.0f, d2) * hm.U1(d, hm.L(5.0f), hm.L(3.0f));
            this.paint.setAlpha((int) (this.alpha * d2));
            float f3 = R1 - R13;
            float f4 = R12 - R13;
            float f5 = R1 + R13;
            float f6 = R13 + R12;
            canvas.drawLine(f3, f4, f5, f6, this.paint);
            canvas.drawLine(f3, f6, f5, f4, this.paint);
            if (d > 0.0f) {
                this.parentView.invalidate();
            }
        }

        @Override
        public int getIntrinsicHeight() {
            return hm.L(24.0f);
        }

        @Override
        public int getIntrinsicWidth() {
            return hm.L(24.0f);
        }

        @Override
        public int getOpacity() {
            return -2;
        }

        public boolean isCrossAvailable() {
            long currentTimeMillis;
            if (this.paused) {
                currentTimeMillis = this.pausedTime;
            } else {
                currentTimeMillis = System.currentTimeMillis() - this.minusTime;
            }
            if (currentTimeMillis - this.startTime > this.min_display_duration) {
                return true;
            }
            return false;
        }

        @Override
        public void setAlpha(int i) {
            this.alpha = i;
        }

        public void setColor(int i) {
            this.timer.u(i);
            this.paint.setColor(i);
        }

        @Override
        public void setColorFilter(ColorFilter colorFilter) {
            this.timer.setColorFilter(colorFilter);
            this.paint.setColorFilter(colorFilter);
        }

        public void setPaused(boolean z) {
            if (this.paused == z) {
                return;
            }
            this.paused = z;
            if (z) {
                this.pausedTime = System.currentTimeMillis();
                return;
            }
            this.minusTime += System.currentTimeMillis() - this.pausedTime;
        }
    }

    public static class VideoAdsCache {
        final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
        int betweenDelay;
        long loadTime;
        boolean loaded;
        final int msgId;
        int startDelay;

        public VideoAdsCache(int i) {
            this.msgId = i;
        }
    }

    public static class VideoAdsLocation {
        int currentAccount;
        long dialogId;

        public VideoAdsLocation(int i, long j) {
            this.currentAccount = i;
            this.dialogId = j;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                VideoAdsLocation videoAdsLocation = (VideoAdsLocation) obj;
                if (this.currentAccount == videoAdsLocation.currentAccount && this.dialogId == videoAdsLocation.dialogId) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.currentAccount), Long.valueOf(this.dialogId));
        }
    }

    private VideoAds(int i, long j, int i2, d41 d41Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(d41Var);
    }

    private void checkPopupShownCallback() {
        if (this.lastPopupShown != isPopupShown()) {
            this.lastPopupShown = isPopupShown();
            Runnable runnable = this.onPopupCallback;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public static void dropCache() {
        cached.evictAll();
    }

    private void init(d41 d41Var) {
        this.bulletinFactory = d41Var;
        this.lastTime = System.currentTimeMillis();
        this.first = true;
        VideoAdsCache videoAdsCache = this.cache;
        if (videoAdsCache.loaded) {
            this.start_delay = videoAdsCache.startDelay;
            this.between_delay = videoAdsCache.betweenDelay;
            this.ads.addAll(videoAdsCache.ads);
            this.loaded = true;
            schedule();
            return;
        }
        load();
    }

    public void lambda$load$0(TLObject tLObject) {
        if (!this.loading) {
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_sponsoredMessages) {
            TLRPC.TL_messages_sponsoredMessages tL_messages_sponsoredMessages = (TLRPC.TL_messages_sponsoredMessages) tLObject;
            ye7.t1(this.currentAccount).k4(tL_messages_sponsoredMessages.users, false);
            ye7.t1(this.currentAccount).d4(tL_messages_sponsoredMessages.chats, false);
            this.ads.addAll(tL_messages_sponsoredMessages.messages);
            this.start_delay = tL_messages_sponsoredMessages.start_delay;
            this.between_delay = tL_messages_sponsoredMessages.between_delay;
            this.cache.ads.clear();
            this.cache.ads.addAll(tL_messages_sponsoredMessages.messages);
            VideoAdsCache videoAdsCache = this.cache;
            videoAdsCache.startDelay = tL_messages_sponsoredMessages.start_delay;
            videoAdsCache.betweenDelay = tL_messages_sponsoredMessages.between_delay;
        }
        this.cache.loadTime = System.currentTimeMillis();
        this.cache.loaded = true;
        this.loaded = true;
        this.loading = false;
        schedule();
    }

    public void lambda$load$1(TLObject tLObject, TLRPC.TL_error tL_error) {
        hm.c3(new mac(this, tLObject, (byte) 9));
    }

    public static void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        hm.g(tL_sponsoredMessage.additional_info);
    }

    public void lambda$show$12(bw5 bw5Var) {
        if (aec.h(this.currentAccount).p()) {
            bw5Var.u();
            v31 v31Var = this.bulletin;
            if (v31Var != null) {
                v31Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(nd6.M0(2131754481, null)).j();
            ye7.t1(this.currentAccount).n0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, bw5 bw5Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        d41 d41Var = this.bulletinFactory;
        e73 e73Var = new e73();
        fhc fhcVar = new fhc(this, (byte) 0);
        Objects.requireNonNull(bw5Var);
        vo1 vo1Var = new vo1(bw5Var, (byte) 12);
        int i2 = he9.v1;
        if (context == null) {
            return;
        }
        TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tL_messages_reportSponsoredMessage.random_id = bArr;
        tL_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new i35(context, e73Var, j, bArr, vo1Var, d41Var, fhcVar, i));
    }

    public void lambda$show$15(bw5 bw5Var) {
        if (aec.h(this.currentAccount).p()) {
            bw5Var.u();
            v31 v31Var = this.bulletin;
            if (v31Var != null) {
                v31Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(nd6.M0(2131754481, null)).j();
            ye7.t1(this.currentAccount).n0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$16(rfc rfcVar) {
        rfcVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    public void lambda$show$17(defpackage.v31 r22, final org.telegram.tgnet.TLRPC.TL_sponsoredMessage r23, android.content.Context r24, defpackage.wqb r25, org.telegram.messenger.video.VideoAds.AdLayout r26, defpackage.rfc r27, android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.VideoAds.lambda$show$17(v31, org.telegram.tgnet.TLRPC$TL_sponsoredMessage, android.content.Context, wqb, org.telegram.messenger.video.VideoAds$AdLayout, rfc, android.view.View):void");
    }

    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        m11.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, ye7.t1(aec.t0).m4.I2.f, false, false);
    }

    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            v31 v31Var = this.bulletin;
            if (v31Var != null) {
                v31Var.b();
            }
        } else if (aec.h(this.currentAccount).p()) {
            v31 v31Var2 = this.bulletin;
            if (v31Var2 != null) {
                v31Var2.b();
                this.bulletin = null;
            }
            ye7.t1(this.currentAccount).n0(true);
            this.bulletinFactory.c(nd6.M0(2131754481, null)).j();
        } else {
            showPremium();
        }
    }

    public void lambda$show$3(v31 v31Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        v31 v31Var2 = this.bulletin;
        if (v31Var2 != null && v31Var2 == v31Var) {
            v31Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
            v31Var2.i(true);
        }
    }

    public void lambda$show$4(v31 v31Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        v31 v31Var2 = this.bulletin;
        if (v31Var2 != null && v31Var2 == v31Var && bool.booleanValue() != zArr[0]) {
            boolean booleanValue = bool.booleanValue();
            zArr[0] = booleanValue;
            closeDrawable.setPaused(booleanValue);
            if (zArr[0]) {
                this.bulletin.i(false);
                jArr[0] = System.currentTimeMillis();
                hm.r(runnable);
                return;
            }
            hm.r(runnable);
            jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
            long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
            long j2 = (tL_sponsoredMessage.min_display_duration * 1000) - currentTimeMillis;
            long j3 = (tL_sponsoredMessage.max_display_duration * 1000) - currentTimeMillis;
            if (j3 <= 0) {
                v31 v31Var3 = this.bulletin;
                if (v31Var3 != null) {
                    v31Var3.b();
                    this.bulletin = null;
                }
            } else if (j2 <= 0) {
                v31 v31Var4 = this.bulletin;
                v31Var4.j = (int) j3;
                v31Var4.i(true);
            } else {
                hm.d3(runnable, j2);
            }
        }
    }

    public void lambda$show$5(v31 v31Var, boolean[] zArr) {
        v31 v31Var2 = this.bulletin;
        if (v31Var2 != null && v31Var2 == v31Var && !zArr[0]) {
            zArr[0] = true;
            bw5 bw5Var = this.currentMenu;
            if (bw5Var != null) {
                bw5Var.u();
                this.currentMenu = null;
            }
            this.bulletin = null;
            this.currentBulletinPassedTime = 0L;
            this.lastTime = System.currentTimeMillis();
            if (this.waitingPaused) {
                this.waitingTimeSince = System.currentTimeMillis();
            }
            if (!this.ads.isEmpty()) {
                this.ads.remove(0);
            }
            this.first = false;
            schedule();
        }
    }

    public void lambda$show$7(bw5 bw5Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        bw5Var.u();
        logSponsoredClicked(tL_sponsoredMessage);
        m11.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, ye7.t1(this.currentAccount).m4.I2.f, false, false);
    }

    public static boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        hm.g(tL_sponsoredMessage.url);
        return true;
    }

    public static void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        hm.g(tL_sponsoredMessage.sponsor_info);
    }

    public void lambda$showPremium$19(jn8 jn8Var) {
        if (jn8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (!this.loading && !this.loaded) {
            if (!aec.h(this.currentAccount).p() || !ye7.t1(this.currentAccount).K2()) {
                this.loading = true;
                TLRPC.TL_messages_getSponsoredMessages tL_messages_getSponsoredMessages = new TLRPC.TL_messages_getSponsoredMessages();
                tL_messages_getSponsoredMessages.peer = ye7.t1(this.currentAccount).k1(this.dialogId);
                tL_messages_getSponsoredMessages.flags |= 1;
                tL_messages_getSponsoredMessages.msg_id = this.msg_id;
                this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getSponsoredMessages, new qs9(this, (byte) 23));
            }
        }
    }

    public static VideoAds make(int i, long j, int i2, d41 d41Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, d41Var, videoAdsCache);
    }

    private void schedule() {
        int i;
        hm.r(this.showRunnable);
        if (this.loaded && !this.ads.isEmpty()) {
            if (this.first) {
                i = this.start_delay;
            } else {
                i = this.between_delay;
            }
            hm.d3(this.showRunnable, Math.max(0L, (i * 1000) - (System.currentTimeMillis() - this.lastTime)));
        }
    }

    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final TLRPC.TL_sponsoredMessage tL_sponsoredMessage = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        v31 v31Var = this.bulletin;
        if (v31Var != null) {
            v31Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        wqb wqbVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, wqbVar) {
            {
                VideoAds.this = this;
            }

            @Override
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.Y(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(tL_sponsoredMessage.title);
        yoa yoaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = brb.Fi;
        yoaVar.i(new AdOptionsDrawable(X2, brb.v0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.i(0, 0L, ep5.b(tL_sponsoredMessage.media.document), ep5.c(ad4.w(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize w = ad4.w(photo.sizes, 48, true, null, true);
                    adLayout.imageView.i(0, 0L, ep5.i(w, tL_sponsoredMessage.media.photo), ep5.i(ad4.w(tL_sponsoredMessage.media.photo.sizes, 48, true, w, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize w2 = ad4.w(photo2.sizes, 48, true, null, true);
                adLayout.imageView.i(0, 0L, ep5.i(w2, tL_sponsoredMessage.photo), ep5.i(ad4.w(tL_sponsoredMessage.photo.sizes, 48, true, w2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(brb.v0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new jmb(this, closeDrawable, (byte) 11));
        final v31 b = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final c9c c9cVar = new c9c(this, b, tL_sponsoredMessage, (byte) 5);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        rfc rfcVar = new rfc() {
            @Override
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, c9cVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        hm.d3(c9cVar, tL_sponsoredMessage.min_display_duration * 1000);
        v31 v31Var2 = this.bulletin;
        v31Var2.s = false;
        v31Var2.w = new c9c(this, b, new boolean[1], (byte) 6);
        adLayout.titleTextView.setRightDrawableOnClick(new t75(this, b, tL_sponsoredMessage, X, wqbVar, adLayout, rfcVar, (byte) 1));
        v31 v31Var3 = this.bulletin;
        jmb jmbVar = new jmb(this, tL_sponsoredMessage, (byte) 12);
        z21 z21Var = v31Var3.e;
        if (z21Var != null) {
            z21Var.setOnClickListener(jmbVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    public void showPremium() {
        jn8 jn8Var = this.premiumSheet;
        if (jn8Var != null) {
            jn8Var.dismiss();
            this.premiumSheet = null;
        }
        jn8 jn8Var2 = new jn8(new e() {
            {
                VideoAds.this = this;
            }

            @Override
            public Context getContext() {
                return hm.W(LaunchActivity.H1);
            }

            @Override
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override
            public Activity getParentActivity() {
                Activity W = hm.W(org.telegram.messenger.a.b);
                if (W == null) {
                    return LaunchActivity.H1;
                }
                return W;
            }
        }, 3, true);
        this.premiumSheet = jn8Var2;
        jn8Var2.n(new mac(this, jn8Var2, (byte) 8));
        jn8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        bw5 bw5Var = this.currentMenu;
        if (bw5Var == null || !bw5Var.E()) {
            jn8 jn8Var = this.premiumSheet;
            if (jn8Var != null && !jn8Var.J) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void logSponsoredClicked(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_clickSponsoredMessage tL_messages_clickSponsoredMessage = new TLRPC.TL_messages_clickSponsoredMessage();
        tL_messages_clickSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        tL_messages_clickSponsoredMessage.media = false;
        tL_messages_clickSponsoredMessage.fullscreen = false;
        boolean z = f21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_clickSponsoredMessage, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
        tL_messages_viewSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        boolean z = f21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_viewSponsoredMessage, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            hm.r(this.showRunnable);
            if (z) {
                this.waitingTimeSince = System.currentTimeMillis();
                return;
            }
            this.lastTime += System.currentTimeMillis() - this.waitingTimeSince;
            if (this.bulletin == null) {
                schedule();
            }
        }
    }

    public void stop() {
        if (this.bulletin != null) {
            this.currentBulletinPassedTime = System.currentTimeMillis() - this.bulletinShowTime;
            if (!this.ads.isEmpty() && this.currentBulletinPassedTime > this.ads.get(0).min_display_duration * 1000) {
                this.currentBulletinPassedTime = 0L;
                this.ads.remove(0);
                this.first = false;
            }
            this.bulletin.b();
            this.bulletin = null;
        } else {
            this.currentBulletinPassedTime = 0L;
        }
        bw5 bw5Var = this.currentMenu;
        if (bw5Var != null) {
            bw5Var.u();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        hm.r(this.showRunnable);
        setWaitingPaused(true);
    }

    public static class AdLayout extends q21 {
        public final ImageView buttonView;
        public final df0 imageView;
        private final LinearLayout linearLayout;
        public final n86 subtitleTextView;
        public final yoa titleTextView;

        public AdLayout(Context context, wqb wqbVar) {
            super(context, wqbVar);
            setBackground(getThemedColor(brb.wj));
            df0 df0Var = new df0(context);
            this.imageView = df0Var;
            df0Var.setRoundRadius(hm.L(48.0f));
            addView(df0Var, dve.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = brb.yj;
            getThemedColor(i);
            int i2 = brb.xj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, dve.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            yoa yoaVar = new yoa(context);
            this.titleTextView = yoaVar;
            yoaVar.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
            asb.W(yoaVar, i, wqbVar);
            yoaVar.setTextSize(14);
            yoaVar.setTypeface(hm.o());
            linearLayout.addView(yoaVar);
            n86 n86Var = new n86(context, null);
            this.subtitleTextView = n86Var;
            n86Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
            asb.X(n86Var, i, wqbVar);
            asb.G(n86Var, i2, wqbVar);
            n86Var.setTypeface(Typeface.SANS_SERIF);
            n86Var.setTextSize(1, 13.0f);
            linearLayout.addView(n86Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = brb.Fi;
            hg0 f0 = brb.f0(brb.p1(0.15f, getThemedColor(i3)), 7, -1);
            wrb K = asb.K(0.15f, i3);
            imageView.setBackground(f0);
            asb.j(imageView, f0, null, K, wqbVar);
            addView(imageView, dve.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(dve.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override
        public void onShow() {
            super.onShow();
        }

        @Override
        public void addColorKeys(HashSet hashSet) {
        }
    }

    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final qnb text = new qnb(nd6.M0(2131744883, null), 11.0f, hm.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = b10.e(context, 2131231248);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override
        public void draw(Canvas canvas) {
            RectF rectF = hm.P;
            rectF.set(getBounds());
            rectF.left += hm.L(4.0f);
            this.backgroundPaint.setColor(brb.p1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + hm.L(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - hm.L(12.99f), getBounds().centerY() - hm.L(5.665f), getBounds().right - hm.L(1.66f), hm.L(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override
        public int getIntrinsicHeight() {
            return hm.L(16.0f);
        }

        @Override
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + hm.L(4.0f) + hm.L(18.0f));
        }

        @Override
        public int getOpacity() {
            return -2;
        }

        @Override
        public void setAlpha(int i) {
            this.alpha = i / 255.0f;
        }

        @Override
        public void setColorFilter(ColorFilter colorFilter) {
        }
    }
}
