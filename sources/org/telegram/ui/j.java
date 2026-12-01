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
public final class j extends FrameLayout implements arb {
    public final i a;
    public final w3d b;
    public aw c;
    public aw d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public TL_iv.pageBlockEmbed w;
    public final cx x;
    public final o y;

    public j(o oVar, Activity activity, cx cxVar) {
        super(activity);
        this.y = oVar;
        this.x = cxVar;
        setWillNotDraw(false);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            w3d w3dVar = new w3d(activity, false, new pu(this));
            this.b = w3dVar;
            addView(w3dVar);
            oVar.O.add(this);
            i iVar = new i(this, activity);
            this.a = iVar;
            iVar.getSettings().setJavaScriptEnabled(true);
            iVar.getSettings().setDomStorageEnabled(true);
            iVar.getSettings().setAllowContentAccess(true);
            iVar.getSettings().setMediaPlaybackRequiresUserGesture(false);
            iVar.addJavascriptInterface(new ArticleViewer$BlockEmbedCell$TelegramWebviewProxy(this), "TelegramWebviewProxy");
            iVar.getSettings().setMixedContentMode(0);
            CookieManager.getInstance().setAcceptThirdPartyCookies(iVar, true);
            iVar.setWebChromeClient(new qu(this, (byte) 0));
            iVar.setWebViewClient(new ru(this, (byte) 0));
            addView(iVar);
            return;
        }
        this.b = null;
        this.a = null;
    }

    public final void a(boolean z) {
        i iVar = this.a;
        if (iVar != null) {
            try {
                iVar.stopLoading();
                iVar.loadUrl("about:blank");
                if (z) {
                    iVar.destroy();
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        this.w = null;
        w3d w3dVar = this.b;
        if (w3dVar != null) {
            w3dVar.b();
        }
    }

    @Override
    public final void k(ArrayList arrayList) {
        aw awVar = this.c;
        if (awVar != null) {
            arrayList.add(awVar);
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            arrayList.add(awVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.c;
        if (awVar != null) {
            awVar.k(this);
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            awVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.y.W) {
            this.w = null;
        }
        aw awVar = this.c;
        if (awVar != null) {
            awVar.h(this);
        }
        aw awVar2 = this.d;
        if (awVar2 != null) {
            awVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.w != null) {
            aw awVar = this.c;
            o oVar = this.y;
            int i = 0;
            if (awVar != null) {
                canvas.save();
                canvas.translate(this.e, this.f);
                o.s(oVar, canvas, this, 0);
                this.c.d(canvas, this);
                canvas.restore();
                i = 1;
            }
            if (this.d != null) {
                canvas.save();
                canvas.translate(this.e, this.f + this.h);
                o.s(oVar, canvas, this, i);
                this.d.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        StringBuilder sb = new StringBuilder(ue6.M0(2131754863, null));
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
        i iVar = this.a;
        if (iVar != null) {
            int i5 = this.n;
            iVar.layout(i5, 0, iVar.getMeasuredWidth() + i5, iVar.getMeasuredHeight());
        }
        w3d w3dVar = this.b;
        if (w3dVar != null && w3dVar.getParent() == this) {
            int i6 = this.n;
            w3dVar.layout(i6, 0, w3dVar.getMeasuredWidth() + i6, w3dVar.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.j.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        aw awVar = this.c;
        int i = this.e;
        int i2 = this.f;
        o oVar = this.y;
        if (!o.i(oVar, this.x, motionEvent, this, awVar, i, i2)) {
            if (!o.i(oVar, this.x, motionEvent, this, this.d, this.e, this.f + this.h) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
