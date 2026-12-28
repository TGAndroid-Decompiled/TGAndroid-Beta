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
    private n41 bulletin;
    private u41 bulletinFactory;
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
    private lt8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<bpc> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new s9f(this, (byte) 1);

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
            h63 h63Var = h63.h;
            this.showCrossAnimated = new sn(view, 0L, 420L, h63Var);
            this.showTimerAnimated = new sn(view, 0L, 420L, h63Var);
            this.timerScaleAnimated = new sn(view, 0L, 420L, h63Var);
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
        final ArrayList<bpc> ads = new ArrayList<>();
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

    private VideoAds(int i, long j, int i2, u41 u41Var, VideoAdsCache videoAdsCache) {
        this.lastTime = 0L;
        this.currentAccount = i;
        this.dialogId = j;
        this.msg_id = i2;
        this.cache = videoAdsCache;
        this.lastTime = System.currentTimeMillis();
        init(u41Var);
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

    private void init(u41 u41Var) {
        this.bulletinFactory = u41Var;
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
        if (tLObject instanceof xdd) {
            xdd xddVar = (xdd) tLObject;
            gj7.w1(this.currentAccount).q4(xddVar.users, false);
            gj7.w1(this.currentAccount).j4(xddVar.chats, false);
            this.ads.addAll(xddVar.messages);
            this.start_delay = xddVar.start_delay;
            this.between_delay = xddVar.between_delay;
            this.cache.ads.clear();
            this.cache.ads.addAll(xddVar.messages);
            VideoAdsCache videoAdsCache = this.cache;
            videoAdsCache.startDelay = xddVar.start_delay;
            videoAdsCache.betweenDelay = xddVar.between_delay;
        }
        this.cache.loadTime = System.currentTimeMillis();
        this.cache.loaded = true;
        this.loaded = true;
        this.loading = false;
        schedule();
    }

    public void lambda$load$1(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new g7f(this, tLObject, (byte) 3));
    }

    public static void lambda$show$10(bpc bpcVar, View view) {
        nm.g(bpcVar.additional_info);
    }

    public void lambda$show$12(g16 g16Var) {
        if (b6f.h(this.currentAccount).p()) {
            g16Var.v();
            n41 n41Var = this.bulletin;
            if (n41Var != null) {
                n41Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(ki6.M0(2131754481, null)).j();
            gj7.w1(this.currentAccount).o0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$14(Context context, bpc bpcVar, g16 g16Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        u41 u41Var = this.bulletinFactory;
        w73 w73Var = new w73();
        s9f s9fVar = new s9f(this, (byte) 0);
        Objects.requireNonNull(g16Var);
        dp1 dp1Var = new dp1(g16Var, (byte) 9);
        int i2 = uj9.u1;
        if (context == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        byte[] bArr = bpcVar.random_id;
        tLMethod.random_id = bArr;
        tLMethod.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new d95(context, w73Var, j, bArr, dp1Var, u41Var, s9fVar, i));
    }

    public void lambda$show$15(g16 g16Var) {
        if (b6f.h(this.currentAccount).p()) {
            g16Var.v();
            n41 n41Var = this.bulletin;
            if (n41Var != null) {
                n41Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(ki6.M0(2131754481, null)).j();
            gj7.w1(this.currentAccount).o0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$16(d8f d8fVar) {
        d8fVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    public void lambda$show$17(defpackage.n41 r22, final defpackage.bpc r23, android.content.Context r24, defpackage.wie r25, org.telegram.messenger.video.VideoAds.AdLayout r26, defpackage.d8f r27, android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.VideoAds.lambda$show$17(n41, bpc, android.content.Context, wie, org.telegram.messenger.video.VideoAds$AdLayout, d8f, android.view.View):void");
    }

    public void lambda$show$18(bpc bpcVar, View view) {
        logSponsoredClicked(bpcVar);
        e21.t(view.getContext(), Uri.parse(bpcVar.url), true, false, false, null, null, false, gj7.w1(b6f.w0).r4.Q2.f, false, false);
    }

    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            n41 n41Var = this.bulletin;
            if (n41Var != null) {
                n41Var.b();
            }
        } else if (b6f.h(this.currentAccount).p()) {
            n41 n41Var2 = this.bulletin;
            if (n41Var2 != null) {
                n41Var2.b();
                this.bulletin = null;
            }
            gj7.w1(this.currentAccount).o0(true);
            this.bulletinFactory.c(ki6.M0(2131754481, null)).j();
        } else {
            showPremium();
        }
    }

    public void lambda$show$3(n41 n41Var, bpc bpcVar) {
        n41 n41Var2 = this.bulletin;
        if (n41Var2 != null && n41Var2 == n41Var) {
            n41Var2.j = (bpcVar.max_display_duration - bpcVar.min_display_duration) * 1000;
            n41Var2.i(true);
        }
    }

    public void lambda$show$4(n41 n41Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, bpc bpcVar, Boolean bool) {
        n41 n41Var2 = this.bulletin;
        if (n41Var2 != null && n41Var2 == n41Var && bool.booleanValue() != zArr[0]) {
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
            long j2 = (bpcVar.min_display_duration * 1000) - currentTimeMillis;
            long j3 = (bpcVar.max_display_duration * 1000) - currentTimeMillis;
            if (j3 <= 0) {
                n41 n41Var3 = this.bulletin;
                if (n41Var3 != null) {
                    n41Var3.b();
                    this.bulletin = null;
                }
            } else if (j2 <= 0) {
                n41 n41Var4 = this.bulletin;
                n41Var4.j = (int) j3;
                n41Var4.i(true);
            } else {
                nm.i3(runnable, j2);
            }
        }
    }

    public void lambda$show$5(n41 n41Var, boolean[] zArr) {
        n41 n41Var2 = this.bulletin;
        if (n41Var2 != null && n41Var2 == n41Var && !zArr[0]) {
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

    public void lambda$show$7(g16 g16Var, bpc bpcVar, Context context, View view) {
        g16Var.v();
        logSponsoredClicked(bpcVar);
        e21.t(context, Uri.parse(bpcVar.url), true, false, false, null, null, false, gj7.w1(this.currentAccount).r4.Q2.f, false, false);
    }

    public static boolean lambda$show$8(bpc bpcVar, View view) {
        nm.g(bpcVar.url);
        return true;
    }

    public static void lambda$show$9(bpc bpcVar, View view) {
        nm.g(bpcVar.sponsor_info);
    }

    public void lambda$showPremium$19(lt8 lt8Var) {
        if (lt8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (!this.loading && !this.loaded) {
            if (!b6f.h(this.currentAccount).p() || !gj7.w1(this.currentAccount).N2()) {
                this.loading = true;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gj7.w1(this.currentAccount).n1(this.dialogId);
                tLMethod.flags |= 1;
                tLMethod.msg_id = this.msg_id;
                this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new kpa(this, (byte) 22));
            }
        }
    }

    public static VideoAds make(int i, long j, int i2, u41 u41Var) {
        VideoAdsLocation videoAdsLocation = new VideoAdsLocation(i, j);
        LruCache<VideoAdsLocation, VideoAdsCache> lruCache = cached;
        VideoAdsCache videoAdsCache = lruCache.get(videoAdsLocation);
        if (videoAdsCache == null || videoAdsCache.msgId != i2 || System.currentTimeMillis() - videoAdsCache.loadTime > 180000) {
            videoAdsCache = new VideoAdsCache(i2);
            lruCache.put(videoAdsLocation, videoAdsCache);
        }
        return new VideoAds(i, j, i2, u41Var, videoAdsCache);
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
        final bpc bpcVar = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        n41 n41Var = this.bulletin;
        if (n41Var != null) {
            n41Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        wie wieVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, wieVar) {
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
        adLayout.titleTextView.k(bpcVar.title);
        hua huaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = aje.xi;
        huaVar.i(new AdOptionsDrawable(X2, aje.u0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(bpcVar.message);
        TLRPC.MessageMedia messageMedia = bpcVar.media;
        if (messageMedia != null) {
            TLRPC.Document document = messageMedia.document;
            if (document != null) {
                adLayout.imageView.h(0, 0L, yt5.b(bpcVar.media.document), yt5.c(og4.y(document.thumbs, 48, false, null, false), bpcVar.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = messageMedia.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y = og4.y(photo.sizes, 48, true, null, true);
                    adLayout.imageView.h(0, 0L, yt5.i(y, bpcVar.media.photo), yt5.i(og4.y(bpcVar.media.photo.sizes, 48, true, y, false), bpcVar.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = bpcVar.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y2 = og4.y(photo2.sizes, 48, true, null, true);
                adLayout.imageView.h(0, 0L, yt5.i(y2, bpcVar.photo), yt5.i(og4.y(bpcVar.photo.sizes, 48, true, y2, false), bpcVar.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, bpcVar.min_display_duration, bpcVar.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(aje.u0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new lde(this, closeDrawable, (byte) 14));
        final n41 b = this.bulletinFactory.b(adLayout, bpcVar.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final pdb pdbVar = new pdb(this, b, bpcVar, (byte) 26);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        d8f d8fVar = new d8f() {
            @Override
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, pdbVar, jArr, currentTimeMillis, bpcVar, (Boolean) obj);
            }
        };
        nm.i3(pdbVar, bpcVar.min_display_duration * 1000);
        n41 n41Var2 = this.bulletin;
        n41Var2.s = false;
        n41Var2.w = new pdb(this, b, new boolean[1], (byte) 27);
        adLayout.titleTextView.setRightDrawableOnClick(new de5(this, b, bpcVar, X, wieVar, adLayout, d8fVar, (byte) 1));
        n41 n41Var3 = this.bulletin;
        lde ldeVar = new lde(this, bpcVar, (byte) 15);
        s31 s31Var = n41Var3.e;
        if (s31Var != null) {
            s31Var.setOnClickListener(ldeVar);
        }
        this.bulletin.j();
        logSponsoredShown(bpcVar);
    }

    public void showPremium() {
        lt8 lt8Var = this.premiumSheet;
        if (lt8Var != null) {
            lt8Var.dismiss();
            this.premiumSheet = null;
        }
        lt8 lt8Var2 = new lt8(new e() {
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
        this.premiumSheet = lt8Var2;
        lt8Var2.m(new g7f(this, lt8Var2, (byte) 2));
        lt8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        g16 g16Var = this.currentMenu;
        if (g16Var == null || !g16Var.G()) {
            lt8 lt8Var = this.premiumSheet;
            if (lt8Var != null && !lt8Var.L) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void logSponsoredClicked(bpc bpcVar) {
        if (bpcVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.random_id = bpcVar.random_id;
        tLMethod.media = false;
        tLMethod.fullscreen = false;
        boolean z = y21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, null);
    }

    public void logSponsoredShown(bpc bpcVar) {
        if (bpcVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.random_id = bpcVar.random_id;
        boolean z = y21.a;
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
        nm.r(this.showRunnable);
        setWaitingPaused(true);
    }

    public static class AdLayout extends j31 {
        public final ImageView buttonView;
        public final cg0 imageView;
        private final LinearLayout linearLayout;
        public final kd6 subtitleTextView;
        public final hua titleTextView;

        public AdLayout(Context context, wie wieVar) {
            super(context, wieVar);
            setBackground(getThemedColor(aje.oj));
            cg0 cg0Var = new cg0(context);
            this.imageView = cg0Var;
            cg0Var.setRoundRadius(nm.M(48.0f));
            addView(cg0Var, nqh.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = aje.qj;
            getThemedColor(i);
            int i2 = aje.pj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, nqh.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            hua huaVar = new hua(context);
            this.titleTextView = huaVar;
            huaVar.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            cke.W(huaVar, i, wieVar);
            huaVar.setTextSize(14);
            huaVar.setTypeface(nm.o());
            linearLayout.addView(huaVar);
            kd6 kd6Var = new kd6(context, null);
            this.subtitleTextView = kd6Var;
            kd6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
            cke.X(kd6Var, i, wieVar);
            cke.G(kd6Var, i2, wieVar);
            kd6Var.setTypeface(Typeface.SANS_SERIF);
            kd6Var.setTextSize(1, 13.0f);
            linearLayout.addView(kd6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = aje.xi;
            wu9 d0 = aje.d0(aje.q1(0.15f, getThemedColor(i3)), 7, -1);
            yje K = cke.K(0.15f, i3);
            imageView.setBackground(d0);
            cke.j(imageView, d0, null, K, wieVar);
            addView(imageView, nqh.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(nqh.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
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
        public final qfe text = new qfe(ki6.M0(2131744711, null), 11.0f, nm.o());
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
            this.backgroundPaint.setColor(aje.q1(this.alpha * 0.2f, this.color));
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
