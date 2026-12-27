package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class zia extends View {
    public Drawable H;
    public float I;
    public boolean J;
    public ValueAnimator K;
    public yia L;
    public l24 M;
    public boolean N;
    public boolean O;
    public float P;
    public float Q;
    public int R;
    public boolean S;
    public float T;
    public float U;
    public float V;
    public final ff2 W;
    public boolean a;
    public final pja a0;
    public boolean b;
    public int c;
    public TLRPC.Document d;
    public ao e;
    public ImageReceiver f;
    public final ImageReceiver h;
    public ImageReceiver n;
    public boolean r;
    public TL_stars.TL_starGiftUnique s;
    public Integer w;
    public jm9 x;
    public boolean y;

    public zia(pja pjaVar, Context context) {
        super(context);
        this.a0 = pjaVar;
        this.a = false;
        this.b = false;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        this.V = 1.0f;
        this.W = new ff2(this, (byte) 2);
        imageReceiver.y = true;
        setFocusable(true);
    }

    public final void a(sia siaVar) {
        if (this.f == null) {
            ImageReceiver imageReceiver = new ImageReceiver(siaVar);
            this.f = imageReceiver;
            imageReceiver.l0(7);
            if (this.J) {
                this.f.H();
            }
            this.f.V0 = true;
        }
    }

    public final void b() {
        Paint paint;
        yia yiaVar = this.L;
        if (yiaVar == null) {
            Context context = getContext();
            int i = b29.P;
            this.L = new yia(this, context);
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.M(16.66f), 1073741824);
            this.L.measure(makeMeasureSpec, makeMeasureSpec);
            yia yiaVar2 = this.L;
            yiaVar2.layout(0, 0, yiaVar2.getMeasuredWidth(), this.L.getMeasuredHeight());
            return;
        }
        yiaVar.h = false;
        yiaVar.n = -1;
        if (yiaVar.a == 2 && (paint = yiaVar.y) != null) {
            paint.setColor(ord.v0(null, ord.U6, false));
        }
    }

    public final void c(TLRPC.Document document, sia siaVar) {
        String str;
        this.d = document;
        a(siaVar);
        j0c f = bw3.f(document, ord.g6, 0.2f, null);
        int i = this.a0.d0;
        ImageReceiver imageReceiver = this.f;
        if (i == 6) {
            oz5 b = oz5.b(document);
            if (!il6.e(16388)) {
                str = "34_34_firstframe";
            } else {
                str = "34_34";
            }
            imageReceiver.Y(b, str, null, null, f, document.size, null, document, 0);
        } else {
            imageReceiver.Y(oz5.b(document), "100_100_firstframe", null, null, f, 0L, "tgs", document, 0);
        }
        this.S = true;
        this.e = null;
    }

    public final void d(boolean z, boolean z2) {
        float f;
        if (this.N != z) {
            this.N = z;
            if (!z2) {
                float f2 = 0.0f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                this.T = f;
                if (z) {
                    f2 = 1.0f;
                }
                this.U = f2;
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        if (!this.N && z && z2 && this.a0.d0 != 14) {
            this.O = true;
            this.U = 1.0f;
            this.T = 1.0f;
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.K.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.P, 1.6f, 0.7f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new wia(this, (byte) 1));
            this.K.addListener(new xia(this, (byte) 2));
            this.K.setInterpolator(new LinearInterpolator());
            this.K.setDuration(200L);
            this.K.start();
            return;
        }
        this.O = false;
        d(z, z2);
    }

    public final void f() {
        if (this.N && this.a0.d0 != 14) {
            ValueAnimator valueAnimator = this.K;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.K.cancel();
            }
            this.P = 1.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new wia(this, (byte) 2));
            this.K.addListener(new xia(this, (byte) 1));
            w50.p(5.0f, this.K);
            this.K.setDuration(350L);
            this.K.start();
            d(false, true);
        }
    }

    public float getAnimatedScale() {
        return this.V;
    }

    @Override
    public final void invalidate() {
        if (!tu5.b && getParent() != null) {
            ((View) getParent()).invalidate();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.J) {
            return;
        }
        this.J = true;
        Drawable drawable = this.H;
        if (drawable instanceof pn) {
            ((pn) drawable).a(this.W);
        }
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.o0((View) getParent());
            this.f.H();
        }
        this.h.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.J) {
            return;
        }
        this.J = false;
        Drawable drawable = this.H;
        if (drawable instanceof pn) {
            ((pn) drawable).n(this.W);
            gn gnVar = ((pn) this.H).k;
            if (gnVar != null) {
                gnVar.Q(false);
            }
        }
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.J();
            this.f.Q(false);
        }
        this.h.J();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        ao aoVar;
        String str;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        String str2 = null;
        if (this.a) {
            str2 = qo6.M0(2131745852, null);
        } else {
            jm9 jm9Var = this.x;
            if (jm9Var != null && (str = jm9Var.f) != null) {
                str2 = str;
            } else {
                TLRPC.Document document = this.d;
                if (document == null && (aoVar = this.e) != null && (document = aoVar.document) == null) {
                    document = pn.e(this.a0.c0, aoVar.getDocumentId());
                }
                if (document != null) {
                    str2 = vh7.W(document, null, null);
                }
            }
        }
        if (str2 != null) {
            accessibilityNodeInfo.setContentDescription(str2);
        }
        accessibilityNodeInfo.setSelected(this.N);
        accessibilityNodeInfo.setClickable(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824));
    }

    public void setAnimatedScale(float f) {
        this.V = f;
    }

    public void setDrawable(Drawable drawable) {
        Drawable drawable2 = this.H;
        if (drawable2 != drawable) {
            boolean z = this.J;
            ff2 ff2Var = this.W;
            if (z && drawable2 != null && (drawable2 instanceof pn)) {
                ((pn) drawable2).n(ff2Var);
            }
            this.H = drawable;
            if (this.J && (drawable instanceof pn)) {
                ((pn) drawable).a(ff2Var);
            }
        }
    }

    public void setEmojicon(String str) {
        if (TextUtils.isEmpty(str)) {
            this.M = null;
        } else {
            this.M = p24.g(str);
        }
    }

    @Override
    public void setPressed(boolean z) {
        ValueAnimator valueAnimator;
        if (isPressed() != z) {
            super.setPressed(z);
            invalidate();
            if (z && (valueAnimator = this.K) != null) {
                valueAnimator.removeAllListeners();
                this.K.cancel();
            }
            if (!z) {
                float f = this.P;
                if (f != 0.0f && this.a0.d0 != 14) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.K = ofFloat;
                    ofFloat.addUpdateListener(new wia(this, (byte) 0));
                    this.K.addListener(new xia(this, (byte) 0));
                    w50.p(5.0f, this.K);
                    this.K.setDuration(350L);
                    this.K.start();
                }
            }
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (tu5.b) {
            return;
        }
        super.invalidate(i, i2, i3, i4);
    }
}
