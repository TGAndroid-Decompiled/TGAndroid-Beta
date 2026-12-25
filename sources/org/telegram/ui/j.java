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
public final class j extends FrameLayout implements e5c {
    public final i a;
    public final bld b;
    public ay c;
    public ay d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;
    public boolean s;
    public TL_iv.pageBlockEmbed w;
    public final dz x;
    public final o y;

    public j(o oVar, Activity activity, dz dzVar) {
        super(activity);
        this.y = oVar;
        this.x = dzVar;
        setWillNotDraw(false);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            bld bldVar = new bld(activity, false, new pw(this));
            this.b = bldVar;
            addView(bldVar);
            oVar.R.add(this);
            i iVar = new i(this, activity);
            this.a = iVar;
            iVar.getSettings().setJavaScriptEnabled(true);
            iVar.getSettings().setDomStorageEnabled(true);
            iVar.getSettings().setAllowContentAccess(true);
            iVar.getSettings().setMediaPlaybackRequiresUserGesture(false);
            iVar.addJavascriptInterface(new ArticleViewer$BlockEmbedCell$TelegramWebviewProxy(this), "TelegramWebviewProxy");
            iVar.getSettings().setMixedContentMode(0);
            CookieManager.getInstance().setAcceptThirdPartyCookies(iVar, true);
            iVar.setWebChromeClient(new qw(this, (byte) 0));
            iVar.setWebViewClient(new rw(this, (byte) 0));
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
                rk4.g(e, true);
            }
        }
        this.w = null;
        bld bldVar = this.b;
        if (bldVar != null) {
            bldVar.b();
        }
    }

    @Override
    public final void g(ArrayList arrayList) {
        ay ayVar = this.c;
        if (ayVar != null) {
            arrayList.add(ayVar);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            arrayList.add(ayVar2);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.k(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.y.Z) {
            this.w = null;
        }
        ay ayVar = this.c;
        if (ayVar != null) {
            ayVar.h(this);
        }
        ay ayVar2 = this.d;
        if (ayVar2 != null) {
            ayVar2.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.w != null) {
            ay ayVar = this.c;
            o oVar = this.y;
            int i = 0;
            if (ayVar != null) {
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
        StringBuilder sb = new StringBuilder(uo6.M0(2131754863, null));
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
        bld bldVar = this.b;
        if (bldVar != null && bldVar.getParent() == this) {
            int i6 = this.n;
            bldVar.layout(i6, 0, bldVar.getMeasuredWidth() + i6, bldVar.getMeasuredHeight());
        }
    }

    @Override
    public final void onMeasure(int r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.j.onMeasure(int, int):void");
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ay ayVar = this.c;
        int i = this.e;
        int i2 = this.f;
        o oVar = this.y;
        if (!o.i(oVar, this.x, motionEvent, this, ayVar, i, i2)) {
            if (!o.i(oVar, this.x, motionEvent, this, this.d, this.e, this.f + this.h) && !super.onTouchEvent(motionEvent)) {
                return false;
            }
            return true;
        }
        return true;
    }
}
