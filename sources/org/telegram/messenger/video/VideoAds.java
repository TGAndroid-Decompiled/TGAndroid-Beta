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
import org.telegram.tlgen.TLMethod_messages_clickSponsoredMessage;
import org.telegram.tlgen.TLMethod_messages_getSponsoredMessages;
import org.telegram.tlgen.TLMethod_messages_reportSponsoredMessage;
import org.telegram.tlgen.TLMethod_messages_viewSponsoredMessage;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private w51 bulletin;
    private d61 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private g76 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private z19 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new b0d(this, (byte) 1);

    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final io showCrossAnimated;
        private final io showTimerAnimated;
        private final long startTime;
        private final jp timer;
        private final io timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            jp jpVar = new jp(false, true, true);
            this.timer = jpVar;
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
            jpVar.setCallback(view);
            jpVar.b = 17;
            jpVar.w(cn.M(12.0f));
            jpVar.x(cn.r1("fonts/num.otf"));
            jpVar.N = cn.q.x;
            jpVar.u(-1);
            m93 m93Var = m93.h;
            this.showCrossAnimated = new io(view, 0L, 420L, m93Var);
            this.showTimerAnimated = new io(view, 0L, 420L, m93Var);
            this.timerScaleAnimated = new io(view, 0L, 420L, m93Var);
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
            float e = this.showTimerAnimated.e(z);
            String valueOf = String.valueOf((int) Math.ceil(max / 1000.0d));
            io ioVar = this.timerScaleAnimated;
            if (valueOf.length() >= 3) {
                f = 0.825f;
            } else if (valueOf.length() >= 2) {
                f = 0.875f;
            } else {
                f = 1.0f;
            }
            float f3 = ioVar.f(false, f);
            canvas.save();
            canvas.scale(f3, f3, centerX, centerY);
            this.timer.t(valueOf, true, true);
            this.timer.o(centerX - 1.0f, centerY - 1.0f, centerX + 1.0f, centerY + 1.0f);
            jp jpVar = this.timer;
            jpVar.C = (int) (this.alpha * e);
            jpVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * e));
            this.paint.setStrokeWidth(cn.M(2.0f));
            RectF rectF = cn.P;
            rectF.set(centerX - cn.M(9.0f), centerY - cn.M(9.0f), cn.M(9.0f) + centerX, cn.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, this.paint);
            io ioVar2 = this.showCrossAnimated;
            if ((1.0f - f2) * 360.0f > 75.0f) {
                z2 = true;
            }
            float e2 = ioVar2.e(z2);
            float V1 = cn.V1(centerX, cn.M(8.0f) + centerX, e);
            float V12 = cn.V1(centerY, centerY - cn.M(8.0f), e);
            float V13 = cn.V1(0.35f, 1.0f, e2) * cn.Y1(e, cn.M(5.0f), cn.M(3.0f));
            this.paint.setAlpha((int) (this.alpha * e2));
            float f4 = V1 - V13;
            float f5 = V12 - V13;
            float f6 = V1 + V13;
            float f7 = V13 + V12;
            canvas.drawLine(f4, f5, f6, f7, this.paint);
            canvas.drawLine(f4, f7, f6, f5, this.paint);
            if (e > 0.0f) {
                this.parentView.invalidate();
            }
        }

        @Override
        public int getIntrinsicHeight() {
            return cn.M(24.0f);
        }

        @Override
        public int getIntrinsicWidth() {
            return cn.M(24.0f);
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

    private VideoAds(int i, long j, int i2, d61 d61Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(d61Var);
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

    private void init(d61 d61Var) {
        this.bulletinFactory = d61Var;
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
            pq7.v1(this.currentAccount).o4(tL_messages_sponsoredMessages.users, false);
            pq7.v1(this.currentAccount).h4(tL_messages_sponsoredMessages.chats, false);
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
        cn.g3(new fxc(this, tLObject, (byte) 7));
    }

    public static void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        cn.g(tL_sponsoredMessage.additional_info);
    }

    public void lambda$show$12(g76 g76Var) {
        if (hwc.h(this.currentAccount).p()) {
            g76Var.v();
            w51 w51Var = this.bulletin;
            if (w51Var != null) {
                w51Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(xo6.M0(2131754481, null)).j();
            pq7.v1(this.currentAccount).n0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, g76 g76Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        d61 d61Var = this.bulletinFactory;
        bb3 bb3Var = new bb3();
        b0d b0dVar = new b0d(this, (byte) 0);
        Objects.requireNonNull(g76Var);
        yq1 yq1Var = new yq1(g76Var, (byte) 8);
        int i2 = gt9.u1;
        if (context == null) {
            return;
        }
        TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tLMethod_messages_reportSponsoredMessage.random_id = bArr;
        tLMethod_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_reportSponsoredMessage, new md5(context, bb3Var, j, bArr, yq1Var, d61Var, b0dVar, i));
    }

    public void lambda$show$15(g76 g76Var) {
        if (hwc.h(this.currentAccount).p()) {
            g76Var.v();
            w51 w51Var = this.bulletin;
            if (w51Var != null) {
                w51Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(xo6.M0(2131754481, null)).j();
            pq7.v1(this.currentAccount).n0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$16(kyc kycVar) {
        kycVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    public void lambda$show$17(defpackage.w51 r23, final org.telegram.tgnet.TLRPC.TL_sponsoredMessage r24, android.content.Context r25, defpackage.h8c r26, org.telegram.messenger.video.VideoAds.AdLayout r27, defpackage.kyc r28, android.view.View r29) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.VideoAds.lambda$show$17(w51, org.telegram.tgnet.TLRPC$TL_sponsoredMessage, android.content.Context, h8c, org.telegram.messenger.video.VideoAds$AdLayout, kyc, android.view.View):void");
    }

    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        m31.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, pq7.v1(hwc.w0).r4.P2.f, false, false);
    }

    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            w51 w51Var = this.bulletin;
            if (w51Var != null) {
                w51Var.b();
            }
        } else if (hwc.h(this.currentAccount).p()) {
            w51 w51Var2 = this.bulletin;
            if (w51Var2 != null) {
                w51Var2.b();
                this.bulletin = null;
            }
            pq7.v1(this.currentAccount).n0(true);
            this.bulletinFactory.c(xo6.M0(2131754481, null)).j();
        } else {
            showPremium();
        }
    }

    public void lambda$show$3(w51 w51Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        w51 w51Var2 = this.bulletin;
        if (w51Var2 != null && w51Var2 == w51Var) {
            w51Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
            w51Var2.i(true);
        }
    }

    public void lambda$show$4(w51 w51Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        w51 w51Var2 = this.bulletin;
        if (w51Var2 != null && w51Var2 == w51Var && bool.booleanValue() != zArr[0]) {
            boolean booleanValue = bool.booleanValue();
            zArr[0] = booleanValue;
            closeDrawable.setPaused(booleanValue);
            if (zArr[0]) {
                this.bulletin.i(false);
                jArr[0] = System.currentTimeMillis();
                cn.r(runnable);
                return;
            }
            cn.r(runnable);
            jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
            long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
            long j2 = (tL_sponsoredMessage.min_display_duration * 1000) - currentTimeMillis;
            long j3 = (tL_sponsoredMessage.max_display_duration * 1000) - currentTimeMillis;
            if (j3 <= 0) {
                w51 w51Var3 = this.bulletin;
                if (w51Var3 != null) {
                    w51Var3.b();
                    this.bulletin = null;
                }
            } else if (j2 <= 0) {
                w51 w51Var4 = this.bulletin;
                w51Var4.j = (int) j3;
                w51Var4.i(true);
            } else {
                cn.h3(runnable, j2);
            }
        }
    }

    public void lambda$show$5(w51 w51Var, boolean[] zArr) {
        w51 w51Var2 = this.bulletin;
        if (w51Var2 != null && w51Var2 == w51Var && !zArr[0]) {
            zArr[0] = true;
            g76 g76Var = this.currentMenu;
            if (g76Var != null) {
                g76Var.v();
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

    public void lambda$show$7(g76 g76Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        g76Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        m31.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, pq7.v1(this.currentAccount).r4.P2.f, false, false);
    }

    public static boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        cn.g(tL_sponsoredMessage.url);
        return true;
    }

    public static void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        cn.g(tL_sponsoredMessage.sponsor_info);
    }

    public void lambda$showPremium$19(z19 z19Var) {
        if (z19Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (!this.loading && !this.loaded) {
            if (!hwc.h(this.currentAccount).p() || !pq7.v1(this.currentAccount).M2()) {
                this.loading = true;
                TLMethod_messages_getSponsoredMessages tLMethod_messages_getSponsoredMessages = new TLMethod_messages_getSponsoredMessages();
                tLMethod_messages_getSponsoredMessages.peer = pq7.v1(this.currentAccount).m1(this.dialogId);
                tLMethod_messages_getSponsoredMessages.flags |= 1;
                tLMethod_messages_getSponsoredMessages.msg_id = this.msg_id;
                this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getSponsoredMessages, new aka(this, (byte) 24));
            }
        }
    }

    public static VideoAds make(int i, long j, int i2, d61 d61Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, d61Var, videoAdsCache);
    }

    private void schedule() {
        int i;
        cn.r(this.showRunnable);
        if (this.loaded && !this.ads.isEmpty()) {
            if (this.first) {
                i = this.start_delay;
            } else {
                i = this.between_delay;
            }
            cn.h3(this.showRunnable, Math.max(0L, (i * 1000) - (System.currentTimeMillis() - this.lastTime)));
        }
    }

    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final TLRPC.TL_sponsoredMessage tL_sponsoredMessage = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        w51 w51Var = this.bulletin;
        if (w51Var != null) {
            w51Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        h8c h8cVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, h8cVar) {
            {
                VideoAds.this = this;
            }

            @Override
            public void updatePosition() {
                super.updatePosition();
                if (VideoAds.this.currentMenu != null) {
                    VideoAds.this.currentMenu.a0(getTranslationY() - VideoAds.this.currentMenuTranslationY);
                }
            }

            @Override
            public void addColorKeys(HashSet hashSet) {
            }
        };
        adLayout.titleTextView.k(tL_sponsoredMessage.title);
        p5b p5bVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = l8c.xi;
        p5bVar.i(new AdOptionsDrawable(X2, l8c.u0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.h(0, 0L, xz5.b(tL_sponsoredMessage.media.document), xz5.c(ok4.y(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y = ok4.y(photo.sizes, 48, true, null, true);
                    adLayout.imageView.h(0, 0L, xz5.i(y, tL_sponsoredMessage.media.photo), xz5.i(ok4.y(tL_sponsoredMessage.media.photo.sizes, 48, true, y, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y2 = ok4.y(photo2.sizes, 48, true, null, true);
                adLayout.imageView.h(0, 0L, xz5.i(y2, tL_sponsoredMessage.photo), xz5.i(ok4.y(tL_sponsoredMessage.photo.sizes, 48, true, y2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(l8c.u0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new o2c(this, closeDrawable, (byte) 14));
        final w51 b = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final fpb fpbVar = new fpb(this, b, tL_sponsoredMessage, (byte) 29);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        kyc kycVar = new kyc() {
            @Override
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, fpbVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        cn.h3(fpbVar, tL_sponsoredMessage.min_display_duration * 1000);
        w51 w51Var2 = this.bulletin;
        w51Var2.s = false;
        w51Var2.w = new d0d(this, b, new boolean[1], (byte) 0);
        adLayout.titleTextView.setRightDrawableOnClick(new pi5(this, b, tL_sponsoredMessage, X, h8cVar, adLayout, kycVar, (byte) 1));
        w51 w51Var3 = this.bulletin;
        o2c o2cVar = new o2c(this, tL_sponsoredMessage, (byte) 15);
        a51 a51Var = w51Var3.e;
        if (a51Var != null) {
            a51Var.setOnClickListener(o2cVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    public void showPremium() {
        z19 z19Var = this.premiumSheet;
        if (z19Var != null) {
            z19Var.dismiss();
            this.premiumSheet = null;
        }
        z19 z19Var2 = new z19(new e() {
            {
                VideoAds.this = this;
            }

            @Override
            public Context getContext() {
                return cn.X(LaunchActivity.O1);
            }

            @Override
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override
            public Activity getParentActivity() {
                Activity X = cn.X(org.telegram.messenger.a.b);
                if (X == null) {
                    return LaunchActivity.O1;
                }
                return X;
            }
        }, 3, true);
        this.premiumSheet = z19Var2;
        z19Var2.m(new fxc(this, z19Var2, (byte) 6));
        z19Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        g76 g76Var = this.currentMenu;
        if (g76Var == null || !g76Var.G()) {
            z19 z19Var = this.premiumSheet;
            if (z19Var != null && !z19Var.L) {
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
        TLMethod_messages_clickSponsoredMessage tLMethod_messages_clickSponsoredMessage = new TLMethod_messages_clickSponsoredMessage();
        tLMethod_messages_clickSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        tLMethod_messages_clickSponsoredMessage.media = false;
        tLMethod_messages_clickSponsoredMessage.fullscreen = false;
        boolean z = g41.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_clickSponsoredMessage, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLMethod_messages_viewSponsoredMessage tLMethod_messages_viewSponsoredMessage = new TLMethod_messages_viewSponsoredMessage();
        tLMethod_messages_viewSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        boolean z = g41.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_viewSponsoredMessage, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            cn.r(this.showRunnable);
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
        g76 g76Var = this.currentMenu;
        if (g76Var != null) {
            g76Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        cn.r(this.showRunnable);
        setWaitingPaused(true);
    }

    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final z4c text = new z4c(xo6.M0(2131744708, null), 11.0f, cn.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = y50.e(context, 2131231253);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override
        public void draw(Canvas canvas) {
            RectF rectF = cn.P;
            rectF.set(getBounds());
            rectF.left += cn.M(4.0f);
            this.backgroundPaint.setColor(l8c.q1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + cn.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - cn.M(12.99f), getBounds().centerY() - cn.M(5.665f), getBounds().right - cn.M(1.66f), cn.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override
        public int getIntrinsicHeight() {
            return cn.M(16.0f);
        }

        @Override
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + cn.M(4.0f) + cn.M(18.0f));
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

    public static class AdLayout extends r41 {
        public final ImageView buttonView;
        public final yg0 imageView;
        private final LinearLayout linearLayout;
        public final vj6 subtitleTextView;
        public final p5b titleTextView;

        public AdLayout(Context context, h8c h8cVar) {
            super(context, h8cVar);
            setBackground(getThemedColor(l8c.oj));
            yg0 yg0Var = new yg0(context);
            this.imageView = yg0Var;
            yg0Var.setRoundRadius(cn.M(48.0f));
            addView(yg0Var, mgf.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = l8c.qj;
            getThemedColor(i);
            int i2 = l8c.pj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, mgf.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            p5b p5bVar = new p5b(context);
            this.titleTextView = p5bVar;
            p5bVar.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            n9c.W(p5bVar, i, h8cVar);
            p5bVar.setTextSize(14);
            p5bVar.setTypeface(cn.o());
            linearLayout.addView(p5bVar);
            vj6 vj6Var = new vj6(context, null);
            this.subtitleTextView = vj6Var;
            vj6Var.setPadding(cn.M(4.0f), 0, cn.M(4.0f), 0);
            n9c.X(vj6Var, i, h8cVar);
            n9c.G(vj6Var, i2, h8cVar);
            vj6Var.setTypeface(Typeface.SANS_SERIF);
            vj6Var.setTextSize(1, 13.0f);
            linearLayout.addView(vj6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = l8c.xi;
            l4a d0 = l8c.d0(l8c.q1(0.15f, getThemedColor(i3)), 7, -1);
            j9c K = n9c.K(0.15f, i3);
            imageView.setBackground(d0);
            n9c.j(imageView, d0, null, K, h8cVar);
            addView(imageView, mgf.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(mgf.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
        }

        @Override
        public void onShow() {
            super.onShow();
        }

        @Override
        public void addColorKeys(HashSet hashSet) {
        }
    }
}
