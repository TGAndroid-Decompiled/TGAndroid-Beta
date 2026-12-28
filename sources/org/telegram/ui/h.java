package org.telegram.ui;

import android.app.Activity;
import android.graphics.Canvas;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.webkit.CookieManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class h extends FrameLayout implements bhe {
    public final g a;
    public final awf b;
    public kx c;
    public kx d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public TL_iv.pageBlockEmbed w;
    public final my x;
    public final l y;

    public h(l lVar, Activity activity, my myVar) {
        super(activity);
        this.y = lVar;
        this.x = myVar;
        setWillNotDraw(false);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            awf awfVar = new awf(activity, false, new zv(this));
            this.b = awfVar;
            addView(awfVar);
            lVar.R.add(this);
            g gVar = new g(this, activity);
            this.a = gVar;
            gVar.getSettings().setJavaScriptEnabled(true);
            gVar.getSettings().setDomStorageEnabled(true);
            gVar.getSettings().setAllowContentAccess(true);
            gVar.getSettings().setMediaPlaybackRequiresUserGesture(false);
            gVar.addJavascriptInterface(new ArticleViewer$BlockEmbedCell$TelegramWebviewProxy(this), "TelegramWebviewProxy");
            gVar.getSettings().setMixedContentMode(0);
            CookieManager.getInstance().setAcceptThirdPartyCookies(gVar, true);
            gVar.setWebChromeClient(new aw(this, (byte) 0));
            gVar.setWebViewClient(new bw(this, (byte) 0));
            addView(gVar);
            return;
        }
        this.b = null;
        this.a = null;
    }

    public final void a(boolean z) {
        g gVar = this.a;
        if (gVar != null) {
            try {
                gVar.stopLoading();
                gVar.loadUrl("about:blank");
                if (z) {
                    gVar.destroy();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
        this.w = null;
        awf awfVar = this.b;
        if (awfVar != null) {
            awfVar.b();
        }
    }

    @Override
    public final void h(ArrayList arrayList) {
        kx kxVar = this.c;
        if (kxVar != null) {
            arrayList.add(kxVar);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            arrayList.add(kxVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.k(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.y.Z) {
            this.w = null;
        }
        kx kxVar = this.c;
        if (kxVar != null) {
            kxVar.h(this);
        }
        kx kxVar2 = this.d;
        if (kxVar2 != null) {
            kxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.w != null) {
            kx kxVar = this.c;
            l lVar = this.y;
            int i = 0;
            if (kxVar != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                l.s(lVar, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.e, this.f + this.h);
                l.s(lVar, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ki6.M0(2131754863, null));
        if (this.c != null) {
            sb.append(", ");
            sb.append(this.c.d.getText());
        }
        if (this.d != null) {
            sb.append(", ");
            sb.append(this.d.d.getText());
        }
        accessibilityNodeInfo.setText(sb);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        g gVar = this.a;
        if (gVar != null) {
            int i5 = this.n;
            gVar.layout(i5, 0, gVar.getMeasuredWidth() + i5, gVar.getMeasuredHeight());
        }
        awf awfVar = this.b;
        if (awfVar != null && awfVar.getParent() == this) {
            int i6 = this.n;
            awfVar.layout(i6, 0, awfVar.getMeasuredWidth() + i6, awfVar.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.h.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kx kxVar = this.c;
        int i = this.e;
        int i2 = this.f;
        l lVar = this.y;
        if (!l.i(lVar, this.x, motionEvent, this, kxVar, i, i2)) {
            if (!l.i(lVar, this.x, motionEvent, this, this.d, this.e, this.f + this.h) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
