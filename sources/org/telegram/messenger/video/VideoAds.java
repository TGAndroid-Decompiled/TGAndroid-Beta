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
    private e41 bulletin;
    private m41 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private wz5 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private ys8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new umc(this, (byte) 1);

    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final gn showCrossAnimated;
        private final gn showTimerAnimated;
        private final long startTime;
        private final ho timer;
        private final gn timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            ho hoVar = new ho(false, true, true);
            this.timer = hoVar;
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
            hoVar.setCallback(view);
            hoVar.b = 17;
            hoVar.w(bm.M(12.0f));
            hoVar.x(bm.q1("fonts/num.otf"));
            hoVar.N = bm.q.x;
            hoVar.u(-1);
            t63 t63Var = t63.h;
            this.showCrossAnimated = new gn(view, 0L, 420L, t63Var);
            this.showTimerAnimated = new gn(view, 0L, 420L, t63Var);
            this.timerScaleAnimated = new gn(view, 0L, 420L, t63Var);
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
            gn gnVar = this.timerScaleAnimated;
            if (valueOf.length() >= 3) {
                f = 0.825f;
            } else if (valueOf.length() >= 2) {
                f = 0.875f;
            } else {
                f = 1.0f;
            }
            float e = gnVar.e(false, f);
            canvas.save();
            canvas.scale(e, e, centerX, centerY);
            this.timer.t(valueOf, true, true);
            this.timer.o(centerX - 1.0f, centerY - 1.0f, centerX + 1.0f, centerY + 1.0f);
            ho hoVar = this.timer;
            hoVar.C = (int) (this.alpha * d);
            hoVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * d));
            this.paint.setStrokeWidth(bm.M(2.0f));
            RectF rectF = bm.P;
            rectF.set(centerX - bm.M(9.0f), centerY - bm.M(9.0f), bm.M(9.0f) + centerX, bm.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, this.paint);
            gn gnVar2 = this.showCrossAnimated;
            if ((1.0f - f2) * 360.0f > 75.0f) {
                z2 = true;
            }
            float d2 = gnVar2.d(z2);
            float U1 = bm.U1(centerX, bm.M(8.0f) + centerX, d);
            float U12 = bm.U1(centerY, centerY - bm.M(8.0f), d);
            float U13 = bm.U1(0.35f, 1.0f, d2) * bm.X1(d, bm.M(5.0f), bm.M(3.0f));
            this.paint.setAlpha((int) (this.alpha * d2));
            float f3 = U1 - U13;
            float f4 = U12 - U13;
            float f5 = U1 + U13;
            float f6 = U13 + U12;
            canvas.drawLine(f3, f4, f5, f6, this.paint);
            canvas.drawLine(f3, f6, f5, f4, this.paint);
            if (d > 0.0f) {
                this.parentView.invalidate();
            }
        }

        @Override
        public int getIntrinsicHeight() {
            return bm.M(24.0f);
        }

        @Override
        public int getIntrinsicWidth() {
            return bm.M(24.0f);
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

    private VideoAds(int i, long j, int i2, m41 m41Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(m41Var);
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

    private void init(m41 m41Var) {
        this.bulletinFactory = m41Var;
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
            xi7.s1(this.currentAccount).k4(tL_messages_sponsoredMessages.users, false);
            xi7.s1(this.currentAccount).d4(tL_messages_sponsoredMessages.chats, false);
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
        bm.f3(new rjc(this, tLObject, (byte) 4));
    }

    public static void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        bm.g(tL_sponsoredMessage.additional_info);
    }

    public void lambda$show$12(wz5 wz5Var) {
        if (njc.h(this.currentAccount).p()) {
            wz5Var.v();
            e41 e41Var = this.bulletin;
            if (e41Var != null) {
                e41Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(kh6.M0(2131754481, null)).j();
            xi7.s1(this.currentAccount).n0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, wz5 wz5Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        m41 m41Var = this.bulletinFactory;
        f83 f83Var = new f83();
        umc umcVar = new umc(this, (byte) 0);
        Objects.requireNonNull(wz5Var);
        zo1 zo1Var = new zo1(wz5Var, (byte) 8);
        int i2 = tj9.r1;
        if (context == null) {
            return;
        }
        TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tL_messages_reportSponsoredMessage.random_id = bArr;
        tL_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_reportSponsoredMessage, new t65(context, f83Var, j, bArr, zo1Var, m41Var, umcVar, i));
    }

    public void lambda$show$15(wz5 wz5Var) {
        if (njc.h(this.currentAccount).p()) {
            wz5Var.v();
            e41 e41Var = this.bulletin;
            if (e41Var != null) {
                e41Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(kh6.M0(2131754481, null)).j();
            xi7.s1(this.currentAccount).n0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$16(glc glcVar) {
        glcVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    public void lambda$show$17(defpackage.e41 r22, final org.telegram.tgnet.TLRPC.TL_sponsoredMessage r23, android.content.Context r24, defpackage.iwb r25, org.telegram.messenger.video.VideoAds.AdLayout r26, defpackage.glc r27, android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.VideoAds.lambda$show$17(e41, org.telegram.tgnet.TLRPC$TL_sponsoredMessage, android.content.Context, iwb, org.telegram.messenger.video.VideoAds$AdLayout, glc, android.view.View):void");
    }

    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        v11.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, xi7.s1(njc.t0).n4.L2.f, false, false);
    }

    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            e41 e41Var = this.bulletin;
            if (e41Var != null) {
                e41Var.b();
            }
        } else if (njc.h(this.currentAccount).p()) {
            e41 e41Var2 = this.bulletin;
            if (e41Var2 != null) {
                e41Var2.b();
                this.bulletin = null;
            }
            xi7.s1(this.currentAccount).n0(true);
            this.bulletinFactory.c(kh6.M0(2131754481, null)).j();
        } else {
            showPremium();
        }
    }

    public void lambda$show$3(e41 e41Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        e41 e41Var2 = this.bulletin;
        if (e41Var2 != null && e41Var2 == e41Var) {
            e41Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
            e41Var2.i(true);
        }
    }

    public void lambda$show$4(e41 e41Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        e41 e41Var2 = this.bulletin;
        if (e41Var2 != null && e41Var2 == e41Var && bool.booleanValue() != zArr[0]) {
            boolean booleanValue = bool.booleanValue();
            zArr[0] = booleanValue;
            closeDrawable.setPaused(booleanValue);
            if (zArr[0]) {
                this.bulletin.i(false);
                jArr[0] = System.currentTimeMillis();
                bm.r(runnable);
                return;
            }
            bm.r(runnable);
            jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
            long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
            long j2 = (tL_sponsoredMessage.min_display_duration * 1000) - currentTimeMillis;
            long j3 = (tL_sponsoredMessage.max_display_duration * 1000) - currentTimeMillis;
            if (j3 <= 0) {
                e41 e41Var3 = this.bulletin;
                if (e41Var3 != null) {
                    e41Var3.b();
                    this.bulletin = null;
                }
            } else if (j2 <= 0) {
                e41 e41Var4 = this.bulletin;
                e41Var4.j = (int) j3;
                e41Var4.i(true);
            } else {
                bm.g3(runnable, j2);
            }
        }
    }

    public void lambda$show$5(e41 e41Var, boolean[] zArr) {
        e41 e41Var2 = this.bulletin;
        if (e41Var2 != null && e41Var2 == e41Var && !zArr[0]) {
            zArr[0] = true;
            wz5 wz5Var = this.currentMenu;
            if (wz5Var != null) {
                wz5Var.v();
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

    public void lambda$show$7(wz5 wz5Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        wz5Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        v11.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, xi7.s1(this.currentAccount).n4.L2.f, false, false);
    }

    public static boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        bm.g(tL_sponsoredMessage.url);
        return true;
    }

    public static void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        bm.g(tL_sponsoredMessage.sponsor_info);
    }

    public void lambda$showPremium$19(ys8 ys8Var) {
        if (ys8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (!this.loading && !this.loaded) {
            if (!njc.h(this.currentAccount).p() || !xi7.s1(this.currentAccount).J2()) {
                this.loading = true;
                TLRPC.TL_messages_getSponsoredMessages tL_messages_getSponsoredMessages = new TLRPC.TL_messages_getSponsoredMessages();
                tL_messages_getSponsoredMessages.peer = xi7.s1(this.currentAccount).j1(this.dialogId);
                tL_messages_getSponsoredMessages.flags |= 1;
                tL_messages_getSponsoredMessages.msg_id = this.msg_id;
                this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getSponsoredMessages, new uu9(this, (byte) 24));
            }
        }
    }

    public static VideoAds make(int i, long j, int i2, m41 m41Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, m41Var, videoAdsCache);
    }

    private void schedule() {
        int i;
        bm.r(this.showRunnable);
        if (this.loaded && !this.ads.isEmpty()) {
            if (this.first) {
                i = this.start_delay;
            } else {
                i = this.between_delay;
            }
            bm.g3(this.showRunnable, Math.max(0L, (i * 1000) - (System.currentTimeMillis() - this.lastTime)));
        }
    }

    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final TLRPC.TL_sponsoredMessage tL_sponsoredMessage = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        e41 e41Var = this.bulletin;
        if (e41Var != null) {
            e41Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        iwb iwbVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, iwbVar) {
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
        qua quaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = nwb.Di;
        quaVar.i(new AdOptionsDrawable(X2, nwb.w0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.i(0, 0L, ws5.b(tL_sponsoredMessage.media.document), ws5.c(hf4.x(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize x = hf4.x(photo.sizes, 48, true, null, true);
                    adLayout.imageView.i(0, 0L, ws5.i(x, tL_sponsoredMessage.media.photo), ws5.i(hf4.x(tL_sponsoredMessage.media.photo.sizes, 48, true, x, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize x2 = hf4.x(photo2.sizes, 48, true, null, true);
                adLayout.imageView.i(0, 0L, ws5.i(x2, tL_sponsoredMessage.photo), ws5.i(hf4.x(tL_sponsoredMessage.photo.sizes, 48, true, x2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(nwb.w0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new ahb(this, closeDrawable, (byte) 16));
        final e41 b = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final izb izbVar = new izb(this, b, tL_sponsoredMessage, (byte) 13);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        glc glcVar = new glc() {
            @Override
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, izbVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        bm.g3(izbVar, tL_sponsoredMessage.min_display_duration * 1000);
        e41 e41Var2 = this.bulletin;
        e41Var2.s = false;
        e41Var2.w = new izb(this, b, new boolean[1], (byte) 14);
        adLayout.titleTextView.setRightDrawableOnClick(new nb5(this, b, tL_sponsoredMessage, X, iwbVar, adLayout, glcVar, (byte) 1));
        e41 e41Var3 = this.bulletin;
        ahb ahbVar = new ahb(this, tL_sponsoredMessage, (byte) 17);
        i31 i31Var = e41Var3.e;
        if (i31Var != null) {
            i31Var.setOnClickListener(ahbVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    public void showPremium() {
        ys8 ys8Var = this.premiumSheet;
        if (ys8Var != null) {
            ys8Var.dismiss();
            this.premiumSheet = null;
        }
        ys8 ys8Var2 = new ys8(new e() {
            {
                VideoAds.this = this;
            }

            @Override
            public Context getContext() {
                return bm.X(LaunchActivity.H1);
            }

            @Override
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override
            public Activity getParentActivity() {
                Activity X = bm.X(org.telegram.messenger.a.b);
                if (X == null) {
                    return LaunchActivity.H1;
                }
                return X;
            }
        }, 3, true);
        this.premiumSheet = ys8Var2;
        ys8Var2.n(new rjc(this, ys8Var2, (byte) 3));
        ys8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        wz5 wz5Var = this.currentMenu;
        if (wz5Var == null || !wz5Var.G()) {
            ys8 ys8Var = this.premiumSheet;
            if (ys8Var != null && !ys8Var.I) {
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
        boolean z = o21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_clickSponsoredMessage, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLRPC.TL_messages_viewSponsoredMessage tL_messages_viewSponsoredMessage = new TLRPC.TL_messages_viewSponsoredMessage();
        tL_messages_viewSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        boolean z = o21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_viewSponsoredMessage, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            bm.r(this.showRunnable);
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
        wz5 wz5Var = this.currentMenu;
        if (wz5Var != null) {
            wz5Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        bm.r(this.showRunnable);
        setWaitingPaused(true);
    }

    public static class AdLayout extends z21 {
        public final ImageView buttonView;
        public final lf0 imageView;
        private final LinearLayout linearLayout;
        public final ic6 subtitleTextView;
        public final qua titleTextView;

        public AdLayout(Context context, iwb iwbVar) {
            super(context, iwbVar);
            setBackground(getThemedColor(nwb.uj));
            lf0 lf0Var = new lf0(context);
            this.imageView = lf0Var;
            lf0Var.setRoundRadius(bm.M(48.0f));
            addView(lf0Var, k1f.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = nwb.wj;
            getThemedColor(i);
            int i2 = nwb.vj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, k1f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            qua quaVar = new qua(context);
            this.titleTextView = quaVar;
            quaVar.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            lxb.W(quaVar, i, iwbVar);
            quaVar.setTextSize(14);
            quaVar.setTypeface(bm.o());
            linearLayout.addView(quaVar);
            ic6 ic6Var = new ic6(context, null);
            this.subtitleTextView = ic6Var;
            ic6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            lxb.X(ic6Var, i, iwbVar);
            lxb.G(ic6Var, i2, iwbVar);
            ic6Var.setTypeface(Typeface.SANS_SERIF);
            ic6Var.setTextSize(1, 13.0f);
            linearLayout.addView(ic6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = nwb.Di;
            pg0 f0 = nwb.f0(nwb.r1(0.15f, getThemedColor(i3)), 7, -1);
            hxb K = lxb.K(0.15f, i3);
            imageView.setBackground(f0);
            lxb.j(imageView, f0, null, K, iwbVar);
            addView(imageView, k1f.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(k1f.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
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
        public final dtb text = new dtb(kh6.M0(2131744848, null), 11.0f, bm.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = k10.e(context, 2131231250);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override
        public void draw(Canvas canvas) {
            RectF rectF = bm.P;
            rectF.set(getBounds());
            rectF.left += bm.M(4.0f);
            this.backgroundPaint.setColor(nwb.r1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + bm.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - bm.M(12.99f), getBounds().centerY() - bm.M(5.665f), getBounds().right - bm.M(1.66f), bm.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override
        public int getIntrinsicHeight() {
            return bm.M(16.0f);
        }

        @Override
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + bm.M(4.0f) + bm.M(18.0f));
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
