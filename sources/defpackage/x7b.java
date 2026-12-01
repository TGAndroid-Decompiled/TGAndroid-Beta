package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public class x7b extends FrameLayout implements jr7, vb9 {
    public static final AccelerateInterpolator O = new AccelerateInterpolator(0.5f);
    public boolean E;
    public final int F;
    public final boolean G;
    public boolean H;
    public final float I;
    public boolean J;
    public final ImageView K;
    public int L;
    public boolean M;
    public final ysb N;
    public final w7b a;
    public final sp8 b;
    public TLRPC.Document c;
    public gca d;
    public Object e;
    public String f;
    public final TextView h;
    public float n;
    public boolean r;
    public long s;
    public boolean w;
    public float x;
    public long y;

    public x7b(ysb ysbVar, Context context, boolean z) {
        super(context);
        this.n = 1.0f;
        this.F = bgc.t0;
        this.I = 1.0f;
        this.N = ysbVar;
        this.G = z;
        w7b w7bVar = new w7b(this, ysbVar);
        this.a = w7bVar;
        w7bVar.S0 = true;
        w7bVar.A1 = true;
        w7bVar.m0(1);
        TextView textView = new TextView(context);
        this.h = textView;
        textView.setTextSize(1, 16.0f);
        new Paint(1).setColor(ctb.w0(null, ctb.Fi, false));
        sp8 sp8Var = new sp8(1, null, context);
        this.b = sp8Var;
        sp8Var.setImageReceiver(w7bVar);
        sp8Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        sp8Var.setImageReceiver(w7bVar);
        addView(sp8Var, uxe.d(24, 24.0f, 81, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setImageResource(2131231972);
        imageView.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        int M = gl.M(12.0f);
        int i = ctb.q5;
        ShapeDrawable b0 = ctb.b0(M, ctb.v0(i, ysbVar));
        wtb M2 = aub.M(i);
        imageView.setBackground(b0);
        aub.j(imageView, b0, M2, null, ysbVar);
        imageView.setAlpha(0.0f);
        addView(imageView, uxe.e(-2, -2, 5));
        setFocusable(true);
    }

    public final void a(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.animate().alpha(0.0f).scaleX(0.4f).scaleY(0.4f).setDuration(200L).setInterpolator(q53.f).start();
        } else {
            imageView.setAlpha(0.0f);
        }
    }

    public final void b(android.graphics.Canvas r10, android.view.ViewGroup r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x7b.b(android.graphics.Canvas, android.view.ViewGroup):void");
    }

    public final void c(boolean z) {
        ImageView imageView = this.K;
        if (z) {
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.4f);
            imageView.setScaleY(0.4f);
            imageView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(q53.f).start();
            return;
        }
        imageView.setAlpha(1.0f);
        imageView.setScaleX(1.0f);
        imageView.setScaleY(1.0f);
    }

    public final void d(org.telegram.tgnet.TLRPC.Document r29, defpackage.gca r30, java.lang.Object r31, java.lang.String r32, boolean r33, boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x7b.d(org.telegram.tgnet.TLRPC$Document, gca, java.lang.Object, java.lang.String, boolean, boolean):void");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.i5) {
            e(true);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (!this.M) {
            b(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    public final void e(boolean z) {
        if (this.H) {
            this.J = true;
        } else {
            this.J = false;
        }
        sp8 sp8Var = this.b;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) sp8Var.getLayoutParams();
        int i = this.F;
        if (!bgc.h(i).p()) {
            int M = gl.M(24.0f);
            layoutParams.width = M;
            layoutParams.height = M;
            layoutParams.gravity = 81;
            layoutParams.rightMargin = 0;
            layoutParams.bottomMargin = gl.M(8.0f);
            sp8Var.setPadding(gl.M(4.0f), gl.M(4.0f), gl.M(4.0f), gl.M(4.0f));
        } else {
            int M2 = gl.M(16.0f);
            layoutParams.width = M2;
            layoutParams.height = M2;
            layoutParams.gravity = 85;
            layoutParams.bottomMargin = gl.M(8.0f);
            layoutParams.rightMargin = gl.M(8.0f);
            sp8Var.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
        }
        sp8Var.setLocked(!bgc.h(i).p());
        gl.U3(sp8Var, this.J, 0.9f, true, z);
        invalidate();
    }

    public String getEmoji() {
        return this.f;
    }

    public ImageReceiver getImageView() {
        return this.a;
    }

    public Object getParentObject() {
        return this.e;
    }

    public w77 getSendAnimationData() {
        w7b w7bVar = this.a;
        if (!w7bVar.E()) {
            return null;
        }
        ?? obj = new Object();
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        obj.a = w7bVar.r() + iArr[0];
        obj.b = w7bVar.s() + iArr[1];
        obj.c = w7bVar.N0;
        return obj;
    }

    public TLRPC.Document getSticker() {
        return this.c;
    }

    public gca getStickerPath() {
        gca gcaVar = this.d;
        if (gcaVar != null && gcaVar.c) {
            return gcaVar;
        }
        return null;
    }

    @Override
    public final void invalidate() {
        if (this.M && getParent() != null) {
            ((View) getParent()).invalidate();
        }
        this.h.invalidate();
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = this.M;
        w7b w7bVar = this.a;
        if (z) {
            w7bVar.K0 = true;
            w7bVar.p0((View) getParent());
        } else {
            w7bVar.p0(this);
        }
        w7bVar.I();
        nr7.f(this.F).b(this, nr7.i5);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
        nr7.f(this.F).n(this, nr7.i5);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String M0 = ve6.M0(2131753921, null);
        if (this.c != null) {
            int i = 0;
            while (true) {
                if (i >= this.c.attributes.size()) {
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.c.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                    String str = documentAttribute.alt;
                    if (str != null && str.length() > 0) {
                        String str2 = documentAttribute.alt;
                        TextView textView = this.h;
                        textView.setText(zw3.m(str2, textView.getPaint().getFontMetricsInt(), false, null, 0));
                        M0 = sw6.p(documentAttribute.alt, " ", M0, new StringBuilder());
                    }
                } else {
                    i++;
                }
            }
        }
        accessibilityNodeInfo.setContentDescription(M0);
        accessibilityNodeInfo.setEnabled(true);
    }

    public void setRecent(boolean z) {
        this.E = z;
    }

    public void setScaled(boolean z) {
        this.w = z;
        this.s = System.currentTimeMillis();
        invalidate();
    }

    public void setSticker(gca gcaVar) {
        boolean z;
        String str = gcaVar.b;
        if (str != null) {
            z = true;
        } else {
            z = false;
        }
        d(null, gcaVar, null, str, z, false);
    }
}
