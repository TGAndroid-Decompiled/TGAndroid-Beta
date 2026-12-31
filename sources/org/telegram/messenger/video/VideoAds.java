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
    private c41 bulletin;
    private j41 bulletinFactory;
    private long bulletinShowTime;
    private final VideoAdsCache cache;
    private final int currentAccount;
    private long currentBulletinPassedTime;
    private wx5 currentMenu;
    private float currentMenuTranslationY;
    private final long dialogId;
    private boolean lastPopupShown;
    private long lastTime;
    private boolean loaded;
    private boolean loading;
    private final int msg_id;
    private Runnable onPopupCallback;
    private gq8 premiumSheet;
    private int requestId;
    private int start_delay;
    public boolean videoWasPlaying;
    private boolean waitingPaused;
    private long waitingTimeSince;
    private final ArrayList<cwc> ads = new ArrayList<>();
    private boolean first = true;
    private final Runnable showRunnable = new plf(this, (byte) 1);

    public static class CloseDrawable extends Drawable {
        private int alpha;
        private final long max_display_duration;
        private final long min_display_duration;
        private long minusTime;
        private final Paint paint;
        private final View parentView;
        private boolean paused;
        private long pausedTime;
        private final un showCrossAnimated;
        private final un showTimerAnimated;
        private final long startTime;
        private final wo timer;
        private final un timerScaleAnimated;

        public CloseDrawable(View view, int i, int i2, long j) {
            wo woVar = new wo(false, true, true);
            this.timer = woVar;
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
            woVar.setCallback(view);
            woVar.b = 17;
            woVar.w(pm.M(12.0f));
            woVar.x(pm.r1("fonts/num.otf"));
            woVar.N = pm.q.x;
            woVar.u(-1);
            t43 t43Var = t43.h;
            this.showCrossAnimated = new un(view, 0L, 420L, t43Var);
            this.showTimerAnimated = new un(view, 0L, 420L, t43Var);
            this.timerScaleAnimated = new un(view, 0L, 420L, t43Var);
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
            un unVar = this.timerScaleAnimated;
            if (valueOf.length() >= 3) {
                f = 0.825f;
            } else if (valueOf.length() >= 2) {
                f = 0.875f;
            } else {
                f = 1.0f;
            }
            float f3 = unVar.f(false, f);
            canvas.save();
            canvas.scale(f3, f3, centerX, centerY);
            this.timer.t(valueOf, true, true);
            this.timer.o(centerX - 1.0f, centerY - 1.0f, centerX + 1.0f, centerY + 1.0f);
            wo woVar = this.timer;
            woVar.C = (int) (this.alpha * e);
            woVar.draw(canvas);
            canvas.restore();
            this.paint.setAlpha((int) (this.alpha * e));
            this.paint.setStrokeWidth(pm.M(2.0f));
            RectF rectF = pm.P;
            rectF.set(centerX - pm.M(9.0f), centerY - pm.M(9.0f), pm.M(9.0f) + centerX, pm.M(9.0f) + centerY);
            canvas.drawArc(rectF, -90.0f, f2 * (-360.0f), false, this.paint);
            un unVar2 = this.showCrossAnimated;
            if ((1.0f - f2) * 360.0f > 75.0f) {
                z2 = true;
            }
            float e2 = unVar2.e(z2);
            float V1 = pm.V1(centerX, pm.M(8.0f) + centerX, e);
            float V12 = pm.V1(centerY, centerY - pm.M(8.0f), e);
            float V13 = pm.V1(0.35f, 1.0f, e2) * pm.Y1(e, pm.M(5.0f), pm.M(3.0f));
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
            return pm.M(24.0f);
        }

        @Override
        public int getIntrinsicWidth() {
            return pm.M(24.0f);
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
        final ArrayList<cwc> ads = new ArrayList<>();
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
        if (tLObject instanceof apd) {
            apd apdVar = (apd) tLObject;
            gg7.w1(this.currentAccount).o4(apdVar.users, false);
            gg7.w1(this.currentAccount).h4(apdVar.chats, false);
            this.ads.addAll(apdVar.messages);
            this.start_delay = apdVar.start_delay;
            this.between_delay = apdVar.between_delay;
            this.cache.ads.clear();
            this.cache.ads.addAll(apdVar.messages);
            VideoAdsCache videoAdsCache = this.cache;
            videoAdsCache.startDelay = apdVar.start_delay;
            videoAdsCache.betweenDelay = apdVar.between_delay;
        }
        this.cache.loadTime = System.currentTimeMillis();
        this.cache.loaded = true;
        this.loaded = true;
        this.loading = false;
        schedule();
    }

    public void lambda$load$1(TLObject tLObject, jxb jxbVar) {
        pm.h3(new nif(this, tLObject, (byte) 8));
    }

    public static void lambda$show$10(cwc cwcVar, View view) {
        pm.g(cwcVar.additional_info);
    }

    public void lambda$show$12(wx5 wx5Var) {
        if (zhf.h(this.currentAccount).p()) {
            wx5Var.v();
            c41 c41Var = this.bulletin;
            if (c41Var != null) {
                c41Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(rf6.M0(2131754481, null)).j();
            gg7.w1(this.currentAccount).o0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$14(Context context, cwc cwcVar, wx5 wx5Var) {
        int i = this.currentAccount;
        long j = this.dialogId;
        j41 j41Var = this.bulletinFactory;
        i63 i63Var = new i63();
        plf plfVar = new plf(this, (byte) 0);
        Objects.requireNonNull(wx5Var);
        po1 po1Var = new po1(wx5Var, (byte) 9);
        int i2 = bg9.u1;
        if (context == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        byte[] bArr = cwcVar.random_id;
        tLMethod.random_id = bArr;
        tLMethod.option = new byte[0];
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new j65(context, i63Var, j, bArr, po1Var, j41Var, plfVar, i));
    }

    public void lambda$show$15(wx5 wx5Var) {
        if (zhf.h(this.currentAccount).p()) {
            wx5Var.v();
            c41 c41Var = this.bulletin;
            if (c41Var != null) {
                c41Var.i(true);
                this.bulletin.b();
            }
            this.bulletinFactory.c(rf6.M0(2131754481, null)).j();
            gg7.w1(this.currentAccount).o0(true);
            return;
        }
        showPremium();
    }

    public void lambda$show$16(yjf yjfVar) {
        yjfVar.a(Boolean.FALSE);
        this.currentMenu = null;
        checkPopupShownCallback();
    }

    public void lambda$show$17(defpackage.c41 r22, final defpackage.cwc r23, android.content.Context r24, defpackage.wue r25, org.telegram.messenger.video.VideoAds.AdLayout r26, defpackage.yjf r27, android.view.View r28) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.messenger.video.VideoAds.lambda$show$17(c41, cwc, android.content.Context, wue, org.telegram.messenger.video.VideoAds$AdLayout, yjf, android.view.View):void");
    }

    public void lambda$show$18(cwc cwcVar, View view) {
        logSponsoredClicked(cwcVar);
        j4h.t(view.getContext(), Uri.parse(cwcVar.url), true, false, false, null, null, false, gg7.w1(zhf.w0).r4.S2.f, false, false);
    }

    public void lambda$show$2(CloseDrawable closeDrawable, View view) {
        if (closeDrawable.isCrossAvailable()) {
            c41 c41Var = this.bulletin;
            if (c41Var != null) {
                c41Var.b();
            }
        } else if (zhf.h(this.currentAccount).p()) {
            c41 c41Var2 = this.bulletin;
            if (c41Var2 != null) {
                c41Var2.b();
                this.bulletin = null;
            }
            gg7.w1(this.currentAccount).o0(true);
            this.bulletinFactory.c(rf6.M0(2131754481, null)).j();
        } else {
            showPremium();
        }
    }

    public void lambda$show$3(c41 c41Var, cwc cwcVar) {
        c41 c41Var2 = this.bulletin;
        if (c41Var2 != null && c41Var2 == c41Var) {
            c41Var2.j = (cwcVar.max_display_duration - cwcVar.min_display_duration) * 1000;
            c41Var2.i(true);
        }
    }

    public void lambda$show$4(c41 c41Var, boolean[] zArr, CloseDrawable closeDrawable, long[] jArr, Runnable runnable, long[] jArr2, long j, cwc cwcVar, Boolean bool) {
        c41 c41Var2 = this.bulletin;
        if (c41Var2 != null && c41Var2 == c41Var && bool.booleanValue() != zArr[0]) {
            boolean booleanValue = bool.booleanValue();
            zArr[0] = booleanValue;
            closeDrawable.setPaused(booleanValue);
            if (zArr[0]) {
                this.bulletin.i(false);
                jArr[0] = System.currentTimeMillis();
                pm.r(runnable);
                return;
            }
            pm.r(runnable);
            jArr2[0] = (System.currentTimeMillis() - jArr[0]) + jArr2[0];
            long currentTimeMillis = (System.currentTimeMillis() - j) - jArr2[0];
            long j2 = (cwcVar.min_display_duration * 1000) - currentTimeMillis;
            long j3 = (cwcVar.max_display_duration * 1000) - currentTimeMillis;
            if (j3 <= 0) {
                c41 c41Var3 = this.bulletin;
                if (c41Var3 != null) {
                    c41Var3.b();
                    this.bulletin = null;
                }
            } else if (j2 <= 0) {
                c41 c41Var4 = this.bulletin;
                c41Var4.j = (int) j3;
                c41Var4.i(true);
            } else {
                pm.i3(runnable, j2);
            }
        }
    }

    public void lambda$show$5(c41 c41Var, boolean[] zArr) {
        c41 c41Var2 = this.bulletin;
        if (c41Var2 != null && c41Var2 == c41Var && !zArr[0]) {
            zArr[0] = true;
            wx5 wx5Var = this.currentMenu;
            if (wx5Var != null) {
                wx5Var.v();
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

    public void lambda$show$7(wx5 wx5Var, cwc cwcVar, Context context, View view) {
        wx5Var.v();
        logSponsoredClicked(cwcVar);
        j4h.t(context, Uri.parse(cwcVar.url), true, false, false, null, null, false, gg7.w1(this.currentAccount).r4.S2.f, false, false);
    }

    public static boolean lambda$show$8(cwc cwcVar, View view) {
        pm.g(cwcVar.url);
        return true;
    }

    public static void lambda$show$9(cwc cwcVar, View view) {
        pm.g(cwcVar.sponsor_info);
    }

    public void lambda$showPremium$19(gq8 gq8Var) {
        if (gq8Var == this.premiumSheet) {
            this.premiumSheet = null;
            checkPopupShownCallback();
        }
    }

    private void load() {
        if (!this.loading && !this.loaded) {
            if (!zhf.h(this.currentAccount).p() || !gg7.w1(this.currentAccount).N2()) {
                this.loading = true;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = gg7.w1(this.currentAccount).n1(this.dialogId);
                tLMethod.flags |= 1;
                tLMethod.msg_id = this.msg_id;
                this.requestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new oka(this, (byte) 22));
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
        pm.r(this.showRunnable);
        if (this.loaded && !this.ads.isEmpty()) {
            if (this.first) {
                i = this.start_delay;
            } else {
                i = this.between_delay;
            }
            pm.i3(this.showRunnable, Math.max(0L, (i * 1000) - (System.currentTimeMillis() - this.lastTime)));
        }
    }

    public void show() {
        if (this.ads.isEmpty()) {
            return;
        }
        final cwc cwcVar = this.ads.get(0);
        final long currentTimeMillis = System.currentTimeMillis() - this.currentBulletinPassedTime;
        this.bulletinShowTime = currentTimeMillis;
        c41 c41Var = this.bulletin;
        if (c41Var != null) {
            c41Var.b();
            this.bulletin = null;
        }
        Context X = this.bulletinFactory.X();
        wue wueVar = this.bulletinFactory.c;
        AdLayout adLayout = new AdLayout(X, wueVar) {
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
        adLayout.titleTextView.k(cwcVar.title);
        kpa kpaVar = adLayout.titleTextView;
        Context X2 = this.bulletinFactory.X();
        int i = ave.xi;
        kpaVar.i(new AdOptionsDrawable(X2, ave.u0(i, this.bulletinFactory.c)));
        adLayout.subtitleTextView.setText(cwcVar.message);
        mfc mfcVar = cwcVar.media;
        if (mfcVar != null) {
            TLRPC.Document document = mfcVar.document;
            if (document != null) {
                adLayout.imageView.h(0, 0L, tq5.c(cwcVar.media.document), tq5.d(le4.y(document.thumbs, 48, false, null, false), cwcVar.media.document), null, "48_48", "48_48", null);
            } else {
                TLRPC.Photo photo = mfcVar.photo;
                if (photo != null) {
                    TLRPC.PhotoSize y = le4.y(photo.sizes, 48, true, null, true);
                    adLayout.imageView.h(0, 0L, tq5.j(y, cwcVar.media.photo), tq5.j(le4.y(cwcVar.media.photo.sizes, 48, true, y, false), cwcVar.media.photo), null, "48_48", "48_48", null);
                }
            }
        } else {
            TLRPC.Photo photo2 = cwcVar.photo;
            if (photo2 != null) {
                TLRPC.PhotoSize y2 = le4.y(photo2.sizes, 48, true, null, true);
                adLayout.imageView.h(0, 0L, tq5.j(y2, cwcVar.photo), tq5.j(le4.y(cwcVar.photo.sizes, 48, true, y2, false), cwcVar.photo), null, "48_48", "48_48", null);
            } else {
                adLayout.hideImage();
            }
        }
        final CloseDrawable closeDrawable = new CloseDrawable(adLayout.buttonView, cwcVar.min_display_duration, cwcVar.max_display_duration, this.currentBulletinPassedTime);
        closeDrawable.setColor(ave.u0(i, this.bulletinFactory.c));
        adLayout.buttonView.setImageDrawable(closeDrawable);
        adLayout.buttonView.setOnClickListener(new kpe(this, closeDrawable, (byte) 14));
        final c41 b = this.bulletinFactory.b(adLayout, cwcVar.max_display_duration * 1000);
        this.bulletin = b;
        b.v = false;
        b.i(false);
        final w7b w7bVar = new w7b(this, b, cwcVar, (byte) 28);
        final long[] jArr = new long[1];
        final long[] jArr2 = new long[1];
        final boolean[] zArr = new boolean[1];
        yjf yjfVar = new yjf() {
            @Override
            public final void a(Object obj) {
                VideoAds.this.lambda$show$4(b, zArr, closeDrawable, jArr2, w7bVar, jArr, currentTimeMillis, cwcVar, (Boolean) obj);
            }
        };
        pm.i3(w7bVar, cwcVar.min_display_duration * 1000);
        c41 c41Var2 = this.bulletin;
        c41Var2.s = false;
        c41Var2.w = new w7b(this, b, new boolean[1], (byte) 29);
        adLayout.titleTextView.setRightDrawableOnClick(new lb5(this, b, cwcVar, X, wueVar, adLayout, yjfVar, (byte) 1));
        c41 c41Var3 = this.bulletin;
        kpe kpeVar = new kpe(this, cwcVar, (byte) 13);
        h31 h31Var = c41Var3.e;
        if (h31Var != null) {
            h31Var.setOnClickListener(kpeVar);
        }
        this.bulletin.j();
        logSponsoredShown(cwcVar);
    }

    public void showPremium() {
        gq8 gq8Var = this.premiumSheet;
        if (gq8Var != null) {
            gq8Var.dismiss();
            this.premiumSheet = null;
        }
        gq8 gq8Var2 = new gq8(new e() {
            {
                VideoAds.this = this;
            }

            @Override
            public Context getContext() {
                return pm.X(LaunchActivity.N1);
            }

            @Override
            public int getCurrentAccount() {
                return VideoAds.this.currentAccount;
            }

            @Override
            public Activity getParentActivity() {
                Activity X = pm.X(org.telegram.messenger.a.b);
                if (X == null) {
                    return LaunchActivity.N1;
                }
                return X;
            }
        }, 3, true);
        this.premiumSheet = gq8Var2;
        gq8Var2.n(new nif(this, gq8Var2, (byte) 10));
        gq8Var2.show();
        checkPopupShownCallback();
    }

    public boolean isPopupShown() {
        wx5 wx5Var = this.currentMenu;
        if (wx5Var == null || !wx5Var.G()) {
            gq8 gq8Var = this.premiumSheet;
            if (gq8Var != null && !gq8Var.L) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void logSponsoredClicked(cwc cwcVar) {
        if (cwcVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.random_id = cwcVar.random_id;
        tLMethod.media = false;
        tLMethod.fullscreen = false;
        boolean z = n21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, null);
    }

    public void logSponsoredShown(cwc cwcVar) {
        if (cwcVar == null) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.random_id = cwcVar.random_id;
        boolean z = n21.a;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, null);
    }

    public void setPauseOnPopupCallback(Runnable runnable) {
        this.onPopupCallback = runnable;
    }

    public void setWaitingPaused(boolean z) {
        if (this.waitingPaused != z) {
            this.waitingPaused = z;
            pm.r(this.showRunnable);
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
        wx5 wx5Var = this.currentMenu;
        if (wx5Var != null) {
            wx5Var.v();
            this.currentMenu = null;
        }
        this.bulletin = null;
        if (this.loading) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.requestId, true);
            this.requestId = 0;
            this.loading = false;
        }
        pm.r(this.showRunnable);
        setWaitingPaused(true);
    }

    public static class AdLayout extends y21 {
        public final ImageView buttonView;
        public final wf0 imageView;
        private final LinearLayout linearLayout;
        public final aa6 subtitleTextView;
        public final kpa titleTextView;

        public AdLayout(Context context, wue wueVar) {
            super(context, wueVar);
            setBackground(getThemedColor(ave.oj));
            wf0 wf0Var = new wf0(context);
            this.imageView = wf0Var;
            wf0Var.setRoundRadius(pm.M(48.0f));
            addView(wf0Var, g2i.i(36.0f, 36.0f, 8388627, 9.0f, 0.0f, 0.0f, 0.0f));
            int i = ave.qj;
            getThemedColor(i);
            int i2 = ave.pj;
            getThemedColor(i2);
            LinearLayout linearLayout = new LinearLayout(context);
            this.linearLayout = linearLayout;
            linearLayout.setOrientation(1);
            addView(linearLayout, g2i.i(-2.0f, -2.0f, 8388627, 52.0f, 8.0f, 54.0f, 8.0f));
            kpa kpaVar = new kpa(context);
            this.titleTextView = kpaVar;
            kpaVar.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            bwe.W(kpaVar, i, wueVar);
            kpaVar.setTextSize(14);
            kpaVar.setTypeface(pm.o());
            linearLayout.addView(kpaVar);
            aa6 aa6Var = new aa6(context, null);
            this.subtitleTextView = aa6Var;
            aa6Var.setPadding(pm.M(4.0f), 0, pm.M(4.0f), 0);
            bwe.X(aa6Var, i, wueVar);
            bwe.G(aa6Var, i2, wueVar);
            aa6Var.setTypeface(Typeface.SANS_SERIF);
            aa6Var.setTextSize(1, 13.0f);
            linearLayout.addView(aa6Var);
            ImageView imageView = new ImageView(context);
            this.buttonView = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i3 = ave.xi;
            rq9 d0 = ave.d0(ave.q1(0.15f, getThemedColor(i3)), 7, -1);
            xve K = bwe.K(0.15f, i3);
            imageView.setBackground(d0);
            bwe.j(imageView, d0, null, K, wueVar);
            addView(imageView, g2i.i(32.0f, 32.0f, 8388629, 0.0f, 0.0f, 11.0f, 0.0f));
        }

        @Override
        public CharSequence getAccessibilityText() {
            return ((Object) this.titleTextView.getText()) + ".\n" + ((Object) this.subtitleTextView.getText());
        }

        public void hideImage() {
            this.imageView.setVisibility(8);
            this.linearLayout.setLayoutParams(g2i.i(-2.0f, -2.0f, 8388627, 10.0f, 8.0f, 54.0f, 8.0f));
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
        public final ore text = new ore(rf6.M0(2131744676, null), 11.0f, pm.o());
        private float alpha = 1.0f;

        public AdOptionsDrawable(Context context, int i) {
            this.color = i;
            Drawable e = c50.e(context, 2131231253);
            this.icon = e;
            e.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }

        @Override
        public void draw(Canvas canvas) {
            RectF rectF = pm.P;
            rectF.set(getBounds());
            rectF.left += pm.M(4.0f);
            this.backgroundPaint.setColor(ave.q1(this.alpha * 0.2f, this.color));
            canvas.drawRoundRect(rectF, rectF.height(), rectF.height(), this.backgroundPaint);
            this.text.c(rectF.left + pm.M(5.0f), rectF.centerY(), this.alpha, this.color, canvas);
            this.icon.setBounds(getBounds().right - pm.M(12.99f), getBounds().centerY() - pm.M(5.665f), getBounds().right - pm.M(1.66f), pm.M(5.665f) + getBounds().centerY());
            this.icon.setAlpha((int) (this.alpha * 255.0f));
            this.icon.draw(canvas);
        }

        @Override
        public int getIntrinsicHeight() {
            return pm.M(16.0f);
        }

        @Override
        public int getIntrinsicWidth() {
            return (int) (this.text.j() + pm.M(4.0f) + pm.M(18.0f));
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
