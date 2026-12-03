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
    private u31 bulletin;
    private c41 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private dy5 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private dq8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new ekc(this, (byte) 1);

    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final um showCrossAnimated;
        private final um showTimerAnimated;
        private final long startTime;
        private final un timer;
        private final um timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            un unVar = new un(false, true, true);
            this.timer = unVar;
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
            unVar.setCallback(view);
            unVar.b = 17;
            unVar.w(pl.M(12.0f));
            unVar.x(pl.p1("fonts/num.otf"));
            unVar.N = pl.q.x;
            unVar.u(-1);
            k63 k63Var = k63.h;
            this.showCrossAnimated = new um(view, 0L, 420L, k63Var);
            this.showTimerAnimated = new um(view, 0L, 420L, k63Var);
            this.timerScaleAnimated = new um(view, 0L, 420L, k63Var);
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
            um umVar = this.timerScaleAnimated;
            if (valueOf.length() >= 3) {
                f = 0.825f;
            } else if (valueOf.length() >= 2) {
                f = 0.875f;
            } else {
                f = 1.0f;
            }
            float e = umVar.e(false, f);
            canvas.save();
            canvas.scale(e, e, centerX, centerY);
            this.timer.t(valueOf, true, true);
            this.timer.o(centerX - 1.0f, centerY - 1.0f, centerX + 1.0f, centerY + 1.0f);
            un unVar = this.timer;
            unVar.C = (int) (this.alpha * d);
            unVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * d));
            this.paint.setStrokeWidth(pl.M(2.0f));
            RectF rectF = pl.P;
            rectF.set(centerX - pl.M(9.0f), centerY - pl.M(9.0f), pl.M(9.0f) + centerX, pl.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, this.paint);
            um umVar2 = this.showCrossAnimated;
            if ((1.0f - f2) * 360.0f > 75.0f) {
                z2 = true;
            }
            float d2 = umVar2.d(z2);
            float T1 = pl.T1(centerX, pl.M(8.0f) + centerX, d);
            float T12 = pl.T1(centerY, centerY - pl.M(8.0f), d);
            float T13 = pl.T1(0.35f, 1.0f, d2) * pl.W1(d, pl.M(5.0f), pl.M(3.0f));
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
            return pl.M(24.0f);
        }

        @Override
        public int getIntrinsicWidth() {
            return pl.M(24.0f);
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

    private VideoAds(int i, long j, int i2, c41 c41Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(c41Var);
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

    private void init(c41 c41Var) {
        this.bulletinFactory = c41Var;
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
            ah7.s1(this.currentAccount).k4(tL_messages_sponsoredMessages.users, false);
            ah7.s1(this.currentAccount).d4(tL_messages_sponsoredMessages.chats, false);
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
        pl.e3(new cac(this, tLObject, (byte) 13));
    }

    public static void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        pl.g(tL_sponsoredMessage.additional_info);
    }

    public void lambda$show$12(dy5 dy5Var) {
        if (ygc.h(this.currentAccount).p()) {
            dy5Var.v();
            u31 u31Var = this.bulletin;
            if (u31Var != null) {
                u31Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(qf6.M0(2131754481, null)).j();
            ah7.s1(this.currentAccount).n0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, dy5 dy5Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        c41 c41Var = this.bulletinFactory;
        w73 w73Var = new w73();
        ekc ekcVar = new ekc(this, (byte) 0);
        Objects.requireNonNull(dy5Var);
        jo1 jo1Var = new jo1(dy5Var, (byte) 12);
        int i2 = yg9.r1;
        if (context == null) {
            return;
        }
        TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tL_messages_reportSponsoredMessage.random_id = bArr;
        tL_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new b55(context, w73Var, j, bArr, jo1Var, c41Var, ekcVar, i));
    }

    public void lambda$show$15(dy5 dy5Var) {
        if (ygc.h(this.currentAccount).p()) {
            dy5Var.v();
            u31 u31Var = this.bulletin;
            if (u31Var != null) {
                u31Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(qf6.M0(2131754481, null)).j();
            ah7.s1(this.currentAccount).n0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$16(qic qicVar) {
        qicVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    public void lambda$show$17(defpackage.u31 r22, final org.telegram.tgnet.TLRPC.TL_sponsoredMessage r23, android.content.Context r24, defpackage.stb r25, org.telegram.messenger.video.VideoAds.AdLayout r26, defpackage.qic r27, android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.VideoAds.lambda$show$17(u31, org.telegram.tgnet.TLRPC$TL_sponsoredMessage, android.content.Context, stb, org.telegram.messenger.video.VideoAds$AdLayout, qic, android.view.View):void");
    }

    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        l11.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, ah7.s1(ygc.t0).n4.K2.f, false, false);
    }

    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            u31 u31Var = this.bulletin;
            if (u31Var != null) {
                u31Var.b();
            }
        } else if (ygc.h(this.currentAccount).p()) {
            u31 u31Var2 = this.bulletin;
            if (u31Var2 != null) {
                u31Var2.b();
                this.bulletin = null;
            }
            ah7.s1(this.currentAccount).n0(true);
            this.bulletinFactory.c(qf6.M0(2131754481, null)).j();
        } else {
            showPremium();
        }
    }

    public void lambda$show$3(u31 u31Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        u31 u31Var2 = this.bulletin;
        if (u31Var2 != null && u31Var2 == u31Var) {
            u31Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
            u31Var2.i(true);
        }
    }

    public void lambda$show$4(u31 u31Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        u31 u31Var2 = this.bulletin;
        if (u31Var2 != null && u31Var2 == u31Var && bool.booleanValue() != zArr[0]) {
            boolean booleanValue = bool.booleanValue();
            zArr[0] = booleanValue;
            closeDrawable.setPaused(booleanValue);
            if (zArr[0]) {
                this.bulletin.i(false);
                jArr[0] = System.currentTimeMillis();
                pl.r(runnable);
                return;
            }
            pl.r(runnable);
            jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
            long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
            long j2 = (tL_sponsoredMessage.min_display_duration * 1000) - currentTimeMillis;
            long j3 = (tL_sponsoredMessage.max_display_duration * 1000) - currentTimeMillis;
            if (j3 <= 0) {
                u31 u31Var3 = this.bulletin;
                if (u31Var3 != null) {
                    u31Var3.b();
                    this.bulletin = null;
                }
            } else if (j2 <= 0) {
                u31 u31Var4 = this.bulletin;
                u31Var4.j = (int) j3;
                u31Var4.i(true);
            } else {
                pl.f3(runnable, j2);
            }
        }
    }

    public void lambda$show$5(u31 u31Var, boolean[] zArr) {
        u31 u31Var2 = this.bulletin;
        if (u31Var2 != null && u31Var2 == u31Var && !zArr[0]) {
            zArr[0] = true;
            dy5 dy5Var = this.currentMenu;
            if (dy5Var != null) {
                dy5Var.v();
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

    public void lambda$show$7(dy5 dy5Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        dy5Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        l11.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, ah7.s1(this.currentAccount).n4.K2.f, false, false);
    }

    public static boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        pl.g(tL_sponsoredMessage.url);
        return true;
    }

    public static void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        pl.g(tL_sponsoredMessage.sponsor_info);
    }

    public void lambda$showPremium$19(dq8 dq8Var) {
        if (dq8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (!this.loading && !this.loaded) {
            if (!ygc.h(this.currentAccount).p() || !ah7.s1(this.currentAccount).J2()) {
                this.loading = true;
                TLRPC.TL_messages_getSponsoredMessages tL_messages_getSponsoredMessages = new TLRPC.TL_messages_getSponsoredMessages();
                tL_messages_getSponsoredMessages.peer = ah7.s1(this.currentAccount).j1(this.dialogId);
                tL_messages_getSponsoredMessages.flags |= 1;
                tL_messages_getSponsoredMessages.msg_id = this.msg_id;
                this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getSponsoredMessages, new iv9(this, (byte) 23));
            }
        }
    }

    public static VideoAds make(int i, long j, int i2, c41 c41Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, c41Var, videoAdsCache);
    }

    private void schedule() {
        int i;
        pl.r(this.showRunnable);
        if (this.loaded && !this.ads.isEmpty()) {
            if (this.first) {
                i = this.start_delay;
            } else {
                i = this.between_delay;
            }
            pl.f3(this.showRunnable, Math.max(0L, (i * 1000) - (System.currentTimeMillis() - this.lastTime)));
        }
    }

    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final TLRPC.TL_sponsoredMessage tL_sponsoredMessage = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        u31 u31Var = this.bulletin;
        if (u31Var != null) {
            u31Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        stb stbVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, stbVar) {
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
        ura uraVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = wtb.Fi;
        uraVar.i(new AdOptionsDrawable(X2, wtb.v0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.i(0, 0L, er5.b(tL_sponsoredMessage.media.document), er5.c(qe4.x(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x = qe4.x(photo.sizes, 48, true, null, true);
                    adLayout.imageView.i(0, 0L, er5.i(x, tL_sponsoredMessage.media.photo), er5.i(qe4.x(tL_sponsoredMessage.media.photo.sizes, 48, true, x, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x2 = qe4.x(photo2.sizes, 48, true, null, true);
                adLayout.imageView.i(0, 0L, er5.i(x2, tL_sponsoredMessage.photo), er5.i(qe4.x(tL_sponsoredMessage.photo.sizes, 48, true, x2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(wtb.v0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new aob(this, closeDrawable, (byte) 13));
        final u31 b = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final tyb tybVar = new tyb(this, b, tL_sponsoredMessage, (byte) 11);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        qic qicVar = new qic() {
            @Override
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, tybVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        pl.f3(tybVar, tL_sponsoredMessage.min_display_duration * 1000);
        u31 u31Var2 = this.bulletin;
        u31Var2.s = false;
        u31Var2.w = new tyb(this, b, new boolean[1], (byte) 12);
        adLayout.titleTextView.setRightDrawableOnClick(new u95(this, b, tL_sponsoredMessage, X, stbVar, adLayout, qicVar, (byte) 1));
        u31 u31Var3 = this.bulletin;
        aob aobVar = new aob(this, tL_sponsoredMessage, (byte) 14);
        y21 y21Var = u31Var3.e;
        if (y21Var != null) {
            y21Var.setOnClickListener(aobVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    public void showPremium() {
        dq8 dq8Var = this.premiumSheet;
        if (dq8Var != null) {
            dq8Var.dismiss();
            this.premiumSheet = null;
        }
        dq8 dq8Var2 = new dq8(new e() {
            {
                VideoAds.this = this;
            }

            @Override
            public Context getContext() {
                return pl.X(LaunchActivity.H1);
            }

            @Override
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override
            public Activity getParentActivity() {
                Activity X = pl.X(org.telegram.messenger.a.b);
                if (X == null) {
                    return LaunchActivity.H1;
                }
                return X;
            }
        }, 3, true);
        this.premiumSheet = dq8Var2;
        dq8Var2.n(new cac(this, dq8Var2, (byte) 12));
        dq8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        dy5 dy5Var = this.currentMenu;
        if (dy5Var == null || !dy5Var.G()) {
            dq8 dq8Var = this.premiumSheet;
            if (dq8Var != null && !dq8Var.I) {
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
        boolean z = e21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_clickSponsoredMessage, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
        tL_messages_viewSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        boolean z = e21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_viewSponsoredMessage, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            pl.r(this.showRunnable);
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
        dy5 dy5Var = this.currentMenu;
        if (dy5Var != null) {
            dy5Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        pl.r(this.showRunnable);
        setWaitingPaused(true);
    }

    public static class AdLayout extends p21 {
        public final ImageView buttonView;
        public final bf0 imageView;
        private final LinearLayout linearLayout;
        public final oa6 subtitleTextView;
        public final ura titleTextView;

        public AdLayout(Context context, stb stbVar) {
            super(context, stbVar);
            setBackground(getThemedColor(wtb.wj));
            bf0 bf0Var = new bf0(context);
            this.imageView = bf0Var;
            bf0Var.setRoundRadius(pl.M(48.0f));
            addView(bf0Var, sye.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = wtb.yj;
            getThemedColor(i);
            int i2 = wtb.xj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, sye.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            ura uraVar = new ura(context);
            this.titleTextView = uraVar;
            uraVar.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
            uub.W(uraVar, i, stbVar);
            uraVar.setTextSize(14);
            uraVar.setTypeface(pl.o());
            linearLayout.addView(uraVar);
            oa6 oa6Var = new oa6(context, null);
            this.subtitleTextView = oa6Var;
            oa6Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
            uub.X(oa6Var, i, stbVar);
            uub.G(oa6Var, i2, stbVar);
            oa6Var.setTypeface(Typeface.SANS_SERIF);
            oa6Var.setTextSize(1, 13.0f);
            linearLayout.addView(oa6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = wtb.Fi;
            fg0 f0 = wtb.f0(wtb.p1(0.15f, getThemedColor(i3)), 7, -1);
            qub K = uub.K(0.15f, i3);
            imageView.setBackground(f0);
            uub.j(imageView, f0, null, K, stbVar);
            addView(imageView, sye.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(sye.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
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
        public final nqb text = new nqb(qf6.M0(2131744898, null), 11.0f, pl.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = a10.e(context, 2131231250);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override
        public void draw(Canvas canvas) {
            RectF rectF = pl.P;
            rectF.set(getBounds());
            rectF.left += pl.M(4.0f);
            this.backgroundPaint.setColor(wtb.p1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + pl.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - pl.M(12.99f), getBounds().centerY() - pl.M(5.665f), getBounds().right - pl.M(1.66f), pl.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override
        public int getIntrinsicHeight() {
            return pl.M(16.0f);
        }

        @Override
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + pl.M(4.0f) + pl.M(18.0f));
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
