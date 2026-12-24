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
    private b41 bulletin;
    private j41 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private g16 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private lv8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<TLRPC.TL_sponsoredMessage> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new trc(this, (byte) 1);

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
        private final io timer;
        private final gn timerScaleAnimated;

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
            ioVar.w(bm.M(12.0f));
            ioVar.x(bm.r1("fonts/num.otf"));
            ioVar.N = bm.q.x;
            ioVar.u(-1);
            a73 a73Var = a73.h;
            this.showCrossAnimated = new gn(view, 0L, 420L, a73Var);
            this.showTimerAnimated = new gn(view, 0L, 420L, a73Var);
            this.timerScaleAnimated = new gn(view, 0L, 420L, a73Var);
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
            gn gnVar = this.timerScaleAnimated;
            if (valueOf.length() >= 3) {
                f = 0.825f;
            } else if (valueOf.length() >= 2) {
                f = 0.875f;
            } else {
                f = 1.0f;
            }
            float f3 = gnVar.f(false, f);
            canvas.save();
            canvas.scale(f3, f3, centerX, centerY);
            this.timer.t(valueOf, true, true);
            this.timer.o(centerX - 1.0f, centerY - 1.0f, centerX + 1.0f, centerY + 1.0f);
            io ioVar = this.timer;
            ioVar.C = (int) (this.alpha * e);
            ioVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * e));
            this.paint.setStrokeWidth(bm.M(2.0f));
            RectF rectF = bm.P;
            rectF.set(centerX - bm.M(9.0f), centerY - bm.M(9.0f), bm.M(9.0f) + centerX, bm.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, this.paint);
            gn gnVar2 = this.showCrossAnimated;
            if ((1.0f - f2) * 360.0f > 75.0f) {
                z2 = true;
            }
            float e2 = gnVar2.e(z2);
            float V1 = bm.V1(centerX, bm.M(8.0f) + centerX, e);
            float V12 = bm.V1(centerY, centerY - bm.M(8.0f), e);
            float V13 = bm.V1(0.35f, 1.0f, e2) * bm.Y1(e, bm.M(5.0f), bm.M(3.0f));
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

    private VideoAds(int i, long j, int i2, j41 j41Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(j41Var);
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

    private void init(j41 j41Var) {
        this.bulletinFactory = j41Var;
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
            pk7.u1(this.currentAccount).m4(tL_messages_sponsoredMessages.users, false);
            pk7.u1(this.currentAccount).f4(tL_messages_sponsoredMessages.chats, false);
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
        bm.g3(new pfc(this, tLObject, (byte) 22));
    }

    public static void lambda$show$10(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        bm.g(tL_sponsoredMessage.additional_info);
    }

    public void lambda$show$12(g16 g16Var) {
        if (znc.h(this.currentAccount).p()) {
            g16Var.v();
            b41 b41Var = this.bulletin;
            if (b41Var != null) {
                b41Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(wi6.M0(2131754481, null)).j();
            pk7.u1(this.currentAccount).n0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$14(Context context, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, g16 g16Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        j41 j41Var = this.bulletinFactory;
        m83 m83Var = new m83();
        trc trcVar = new trc(this, (byte) 0);
        Objects.requireNonNull(g16Var);
        mo1 mo1Var = new mo1(g16Var, (byte) 8);
        int i2 = mm9.r1;
        if (context == null) {
            return;
        }
        TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
        byte[] bArr = tL_sponsoredMessage.random_id;
        tLMethod_messages_reportSponsoredMessage.random_id = bArr;
        tLMethod_messages_reportSponsoredMessage.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_reportSponsoredMessage, new x75(context, m83Var, j, bArr, mo1Var, j41Var, trcVar, i));
    }

    public void lambda$show$15(g16 g16Var) {
        if (znc.h(this.currentAccount).p()) {
            g16Var.v();
            b41 b41Var = this.bulletin;
            if (b41Var != null) {
                b41Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(wi6.M0(2131754481, null)).j();
            pk7.u1(this.currentAccount).n0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$16(cqc cqcVar) {
        cqcVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    public void lambda$show$17(defpackage.b41 r22, final org.telegram.tgnet.TLRPC.TL_sponsoredMessage r23, android.content.Context r24, defpackage.k0c r25, org.telegram.messenger.video.VideoAds.AdLayout r26, defpackage.cqc r27, android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.VideoAds.lambda$show$17(b41, org.telegram.tgnet.TLRPC$TL_sponsoredMessage, android.content.Context, k0c, org.telegram.messenger.video.VideoAds$AdLayout, cqc, android.view.View):void");
    }

    public void lambda$show$18(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        logSponsoredClicked(tL_sponsoredMessage);
        s11.t(view.getContext(), Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, pk7.u1(znc.t0).n4.P2.f, false, false);
    }

    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            b41 b41Var = this.bulletin;
            if (b41Var != null) {
                b41Var.b();
            }
        } else if (znc.h(this.currentAccount).p()) {
            b41 b41Var2 = this.bulletin;
            if (b41Var2 != null) {
                b41Var2.b();
                this.bulletin = null;
            }
            pk7.u1(this.currentAccount).n0(true);
            this.bulletinFactory.c(wi6.M0(2131754481, null)).j();
        } else {
            showPremium();
        }
    }

    public void lambda$show$3(b41 b41Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        b41 b41Var2 = this.bulletin;
        if (b41Var2 != null && b41Var2 == b41Var) {
            b41Var2.j = (tL_sponsoredMessage.max_display_duration - tL_sponsoredMessage.min_display_duration) * 1000;
            b41Var2.i(true);
        }
    }

    public void lambda$show$4(b41 b41Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Boolean bool) {
        b41 b41Var2 = this.bulletin;
        if (b41Var2 != null && b41Var2 == b41Var && bool.booleanValue() != zArr[0]) {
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
                b41 b41Var3 = this.bulletin;
                if (b41Var3 != null) {
                    b41Var3.b();
                    this.bulletin = null;
                }
            } else if (j2 <= 0) {
                b41 b41Var4 = this.bulletin;
                b41Var4.j = (int) j3;
                b41Var4.i(true);
            } else {
                bm.h3(runnable, j2);
            }
        }
    }

    public void lambda$show$5(b41 b41Var, boolean[] zArr) {
        b41 b41Var2 = this.bulletin;
        if (b41Var2 != null && b41Var2 == b41Var && !zArr[0]) {
            zArr[0] = true;
            g16 g16Var = this.currentMenu;
            if (g16Var != null) {
                g16Var.v();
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

    public void lambda$show$7(g16 g16Var, TLRPC.TL_sponsoredMessage tL_sponsoredMessage, Context context, View view) {
        g16Var.v();
        logSponsoredClicked(tL_sponsoredMessage);
        s11.t(context, Uri.parse(tL_sponsoredMessage.url), true, false, false, null, null, false, pk7.u1(this.currentAccount).n4.P2.f, false, false);
    }

    public static boolean lambda$show$8(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        bm.g(tL_sponsoredMessage.url);
        return true;
    }

    public static void lambda$show$9(TLRPC.TL_sponsoredMessage tL_sponsoredMessage, View view) {
        bm.g(tL_sponsoredMessage.sponsor_info);
    }

    public void lambda$showPremium$19(lv8 lv8Var) {
        if (lv8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (!this.loading && !this.loaded) {
            if (!znc.h(this.currentAccount).p() || !pk7.u1(this.currentAccount).K2()) {
                this.loading = true;
                TLMethod_messages_getSponsoredMessages tLMethod_messages_getSponsoredMessages = new TLMethod_messages_getSponsoredMessages();
                tLMethod_messages_getSponsoredMessages.peer = pk7.u1(this.currentAccount).l1(this.dialogId);
                tLMethod_messages_getSponsoredMessages.flags |= 1;
                tLMethod_messages_getSponsoredMessages.msg_id = this.msg_id;
                this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getSponsoredMessages, new mca(this, (byte) 24));
            }
        }
    }

    public static VideoAds make(int i, long j, int i2, j41 j41Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, j41Var, videoAdsCache);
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
            bm.h3(this.showRunnable, Math.max(0L, (i * 1000) - (System.currentTimeMillis() - this.lastTime)));
        }
    }

    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final TLRPC.TL_sponsoredMessage tL_sponsoredMessage = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        b41 b41Var = this.bulletin;
        if (b41Var != null) {
            b41Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        k0c k0cVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, k0cVar) {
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
        xxa xxaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = p0c.xi;
        xxaVar.i(new AdOptionsDrawable(X2, p0c.u0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(tL_sponsoredMessage.message);
        TLRPC.MessageMedia messageMedia = tL_sponsoredMessage.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.i(0, 0L, gu5.b(tL_sponsoredMessage.media.document), gu5.c(uf4.y(document.thumbs, 48, false, null, false), tL_sponsoredMessage.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y = uf4.y(photo.sizes, 48, true, null, true);
                    adLayout.imageView.i(0, 0L, gu5.i(y, tL_sponsoredMessage.media.photo), gu5.i(uf4.y(tL_sponsoredMessage.media.photo.sizes, 48, true, y, false), tL_sponsoredMessage.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = tL_sponsoredMessage.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y2 = uf4.y(photo2.sizes, 48, true, null, true);
                adLayout.imageView.i(0, 0L, gu5.i(y2, tL_sponsoredMessage.photo), gu5.i(uf4.y(tL_sponsoredMessage.photo.sizes, 48, true, y2, false), tL_sponsoredMessage.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, tL_sponsoredMessage.min_display_duration, tL_sponsoredMessage.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(p0c.u0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new sub(this, closeDrawable, (byte) 14));
        final b41 b = this.bulletinFactory.b(adLayout, tL_sponsoredMessage.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final djb djbVar = new djb(this, b, tL_sponsoredMessage, (byte) 26);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        cqc cqcVar = new cqc() {
            @Override
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, djbVar, jArr, currentTimeMillis, tL_sponsoredMessage, (Boolean) obj);
            }
        };
        bm.h3(djbVar, tL_sponsoredMessage.min_display_duration * 1000);
        b41 b41Var2 = this.bulletin;
        b41Var2.s = false;
        b41Var2.w = new djb(this, b, new boolean[1], (byte) 27);
        adLayout.titleTextView.setRightDrawableOnClick(new yc5(this, b, tL_sponsoredMessage, X, k0cVar, adLayout, cqcVar, (byte) 1));
        b41 b41Var3 = this.bulletin;
        sub subVar = new sub(this, tL_sponsoredMessage, (byte) 15);
        f31 f31Var = b41Var3.e;
        if (f31Var != null) {
            f31Var.setOnClickListener(subVar);
        }
        this.bulletin.j();
        logSponsoredShown(tL_sponsoredMessage);
    }

    public void showPremium() {
        lv8 lv8Var = this.premiumSheet;
        if (lv8Var != null) {
            lv8Var.dismiss();
            this.premiumSheet = null;
        }
        lv8 lv8Var2 = new lv8(new e() {
            {
                VideoAds.this = this;
            }

            @Override
            public Context getContext() {
                return bm.X(LaunchActivity.L1);
            }

            @Override
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override
            public Activity getParentActivity() {
                Activity X = bm.X(org.telegram.messenger.a.b);
                if (X == null) {
                    return LaunchActivity.L1;
                }
                return X;
            }
        }, 3, true);
        this.premiumSheet = lv8Var2;
        lv8Var2.n(new pfc(this, lv8Var2, (byte) 21));
        lv8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        g16 g16Var = this.currentMenu;
        if (g16Var == null || !g16Var.G()) {
            lv8 lv8Var = this.premiumSheet;
            if (lv8Var != null && !lv8Var.I) {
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
        boolean z = l21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_clickSponsoredMessage, null);
    }

    public void logSponsoredShown(TLRPC.TL_sponsoredMessage tL_sponsoredMessage) {
        if (tL_sponsoredMessage == null) {
            return;
        }
        TLMethod_messages_viewSponsoredMessage tLMethod_messages_viewSponsoredMessage = new TLMethod_messages_viewSponsoredMessage();
        tLMethod_messages_viewSponsoredMessage.random_id = tL_sponsoredMessage.random_id;
        boolean z = l21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_viewSponsoredMessage, null);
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
        g16 g16Var = this.currentMenu;
        if (g16Var != null) {
            g16Var.v();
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

    public static class AdLayout extends w21 {
        public final ImageView buttonView;
        public final mf0 imageView;
        private final LinearLayout linearLayout;
        public final ud6 subtitleTextView;
        public final xxa titleTextView;

        public AdLayout(Context context, k0c k0cVar) {
            super(context, k0cVar);
            setBackground(getThemedColor(p0c.oj));
            mf0 mf0Var = new mf0(context);
            this.imageView = mf0Var;
            mf0Var.setRoundRadius(bm.M(48.0f));
            addView(mf0Var, o6f.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = p0c.qj;
            getThemedColor(i);
            int i2 = p0c.pj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, o6f.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            xxa xxaVar = new xxa(context);
            this.titleTextView = xxaVar;
            xxaVar.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            r1c.W(xxaVar, i, k0cVar);
            xxaVar.setTextSize(14);
            xxaVar.setTypeface(bm.o());
            linearLayout.addView(xxaVar);
            ud6 ud6Var = new ud6(context, null);
            this.subtitleTextView = ud6Var;
            ud6Var.setPadding(bm.M(4.0f), 0, bm.M(4.0f), 0);
            r1c.X(ud6Var, i, k0cVar);
            r1c.G(ud6Var, i2, k0cVar);
            ud6Var.setTypeface(Typeface.SANS_SERIF);
            ud6Var.setTextSize(1, 13.0f);
            linearLayout.addView(ud6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = p0c.xi;
            tx9 d0 = p0c.d0(p0c.p1(0.15f, getThemedColor(i3)), 7, -1);
            n1c K = r1c.K(0.15f, i3);
            imageView.setBackground(d0);
            r1c.j(imageView, d0, null, K, k0cVar);
            addView(imageView, o6f.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(o6f.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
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
        public final dxb text = new dxb(wi6.M0(2131744739, null), 11.0f, bm.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = o40.e(context, 2131231252);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override
        public void draw(Canvas canvas) {
            RectF rectF = bm.P;
            rectF.set(getBounds());
            rectF.left += bm.M(4.0f);
            this.backgroundPaint.setColor(p0c.p1(this.alpha * 0.2f, this.color));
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
