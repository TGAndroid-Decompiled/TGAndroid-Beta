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
    private z31 bulletin;
    private h41 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private sy5 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private tr8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new amc(this, (byte) 1);

    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final zm showCrossAnimated;
        private final zm showTimerAnimated;
        private final long startTime;
        private final zn timer;
        private final zm timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            zn znVar = new zn(false, true, true);
            this.timer = znVar;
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
            znVar.setCallback(view);
            znVar.b = 17;
            znVar.w(ul.M(12.0f));
            znVar.x(ul.p1("fonts/num.otf"));
            znVar.N = ul.q.x;
            znVar.u(-1);
            n63 n63Var = n63.h;
            this.showCrossAnimated = new zm(view, 0L, 420L, n63Var);
            this.showTimerAnimated = new zm(view, 0L, 420L, n63Var);
            this.timerScaleAnimated = new zm(view, 0L, 420L, n63Var);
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
            zm zmVar = this.timerScaleAnimated;
            if (valueOf.length() >= 3) {
                f = 0.825f;
            } else if (valueOf.length() >= 2) {
                f = 0.875f;
            } else {
                f = 1.0f;
            }
            float e = zmVar.e(false, f);
            canvas.save();
            canvas.scale(e, e, centerX, centerY);
            this.timer.t(valueOf, true, true);
            this.timer.o(centerX - 1.0f, centerY - 1.0f, centerX + 1.0f, centerY + 1.0f);
            zn znVar = this.timer;
            znVar.C = (int) (this.alpha * d);
            znVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * d));
            this.paint.setStrokeWidth(ul.M(2.0f));
            RectF rectF = ul.P;
            rectF.set(centerX - ul.M(9.0f), centerY - ul.M(9.0f), ul.M(9.0f) + centerX, ul.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, this.paint);
            zm zmVar2 = this.showCrossAnimated;
            if ((1.0f - f2) * 360.0f > 75.0f) {
                z2 = true;
            }
            float d2 = zmVar2.d(z2);
            float T1 = ul.T1(centerX, ul.M(8.0f) + centerX, d);
            float T12 = ul.T1(centerY, centerY - ul.M(8.0f), d);
            float T13 = ul.T1(0.35f, 1.0f, d2) * ul.W1(d, ul.M(5.0f), ul.M(3.0f));
            this.paint.setAlpha((int) (this.alpha * d2));
            float f3 = T1 - T13;
            float f4 = T12 - T13;
            float f5 = T1 + T13;
            float f6 = T13 + T12;
            canvas.drawLine(f3, f4, f5, f6, this.paint);
            canvas.drawLine(f3, f6, f5, f4, this.paint);
            if (d > 0.0f) {
                this.parentView.invalidate();
            }
        }

        @Override
        public int getIntrinsicHeight() {
            return ul.M(24.0f);
        }

        @Override
        public int getIntrinsicWidth() {
            return ul.M(24.0f);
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

    private VideoAds(int i, long j, int i2, h41 h41Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(h41Var);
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

    private void init(h41 h41Var) {
        this.bulletinFactory = h41Var;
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
            qh7.s1(this.currentAccount).k4(tL_messages_sponsoredMessages.users, false);
            qh7.s1(this.currentAccount).d4(tL_messages_sponsoredMessages.chats, false);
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
        ul.e3(new x0c(this, tLObject, (byte) 24));
    }

    public static void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        ul.g(tL_sponsoredMessage.additional_info);
    }

    public void lambda$show$12(sy5 sy5Var) {
        if (uic.h(this.currentAccount).p()) {
            sy5Var.v();
            z31 z31Var = this.bulletin;
            if (z31Var != null) {
                z31Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(fg6.M0(2131754481, null)).j();
            qh7.s1(this.currentAccount).n0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, sy5 sy5Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        h41 h41Var = this.bulletinFactory;
        a83 a83Var = new a83();
        amc amcVar = new amc(this, (byte) 0);
        Objects.requireNonNull(sy5Var);
        uo1 uo1Var = new uo1(sy5Var, (byte) 12);
        int i2 = oi9.r1;
        if (context == null) {
            return;
        }
        TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tL_messages_reportSponsoredMessage.random_id = bArr;
        tL_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new p55(context, a83Var, j, bArr, uo1Var, h41Var, amcVar, i));
    }

    public void lambda$show$15(sy5 sy5Var) {
        if (uic.h(this.currentAccount).p()) {
            sy5Var.v();
            z31 z31Var = this.bulletin;
            if (z31Var != null) {
                z31Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(fg6.M0(2131754481, null)).j();
            qh7.s1(this.currentAccount).n0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$16(mkc mkcVar) {
        mkcVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    public void lambda$show$17(defpackage.z31 r22, final org.telegram.tgnet.TLRPC.TL_sponsoredMessage r23, android.content.Context r24, defpackage.nvb r25, org.telegram.messenger.video.VideoAds.AdLayout r26, defpackage.mkc r27, android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.VideoAds.lambda$show$17(z31, org.telegram.tgnet.TLRPC$TL_sponsoredMessage, android.content.Context, nvb, org.telegram.messenger.video.VideoAds$AdLayout, mkc, android.view.View):void");
    }

    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        q11.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, qh7.s1(uic.t0).n4.L2.f, false, false);
    }

    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            z31 z31Var = this.bulletin;
            if (z31Var != null) {
                z31Var.b();
            }
        } else if (uic.h(this.currentAccount).p()) {
            z31 z31Var2 = this.bulletin;
            if (z31Var2 != null) {
                z31Var2.b();
                this.bulletin = null;
            }
            qh7.s1(this.currentAccount).n0(true);
            this.bulletinFactory.c(fg6.M0(2131754481, null)).j();
        } else {
            showPremium();
        }
    }

    public void lambda$show$3(z31 z31Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        z31 z31Var2 = this.bulletin;
        if (z31Var2 != null && z31Var2 == z31Var) {
            z31Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
            z31Var2.i(true);
        }
    }

    public void lambda$show$4(z31 z31Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        z31 z31Var2 = this.bulletin;
        if (z31Var2 != null && z31Var2 == z31Var && bool.booleanValue() != zArr[0]) {
            boolean booleanValue = bool.booleanValue();
            zArr[0] = booleanValue;
            closeDrawable.setPaused(booleanValue);
            if (zArr[0]) {
                this.bulletin.i(false);
                jArr[0] = System.currentTimeMillis();
                ul.r(runnable);
                return;
            }
            ul.r(runnable);
            jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
            long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
            long j2 = (tL_sponsoredMessage.min_display_duration * 1000) - currentTimeMillis;
            long j3 = (tL_sponsoredMessage.max_display_duration * 1000) - currentTimeMillis;
            if (j3 <= 0) {
                z31 z31Var3 = this.bulletin;
                if (z31Var3 != null) {
                    z31Var3.b();
                    this.bulletin = null;
                }
            } else if (j2 <= 0) {
                z31 z31Var4 = this.bulletin;
                z31Var4.j = (int) j3;
                z31Var4.i(true);
            } else {
                ul.f3(runnable, j2);
            }
        }
    }

    public void lambda$show$5(z31 z31Var, boolean[] zArr) {
        z31 z31Var2 = this.bulletin;
        if (z31Var2 != null && z31Var2 == z31Var && !zArr[0]) {
            zArr[0] = true;
            sy5 sy5Var = this.currentMenu;
            if (sy5Var != null) {
                sy5Var.v();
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

    public void lambda$show$7(sy5 sy5Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        sy5Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        q11.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, qh7.s1(this.currentAccount).n4.L2.f, false, false);
    }

    public static boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        ul.g(tL_sponsoredMessage.url);
        return true;
    }

    public static void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        ul.g(tL_sponsoredMessage.sponsor_info);
    }

    public void lambda$showPremium$19(tr8 tr8Var) {
        if (tr8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (!this.loading && !this.loaded) {
            if (!uic.h(this.currentAccount).p() || !qh7.s1(this.currentAccount).J2()) {
                this.loading = true;
                TLRPC.TL_messages_getSponsoredMessages tL_messages_getSponsoredMessages = new TLRPC.TL_messages_getSponsoredMessages();
                tL_messages_getSponsoredMessages.peer = qh7.s1(this.currentAccount).j1(this.dialogId);
                tL_messages_getSponsoredMessages.flags |= 1;
                tL_messages_getSponsoredMessages.msg_id = this.msg_id;
                this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getSponsoredMessages, new yt9(this, (byte) 24));
            }
        }
    }

    public static VideoAds make(int i, long j, int i2, h41 h41Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, h41Var, videoAdsCache);
    }

    private void schedule() {
        int i;
        ul.r(this.showRunnable);
        if (this.loaded && !this.ads.isEmpty()) {
            if (this.first) {
                i = this.start_delay;
            } else {
                i = this.between_delay;
            }
            ul.f3(this.showRunnable, Math.max(0L, (i * 1000) - (System.currentTimeMillis() - this.lastTime)));
        }
    }

    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final TLRPC.TL_sponsoredMessage tL_sponsoredMessage = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        z31 z31Var = this.bulletin;
        if (z31Var != null) {
            z31Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        nvb nvbVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, nvbVar) {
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
        tta ttaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = svb.Di;
        ttaVar.i(new AdOptionsDrawable(X2, svb.w0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.i(0, 0L, sr5.b(tL_sponsoredMessage.media.document), sr5.c(df4.x(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x = df4.x(photo.sizes, 48, true, null, true);
                    adLayout.imageView.i(0, 0L, sr5.i(x, tL_sponsoredMessage.media.photo), sr5.i(df4.x(tL_sponsoredMessage.media.photo.sizes, 48, true, x, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x2 = df4.x(photo2.sizes, 48, true, null, true);
                adLayout.imageView.i(0, 0L, sr5.i(x2, tL_sponsoredMessage.photo), sr5.i(df4.x(tL_sponsoredMessage.photo.sizes, 48, true, x2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(svb.w0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new vpb(this, closeDrawable, (byte) 14));
        final z31 b = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final oyb oybVar = new oyb(this, b, tL_sponsoredMessage, (byte) 13);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        mkc mkcVar = new mkc() {
            @Override
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, oybVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        ul.f3(oybVar, tL_sponsoredMessage.min_display_duration * 1000);
        z31 z31Var2 = this.bulletin;
        z31Var2.s = false;
        z31Var2.w = new oyb(this, b, new boolean[1], (byte) 14);
        adLayout.titleTextView.setRightDrawableOnClick(new ia5(this, b, tL_sponsoredMessage, X, nvbVar, adLayout, mkcVar, (byte) 1));
        z31 z31Var3 = this.bulletin;
        vpb vpbVar = new vpb(this, tL_sponsoredMessage, (byte) 15);
        d31 d31Var = z31Var3.e;
        if (d31Var != null) {
            d31Var.setOnClickListener(vpbVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    public void showPremium() {
        tr8 tr8Var = this.premiumSheet;
        if (tr8Var != null) {
            tr8Var.dismiss();
            this.premiumSheet = null;
        }
        tr8 tr8Var2 = new tr8(new e() {
            {
                VideoAds.this = this;
            }

            @Override
            public Context getContext() {
                return ul.X(LaunchActivity.H1);
            }

            @Override
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override
            public Activity getParentActivity() {
                Activity X = ul.X(org.telegram.messenger.a.b);
                if (X == null) {
                    return LaunchActivity.H1;
                }
                return X;
            }
        }, 3, true);
        this.premiumSheet = tr8Var2;
        tr8Var2.n(new x0c(this, tr8Var2, (byte) 23));
        tr8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        sy5 sy5Var = this.currentMenu;
        if (sy5Var == null || !sy5Var.G()) {
            tr8 tr8Var = this.premiumSheet;
            if (tr8Var != null && !tr8Var.I) {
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
        boolean z = j21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_clickSponsoredMessage, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
        tL_messages_viewSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        boolean z = j21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_viewSponsoredMessage, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            ul.r(this.showRunnable);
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
        sy5 sy5Var = this.currentMenu;
        if (sy5Var != null) {
            sy5Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        ul.r(this.showRunnable);
        setWaitingPaused(true);
    }

    public static class AdOptionsDrawable extends Drawable {
        public final int color;
        public final Drawable icon;
        public final Paint backgroundPaint = new Paint(1);
        public final hsb text = new hsb(fg6.M0(2131744857, null), 11.0f, ul.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = f10.e(context, 2131231250);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override
        public void draw(Canvas canvas) {
            RectF rectF = ul.P;
            rectF.set(getBounds());
            rectF.left += ul.M(4.0f);
            this.backgroundPaint.setColor(svb.r1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + ul.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - ul.M(12.99f), getBounds().centerY() - ul.M(5.665f), getBounds().right - ul.M(1.66f), ul.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override
        public int getIntrinsicHeight() {
            return ul.M(16.0f);
        }

        @Override
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + ul.M(4.0f) + ul.M(18.0f));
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

    public static class AdLayout extends u21 {
        public final ImageView buttonView;
        public final gf0 imageView;
        private final LinearLayout linearLayout;
        public final db6 subtitleTextView;
        public final tta titleTextView;

        public AdLayout(Context context, nvb nvbVar) {
            super(context, nvbVar);
            setBackground(getThemedColor(svb.uj));
            gf0 gf0Var = new gf0(context);
            this.imageView = gf0Var;
            gf0Var.setRoundRadius(ul.M(48.0f));
            addView(gf0Var, n0f.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = svb.wj;
            getThemedColor(i);
            int i2 = svb.vj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, n0f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            tta ttaVar = new tta(context);
            this.titleTextView = ttaVar;
            ttaVar.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
            qwb.W(ttaVar, i, nvbVar);
            ttaVar.setTextSize(14);
            ttaVar.setTypeface(ul.o());
            linearLayout.addView(ttaVar);
            db6 db6Var = new db6(context, null);
            this.subtitleTextView = db6Var;
            db6Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
            qwb.X(db6Var, i, nvbVar);
            qwb.G(db6Var, i2, nvbVar);
            db6Var.setTypeface(Typeface.SANS_SERIF);
            db6Var.setTextSize(1, 13.0f);
            linearLayout.addView(db6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = svb.Di;
            kg0 f0 = svb.f0(svb.r1(0.15f, getThemedColor(i3)), 7, -1);
            mwb K = qwb.K(0.15f, i3);
            imageView.setBackground(f0);
            qwb.j(imageView, f0, null, K, nvbVar);
            addView(imageView, n0f.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(n0f.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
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
