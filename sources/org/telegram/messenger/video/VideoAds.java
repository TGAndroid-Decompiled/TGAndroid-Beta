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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public class VideoAds {
    private static final LruCache<VideoAdsLocation, VideoAdsCache> cached = new LruCache<>(3);
    private int between_delay;
    private o41 bulletin;
    private v41 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private h16 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private dv8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<trc> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new mdf(this, (byte) 1);

    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final sn showCrossAnimated;
        private final sn showTimerAnimated;
        private final long startTime;
        private final uo timer;
        private final sn timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            uo uoVar = new uo(false, true, true);
            this.timer = uoVar;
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
            uoVar.setCallback(view);
            uoVar.b = 17;
            uoVar.w(nm.M(12.0f));
            uoVar.x(nm.r1("fonts/num.otf"));
            uoVar.N = nm.q.x;
            uoVar.u(-1);
            i63 i63Var = i63.h;
            this.showCrossAnimated = new sn(view, 0L, 420L, i63Var);
            this.showTimerAnimated = new sn(view, 0L, 420L, i63Var);
            this.timerScaleAnimated = new sn(view, 0L, 420L, i63Var);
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
            sn snVar = this.timerScaleAnimated;
            if (valueOf.length() >= 3) {
                f = 0.825f;
            } else if (valueOf.length() >= 2) {
                f = 0.875f;
            } else {
                f = 1.0f;
            }
            float f3 = snVar.f(false, f);
            canvas.save();
            canvas.scale(f3, f3, centerX, centerY);
            this.timer.t(valueOf, true, true);
            this.timer.o(centerX - 1.0f, centerY - 1.0f, centerX + 1.0f, centerY + 1.0f);
            uo uoVar = this.timer;
            uoVar.C = (int) (this.alpha * e);
            uoVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * e));
            this.paint.setStrokeWidth(nm.M(2.0f));
            RectF rectF = nm.P;
            rectF.set(centerX - nm.M(9.0f), centerY - nm.M(9.0f), nm.M(9.0f) + centerX, nm.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, this.paint);
            sn snVar2 = this.showCrossAnimated;
            if ((1.0f - f2) * 360.0f > 75.0f) {
                z2 = true;
            }
            float e2 = snVar2.e(z2);
            float V1 = nm.V1(centerX, nm.M(8.0f) + centerX, e);
            float V12 = nm.V1(centerY, centerY - nm.M(8.0f), e);
            float V13 = nm.V1(0.35f, 1.0f, e2) * nm.Y1(e, nm.M(5.0f), nm.M(3.0f));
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
            return nm.M(24.0f);
        }

        @Override
        public int getIntrinsicWidth() {
            return nm.M(24.0f);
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
        final ArrayList<trc> ads = new ArrayList<>();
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

    private VideoAds(int i, long j, int i2, v41 v41Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(v41Var);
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

    private void init(v41 v41Var) {
        this.bulletinFactory = v41Var;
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
        if (tLObject instanceof rgd) {
            rgd rgdVar = (rgd) tLObject;
            mk7.w1(this.currentAccount).o4(rgdVar.users, false);
            mk7.w1(this.currentAccount).h4(rgdVar.chats, false);
            this.ads.addAll(rgdVar.messages);
            this.start_delay = rgdVar.start_delay;
            this.between_delay = rgdVar.between_delay;
            this.cache.ads.clear();
            this.cache.ads.addAll(rgdVar.messages);
            VideoAdsCache videoAdsCache = this.cache;
            videoAdsCache.startDelay = rgdVar.start_delay;
            videoAdsCache.betweenDelay = rgdVar.between_delay;
        }
        this.cache.loadTime = System.currentTimeMillis();
        this.cache.loaded = true;
        this.loaded = true;
        this.loading = false;
        schedule();
    }

    public void lambda$load$1(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new jaf(this, tLObject, (byte) 9));
    }

    public static void lambda$show$10(trc trcVar, View view) {
        nm.g(trcVar.additional_info);
    }

    public void lambda$show$12(h16 h16Var) {
        if (t9f.h(this.currentAccount).p()) {
            h16Var.v();
            o41 o41Var = this.bulletin;
            if (o41Var != null) {
                o41Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(fj6.M0(2131754481, null)).j();
            mk7.w1(this.currentAccount).o0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$14(Context context, trc trcVar, h16 h16Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        v41 v41Var = this.bulletinFactory;
        x73 x73Var = new x73();
        mdf mdfVar = new mdf(this, (byte) 0);
        Objects.requireNonNull(h16Var);
        hp1 hp1Var = new hp1(h16Var, (byte) 9);
        int i2 = ml9.u1;
        if (context == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        byte[] bArr = trcVar.random_id;
        tLMethod.random_id = bArr;
        tLMethod.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new e95(context, x73Var, j, bArr, hp1Var, v41Var, mdfVar, i));
    }

    public void lambda$show$15(h16 h16Var) {
        if (t9f.h(this.currentAccount).p()) {
            h16Var.v();
            o41 o41Var = this.bulletin;
            if (o41Var != null) {
                o41Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(fj6.M0(2131754481, null)).j();
            mk7.w1(this.currentAccount).o0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$16(ubf ubfVar) {
        ubfVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    public void lambda$show$17(defpackage.o41 r22, final defpackage.trc r23, android.content.Context r24, defpackage.ule r25, org.telegram.messenger.video.VideoAds.AdLayout r26, defpackage.ubf r27, android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.VideoAds.lambda$show$17(o41, trc, android.content.Context, ule, org.telegram.messenger.video.VideoAds$AdLayout, ubf, android.view.View):void");
    }

    public void lambda$show$18(trc trcVar, View view) {
        logSponsoredClicked(trcVar);
        f21.t(view.getContext(), Uri.parse(trcVar.url), true, false, false, null, null, false, mk7.w1(t9f.w0).r4.S2.f, false, false);
    }

    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            o41 o41Var = this.bulletin;
            if (o41Var != null) {
                o41Var.b();
            }
        } else if (t9f.h(this.currentAccount).p()) {
            o41 o41Var2 = this.bulletin;
            if (o41Var2 != null) {
                o41Var2.b();
                this.bulletin = null;
            }
            mk7.w1(this.currentAccount).o0(true);
            this.bulletinFactory.c(fj6.M0(2131754481, null)).j();
        } else {
            showPremium();
        }
    }

    public void lambda$show$3(o41 o41Var, trc trcVar) {
        o41 o41Var2 = this.bulletin;
        if (o41Var2 != null && o41Var2 == o41Var) {
            o41Var2.j = (trcVar.max_display_duration - trcVar.min_display_duration) * 1000;
            o41Var2.i(true);
        }
    }

    public void lambda$show$4(o41 o41Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, trc trcVar, Boolean bool) {
        o41 o41Var2 = this.bulletin;
        if (o41Var2 != null && o41Var2 == o41Var && bool.booleanValue() != zArr[0]) {
            boolean booleanValue = bool.booleanValue();
            zArr[0] = booleanValue;
            closeDrawable.setPaused(booleanValue);
            if (zArr[0]) {
                this.bulletin.i(false);
                jArr[0] = System.currentTimeMillis();
                nm.r(runnable);
                return;
            }
            nm.r(runnable);
            jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
            long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
            long j2 = (trcVar.min_display_duration * 1000) - currentTimeMillis;
            long j3 = (trcVar.max_display_duration * 1000) - currentTimeMillis;
            if (j3 <= 0) {
                o41 o41Var3 = this.bulletin;
                if (o41Var3 != null) {
                    o41Var3.b();
                    this.bulletin = null;
                }
            } else if (j2 <= 0) {
                o41 o41Var4 = this.bulletin;
                o41Var4.j = (int) j3;
                o41Var4.i(true);
            } else {
                nm.i3(runnable, j2);
            }
        }
    }

    public void lambda$show$5(o41 o41Var, boolean[] zArr) {
        o41 o41Var2 = this.bulletin;
        if (o41Var2 != null && o41Var2 == o41Var && !zArr[0]) {
            zArr[0] = true;
            h16 h16Var = this.currentMenu;
            if (h16Var != null) {
                h16Var.v();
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

    public void lambda$show$7(h16 h16Var, trc trcVar, Context context, View view) {
        h16Var.v();
        logSponsoredClicked(trcVar);
        f21.t(context, Uri.parse(trcVar.url), true, false, false, null, null, false, mk7.w1(this.currentAccount).r4.S2.f, false, false);
    }

    public static boolean lambda$show$8(trc trcVar, View view) {
        nm.g(trcVar.url);
        return true;
    }

    public static void lambda$show$9(trc trcVar, View view) {
        nm.g(trcVar.sponsor_info);
    }

    public void lambda$showPremium$19(dv8 dv8Var) {
        if (dv8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (!this.loading && !this.loaded) {
            if (!t9f.h(this.currentAccount).p() || !mk7.w1(this.currentAccount).N2()) {
                this.loading = true;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = mk7.w1(this.currentAccount).n1(this.dialogId);
                tLMethod.flags |= 1;
                tLMethod.msg_id = this.msg_id;
                this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new dra(this, (byte) 22));
            }
        }
    }

    public static VideoAds make(int i, long j, int i2, v41 v41Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, v41Var, videoAdsCache);
    }

    private void schedule() {
        int i;
        nm.r(this.showRunnable);
        if (this.loaded && !this.ads.isEmpty()) {
            if (this.first) {
                i = this.start_delay;
            } else {
                i = this.between_delay;
            }
            nm.i3(this.showRunnable, Math.max(0L, (i * 1000) - (System.currentTimeMillis() - this.lastTime)));
        }
    }

    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final trc trcVar = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        o41 o41Var = this.bulletin;
        if (o41Var != null) {
            o41Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        ule uleVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, uleVar) {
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
        adLayout.titleTextView.k(trcVar.title);
        bwa bwaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = yle.xi;
        bwaVar.i(new AdOptionsDrawable(X2, yle.u0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(trcVar.message);
        TLRPC.MessageMedia messageMedia = trcVar.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.h(0, 0L, au5.b(trcVar.media.document), au5.c(pg4.y(document.thumbs, 48, false, null, false), trcVar.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y = pg4.y(photo.sizes, 48, true, null, true);
                    adLayout.imageView.h(0, 0L, au5.i(y, trcVar.media.photo), au5.i(pg4.y(trcVar.media.photo.sizes, 48, true, y, false), trcVar.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = trcVar.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y2 = pg4.y(photo2.sizes, 48, true, null, true);
                adLayout.imageView.h(0, 0L, au5.i(y2, trcVar.photo), au5.i(pg4.y(trcVar.photo.sizes, 48, true, y2, false), trcVar.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, trcVar.min_display_duration, trcVar.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(yle.u0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new hge(this, closeDrawable, (byte) 14));
        final o41 b = this.bulletinFactory.b(adLayout, trcVar.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final bfb bfbVar = new bfb(this, b, trcVar, (byte) 28);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        ubf ubfVar = new ubf() {
            @Override
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, bfbVar, jArr, currentTimeMillis, trcVar, (Boolean) obj);
            }
        };
        nm.i3(bfbVar, trcVar.min_display_duration * 1000);
        o41 o41Var2 = this.bulletin;
        o41Var2.s = false;
        o41Var2.w = new bfb(this, b, new boolean[1], (byte) 29);
        adLayout.titleTextView.setRightDrawableOnClick(new fe5(this, b, trcVar, X, uleVar, adLayout, ubfVar, (byte) 1));
        o41 o41Var3 = this.bulletin;
        hge hgeVar = new hge(this, trcVar, (byte) 15);
        t31 t31Var = o41Var3.e;
        if (t31Var != null) {
            t31Var.setOnClickListener(hgeVar);
        }
        this.bulletin.j();
        logSponsoredShown(trcVar);
    }

    public void showPremium() {
        dv8 dv8Var = this.premiumSheet;
        if (dv8Var != null) {
            dv8Var.dismiss();
            this.premiumSheet = null;
        }
        dv8 dv8Var2 = new dv8(new e() {
            {
                VideoAds.this = this;
            }

            @Override
            public Context getContext() {
                return nm.X(LaunchActivity.N1);
            }

            @Override
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override
            public Activity getParentActivity() {
                Activity X = nm.X(org.telegram.messenger.a.b);
                if (X == null) {
                    return LaunchActivity.N1;
                }
                return X;
            }
        }, 3, true);
        this.premiumSheet = dv8Var2;
        dv8Var2.m(new jaf(this, dv8Var2, (byte) 8));
        dv8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        h16 h16Var = this.currentMenu;
        if (h16Var == null || !h16Var.G()) {
            dv8 dv8Var = this.premiumSheet;
            if (dv8Var != null && !dv8Var.L) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void logSponsoredClicked(trc trcVar) {
        if (trcVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.random_id = trcVar.random_id;
        tLMethod.media = false;
        tLMethod.fullscreen = false;
        boolean z = z21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, null);
    }

    public void logSponsoredShown(trc trcVar) {
        if (trcVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.random_id = trcVar.random_id;
        boolean z = z21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            nm.r(this.showRunnable);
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
        h16 h16Var = this.currentMenu;
        if (h16Var != null) {
            h16Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        nm.r(this.showRunnable);
        setWaitingPaused(true);
    }

    public static class AdLayout extends k31 {
        public final ImageView buttonView;
        public final cg0 imageView;
        private final LinearLayout linearLayout;
        public final od6 subtitleTextView;
        public final bwa titleTextView;

        public AdLayout(Context context, ule uleVar) {
            super(context, uleVar);
            setBackground(getThemedColor(yle.oj));
            cg0 cg0Var = new cg0(context);
            this.imageView = cg0Var;
            cg0Var.setRoundRadius(nm.M(48.0f));
            addView(cg0Var, euh.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = yle.qj;
            getThemedColor(i);
            int i2 = yle.pj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, euh.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            bwa bwaVar = new bwa(context);
            this.titleTextView = bwaVar;
            bwaVar.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            ane.W(bwaVar, i, uleVar);
            bwaVar.setTextSize(14);
            bwaVar.setTypeface(nm.o());
            linearLayout.addView(bwaVar);
            od6 od6Var = new od6(context, null);
            this.subtitleTextView = od6Var;
            od6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            ane.X(od6Var, i, uleVar);
            ane.G(od6Var, i2, uleVar);
            od6Var.setTypeface(Typeface.SANS_SERIF);
            od6Var.setTextSize(1, 13.0f);
            linearLayout.addView(od6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = yle.xi;
            qw9 d0 = yle.d0(yle.q1(0.15f, getThemedColor(i3)), 7, -1);
            wme K = ane.K(0.15f, i3);
            imageView.setBackground(d0);
            ane.j(imageView, d0, null, K, uleVar);
            addView(imageView, euh.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(euh.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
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
        public final mie text = new mie(fj6.M0(2131744678, null), 11.0f, nm.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = h50.e(context, 2131231253);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override
        public void draw(Canvas canvas) {
            RectF rectF = nm.P;
            rectF.set(getBounds());
            rectF.left += nm.M(4.0f);
            this.backgroundPaint.setColor(yle.q1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + nm.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - nm.M(12.99f), getBounds().centerY() - nm.M(5.665f), getBounds().right - nm.M(1.66f), nm.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override
        public int getIntrinsicHeight() {
            return nm.M(16.0f);
        }

        @Override
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + nm.M(4.0f) + nm.M(18.0f));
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
