package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
public class zab extends FrameLayout implements uv7 {
    public final uaa H;
    public boolean I;
    public int J;
    public int K;
    public ValueAnimator L;
    public float M;
    public boolean N;
    public final oje a;
    public final cg0 b;
    public final RadialProgressView c;
    public final vxa d;
    public final kd6 e;
    public final v61 f;
    public boolean h;
    public final wie n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public zab(Context context, View view, int i, wie wieVar) {
        super(context);
        this.x = b6f.w0;
        this.H = new uaa(this, (byte) 8);
        this.K = aje.W6;
        this.n = wieVar;
        this.s = view;
        this.r = i;
        oje ojeVar = new oje((byte) 21, context, this);
        this.a = ojeVar;
        ojeVar.setOrientation(1);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.setOnClickListener(new dja(this, (byte) 16));
        vxa vxaVar = new vxa(context);
        this.d = vxaVar;
        vxaVar.setTypeface(nm.o());
        int i2 = aje.A6;
        vxaVar.setTag(Integer.valueOf(i2));
        cke.X(vxaVar, i2, wieVar);
        vxaVar.setTextSize(1, 20.0f);
        vxaVar.setGravity(17);
        kd6 kd6Var = new kd6(context, null);
        this.e = kd6Var;
        int i3 = aje.s6;
        kd6Var.setTag(Integer.valueOf(i3));
        cke.X(kd6Var, i3, wieVar);
        cke.G(kd6Var, aje.D6, wieVar);
        kd6Var.setTextSize(1, 14.0f);
        kd6Var.setGravity(17);
        v61 h = emb.h(24, wieVar, context, true);
        this.f = h;
        h.setVisibility(8);
        ojeVar.addView(cg0Var, nqh.r(117, 117, 1));
        ojeVar.addView(vxaVar, nqh.t(-2, -2, 1, 0, 12, 0, 0));
        ojeVar.addView(kd6Var, nqh.t(-2, -2, 1, 0, 8, 0, 0));
        ojeVar.addView(h, nqh.t(-1, 48, 1, 28, 16, 28, 0));
        addView(ojeVar, nqh.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, wieVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, nqh.e(-2, -2, 17));
        }
    }

    public void a() {
        invalidate();
    }

    public final void b(int i, boolean z) {
        if (this.w != i) {
            int i2 = 0;
            if (getVisibility() != 0) {
                z = false;
            }
            this.w = i;
            int i3 = -(i >> 1);
            if (i > 0) {
                i2 = nm.M(20.0f);
            }
            float f = i3 + i2;
            RadialProgressView radialProgressView = this.c;
            oje ojeVar = this.a;
            if (z) {
                ViewPropertyAnimator translationY = ojeVar.animate().translationY(f);
                h63 h63Var = h63.f;
                translationY.setInterpolator(h63Var).setDuration(250L);
                if (radialProgressView != null) {
                    radialProgressView.animate().translationY(f).setInterpolator(h63Var).setDuration(250L);
                    return;
                }
                return;
            }
            ojeVar.setTranslationY(f);
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(f);
            }
        }
    }

    public final void c() {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        int i;
        String str;
        int i2 = this.r;
        cg0 cg0Var = this.b;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                TLRPC.Document document = null;
                int i3 = this.x;
                if (i2 == 16) {
                    tL_messages_stickerSet = null;
                    document = sy6.e0(i3).W("👍");
                } else {
                    TLRPC.TL_messages_stickerSet r0 = sy6.e0(i3).r0("tg_placeholders_android");
                    if (r0 == null) {
                        r0 = sy6.e0(i3).p0("tg_placeholders_android");
                    }
                    if (r0 != null && (i = this.r) >= 0 && i < r0.documents.size()) {
                        document = r0.documents.get(this.r);
                    }
                    tL_messages_stickerSet = r0;
                }
                if (!crh.e(3)) {
                    str = "130_130_firstframe";
                } else {
                    str = "130_130";
                }
                if (document != null) {
                    lob d = at3.d(document.thumbs, this.K, 0.2f, false);
                    if (d != null) {
                        d.d = 512;
                        d.e = 512;
                    }
                    cg0Var.o(yt5.b(document), str, "tgs", d, tL_messages_stickerSet);
                    int i4 = this.r;
                    if (i4 != 9 && i4 != 0) {
                        cg0Var.getImageReceiver().L(2);
                        return;
                    } else {
                        cg0Var.getImageReceiver().L(1);
                        return;
                    }
                }
                sy6 e0 = sy6.e0(i3);
                if (tL_messages_stickerSet != null) {
                    z = false;
                }
                e0.f1("tg_placeholders_android", false, z);
                cg0Var.getImageReceiver().f();
                return;
            }
        }
        cg0Var.setImageDrawable(new pa9(2131624332, nm.M(130.0f), nm.M(130.0f)));
    }

    public final void d(int i, boolean z) {
        boolean z2;
        float f;
        float f2;
        if (i == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.N != z2) {
            this.N = z2;
            setEnabled(z2);
            ValueAnimator valueAnimator = this.L;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.L = null;
            }
            if (!z) {
                if (z2) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                this.M = f2;
                a();
            } else {
                float f3 = this.M;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
                this.L = ofFloat;
                ofFloat.setDuration(480L);
                this.L.setInterpolator(h63.h);
                this.L.addUpdateListener(new k6a(this, (byte) 25));
                this.L.start();
            }
        }
        int visibility = getVisibility();
        cg0 cg0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        oje ojeVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                ojeVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                ojeVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new yab(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                cg0Var.getImageReceiver().u0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.J = 0;
        ojeVar.setAlpha(0.0f);
        ojeVar.setScaleX(0.8f);
        ojeVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new yab(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        cg0Var.getImageReceiver().v0();
        cg0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                oje ojeVar = this.a;
                if (z2) {
                    if (z) {
                        ojeVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.H.run();
                        return;
                    }
                    ojeVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new yab(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().u0(false);
                } else if (z) {
                    ojeVar.animate().cancel();
                    ojeVar.setAlpha(0.0f);
                    ojeVar.setScaleX(0.8f);
                    ojeVar.setScaleY(0.8f);
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.setAlpha(1.0f);
                        view.setVisibility(0);
                        return;
                    }
                    radialProgressView.setAlpha(1.0f);
                    radialProgressView.setScaleX(1.0f);
                    radialProgressView.setScaleY(1.0f);
                } else {
                    ojeVar.animate().cancel();
                    ojeVar.setAlpha(1.0f);
                    ojeVar.setScaleX(1.0f);
                    ojeVar.setScaleY(1.0f);
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.setVisibility(8);
                        return;
                    }
                    radialProgressView.setAlpha(0.0f);
                    radialProgressView.setScaleX(0.5f);
                    radialProgressView.setScaleY(0.5f);
                }
            }
        }
    }

    public float getVisibilityFactor() {
        return this.M;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            c();
        }
        yv7.f(this.x).b(this, yv7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.x).n(this, yv7.A0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.I || this.y) && (i5 = this.J) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.J - getMeasuredHeight()) / 2.0f;
            oje ojeVar = this.a;
            ojeVar.setTranslationY(ojeVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                ojeVar.animate().translationY(0.0f).setInterpolator(h63.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(h63.f).setDuration(250L);
                }
            }
        }
        this.J = getMeasuredHeight();
    }

    public void setAnimateLayoutChange(boolean z) {
        this.I = z;
    }

    public void setPreventMoving(boolean z) {
        this.y = z;
        if (!z) {
            this.a.setTranslationY(0.0f);
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(0.0f);
            }
        }
    }

    public void setStickerType(int i) {
        if (this.r != i) {
            this.r = i;
            c();
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        int i = 0;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (Character.isWhitespace(charSequence.charAt(i2))) {
                i++;
            }
        }
        if (i > 4 && charSequence.length() > 20) {
            int length = charSequence.length() >> 1;
            int i3 = 0;
            int i4 = -1;
            for (int i5 = 0; i5 < charSequence.length(); i5++) {
                if (Character.isWhitespace(charSequence.charAt(i5))) {
                    int abs = Math.abs(length - i5);
                    if (i4 == -1 || abs < i3) {
                        i4 = i5;
                        i3 = abs;
                    }
                }
            }
            if (i4 > 0) {
                charSequence = ((Object) charSequence.subSequence(0, i4)) + "\n" + ((Object) charSequence.subSequence(i4 + 1, charSequence.length()));
            }
        }
        this.e.setText(charSequence);
    }

    @Override
    public void setVisibility(int i) {
        d(i, true);
    }

    public zab(Context context) {
        this(context, null, 1, null);
    }
}
