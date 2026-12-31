package org.telegram.ui;

import android.app.Activity;
import android.graphics.Canvas;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.webkit.CookieManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
public final class h extends FrameLayout implements zse {
    public final g a;
    public final n7g b;
    public gx c;
    public gx d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public pkc w;
    public final iy x;
    public final l y;

    public h(l lVar, Activity activity, iy iyVar) {
        super(activity);
        this.y = lVar;
        this.x = iyVar;
        setWillNotDraw(false);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n7g n7gVar = new n7g(activity, false, new yv(this));
            this.b = n7gVar;
            addView(n7gVar);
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
            gVar.setWebChromeClient(new zv(this, (byte) 0));
            gVar.setWebViewClient(new aw(this, (byte) 0));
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
                qe4.g(e, true);
            }
        }
        this.w = null;
        n7g n7gVar = this.b;
        if (n7gVar != null) {
            n7gVar.b();
        }
    }

    @Override
    public final void f(ArrayList arrayList) {
        gx gxVar = this.c;
        if (gxVar != null) {
            arrayList.add(gxVar);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            arrayList.add(gxVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.k(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.y.Z) {
            this.w = null;
        }
        gx gxVar = this.c;
        if (gxVar != null) {
            gxVar.h(this);
        }
        gx gxVar2 = this.d;
        if (gxVar2 != null) {
            gxVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.w != null) {
            gx gxVar = this.c;
            l lVar = this.y;
            int i = 0;
            if (gxVar != null) {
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
        StringBuilder sb = new StringBuilder(rf6.M0(2131754863, null));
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
        n7g n7gVar = this.b;
        if (n7gVar != null && n7gVar.getParent() == this) {
            int i6 = this.n;
            n7gVar.layout(i6, 0, n7gVar.getMeasuredWidth() + i6, n7gVar.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.h.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        gx gxVar = this.c;
        int i = this.e;
        int i2 = this.f;
        l lVar = this.y;
        if (!l.i(lVar, this.x, motionEvent, this, gxVar, i, i2)) {
            if (!l.i(lVar, this.x, motionEvent, this, this.d, this.e, this.f + this.h) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
