package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgressView;
public class wcb extends FrameLayout implements nv7 {
    public final aua E;
    public boolean F;
    public int G;
    public int H;
    public ValueAnimator I;
    public float J;
    public boolean K;
    public final qyb a;
    public final mf0 b;
    public final RadialProgressView c;
    public final kza d;
    public final fd6 e;
    public final o61 f;
    public boolean h;
    public final yxb n;
    public int r;
    public final View s;
    public int w;
    public final int x;
    public boolean y;

    public wcb(Context context, View view, int i, yxb yxbVar) {
        super(context);
        this.x = dlc.t0;
        this.E = new aua(this, (byte) 4);
        this.H = cyb.W6;
        this.n = yxbVar;
        this.s = view;
        this.r = i;
        qyb qybVar = new qyb((byte) 19, context, this);
        this.a = qybVar;
        qybVar.setOrientation(1);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.setOnClickListener(new mra(this, (byte) 12));
        kza kzaVar = new kza(context);
        this.d = kzaVar;
        kzaVar.setTypeface(bm.o());
        int i2 = cyb.A6;
        kzaVar.setTag(Integer.valueOf(i2));
        ezb.X(kzaVar, i2, yxbVar);
        kzaVar.setTextSize(1, 20.0f);
        kzaVar.setGravity(17);
        fd6 fd6Var = new fd6(context, null);
        this.e = fd6Var;
        int i3 = cyb.s6;
        fd6Var.setTag(Integer.valueOf(i3));
        ezb.X(fd6Var, i3, yxbVar);
        ezb.G(fd6Var, cyb.D6, yxbVar);
        fd6Var.setTextSize(1, 14.0f);
        fd6Var.setGravity(17);
        o61 i4 = j4c.i(24, yxbVar, context, true);
        this.f = i4;
        i4.setVisibility(8);
        qybVar.addView(mf0Var, h3f.r(117, 117, 1));
        qybVar.addView(kzaVar, h3f.t(-2, -2, 1, 0, 12, 0, 0));
        qybVar.addView(fd6Var, h3f.t(-2, -2, 1, 0, 8, 0, 0));
        qybVar.addView(i4, h3f.t(-1, 48, 1, 28, 16, 28, 0));
        addView(qybVar, h3f.d(-2, -2.0f, 17, 46.0f, 0.0f, 46.0f, 30.0f));
        if (view == null) {
            RadialProgressView radialProgressView = new RadialProgressView(context, yxbVar);
            this.c = radialProgressView;
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleY(0.5f);
            radialProgressView.setScaleX(0.5f);
            addView(radialProgressView, h3f.e(-2, -2, 17));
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
                i2 = bm.M(20.0f);
            }
            float f = i3 + i2;
            RadialProgressView radialProgressView = this.c;
            qyb qybVar = this.a;
            if (z) {
                ViewPropertyAnimator translationY = qybVar.animate().translationY(f);
                f73 f73Var = f73.f;
                translationY.setInterpolator(f73Var).setDuration(250L);
                if (radialProgressView != null) {
                    radialProgressView.animate().translationY(f).setInterpolator(f73Var).setDuration(250L);
                    return;
                }
                return;
            }
            qybVar.setTranslationY(f);
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(f);
            }
        }
    }

    public final void c() {
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        TLRPC.Document document;
        int i;
        int i2 = this.r;
        mf0 mf0Var = this.b;
        if (i2 != 0) {
            boolean z = true;
            if (i2 != 1) {
                int i3 = this.x;
                TLRPC.Document document2 = null;
                String str = null;
                document2 = null;
                document2 = null;
                if (i2 == 16) {
                    document = py6.d0(i3).V("👍");
                    tL_messages_stickerSet = null;
                } else {
                    TLRPC.TL_messages_stickerSet q0 = py6.d0(i3).q0("tg_placeholders_android");
                    if (q0 == null) {
                        q0 = py6.d0(i3).o0("tg_placeholders_android");
                    }
                    if (q0 != null && (i = this.r) >= 0 && i < q0.documents.size()) {
                        document2 = q0.documents.get(this.r);
                    }
                    tL_messages_stickerSet = q0;
                    document = document2;
                    str = "130_130";
                }
                if (!ye6.e(3)) {
                    str = io4.o(str, "_firstframe");
                }
                String str2 = str;
                if (document != null) {
                    hqb d = ks3.d(document.thumbs, this.H, 0.2f, false);
                    if (d != null) {
                        d.e = 512;
                        d.f = 512;
                    }
                    this.b.o(st5.b(document), str2, "tgs", d, tL_messages_stickerSet);
                    int i4 = this.r;
                    if (i4 != 9 && i4 != 0) {
                        mf0Var.getImageReceiver().M(2);
                        return;
                    } else {
                        mf0Var.getImageReceiver().M(1);
                        return;
                    }
                }
                py6 d0 = py6.d0(i3);
                if (tL_messages_stickerSet != null) {
                    z = false;
                }
                d0.e1("tg_placeholders_android", false, z);
                mf0Var.getImageReceiver().f();
                return;
            }
        }
        mf0Var.setImageDrawable(new db9(2131624318, bm.M(130.0f), bm.M(130.0f)));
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
        if (this.K != z2) {
            this.K = z2;
            setEnabled(z2);
            ValueAnimator valueAnimator = this.I;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.I = null;
            }
            if (!z) {
                if (z2) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                this.J = f2;
                a();
            } else {
                float f3 = this.J;
                if (z2) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f);
                this.I = ofFloat;
                ofFloat.setDuration(480L);
                this.I.setInterpolator(f73.h);
                this.I.addUpdateListener(new daa(this, (byte) 22));
                this.I.start();
            }
        }
        int visibility = getVisibility();
        mf0 mf0Var = this.b;
        RadialProgressView radialProgressView = this.c;
        qyb qybVar = this.a;
        View view = this.s;
        if (visibility != i && i == 0) {
            if (this.h) {
                qybVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                view.animate().setListener(null).cancel();
                view.setVisibility(0);
                view.setAlpha(1.0f);
            } else {
                qybVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                if (view != null) {
                    view.animate().setListener(null).cancel();
                    view.animate().setListener(new vcb(this, (byte) 0)).alpha(0.0f).setDuration(150L).start();
                } else {
                    radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                }
                mf0Var.getImageReceiver().w0(false);
            }
        }
        super.setVisibility(i);
        if (getVisibility() == 0) {
            c();
            return;
        }
        this.G = 0;
        qybVar.setAlpha(0.0f);
        qybVar.setScaleX(0.8f);
        qybVar.setScaleY(0.8f);
        if (view != null) {
            view.animate().setListener(null).cancel();
            view.animate().setListener(new vcb(this, (byte) 1)).alpha(0.0f).setDuration(150L).start();
        } else {
            radialProgressView.setAlpha(0.0f);
            radialProgressView.setScaleX(0.5f);
            radialProgressView.setScaleY(0.5f);
        }
        mf0Var.getImageReceiver().x0();
        mf0Var.getImageReceiver().f();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.A0 && "tg_placeholders_android".equals((String) objArr[0]) && getVisibility() == 0) {
            c();
        }
    }

    public void e(boolean z, boolean z2) {
        if (this.h != z) {
            this.h = z;
            if (getVisibility() == 0) {
                RadialProgressView radialProgressView = this.c;
                View view = this.s;
                qyb qybVar = this.a;
                if (z2) {
                    if (z) {
                        qybVar.animate().alpha(0.0f).scaleY(0.8f).scaleX(0.8f).setDuration(150L).start();
                        this.E.run();
                        return;
                    }
                    qybVar.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(150L).start();
                    if (view != null) {
                        view.animate().setListener(null).cancel();
                        view.animate().setListener(new vcb(this, (byte) 2)).alpha(0.0f).setDuration(150L).start();
                    } else {
                        radialProgressView.animate().alpha(0.0f).scaleY(0.5f).scaleX(0.5f).setDuration(150L).start();
                    }
                    this.b.getImageReceiver().w0(false);
                } else if (z) {
                    qybVar.animate().cancel();
                    qybVar.setAlpha(0.0f);
                    qybVar.setScaleX(0.8f);
                    qybVar.setScaleY(0.8f);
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
                    qybVar.animate().cancel();
                    qybVar.setAlpha(1.0f);
                    qybVar.setScaleX(1.0f);
                    qybVar.setScaleY(1.0f);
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
        return this.J;
    }

    @Override
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getVisibility() == 0) {
            c();
        }
        rv7.f(this.x).b(this, rv7.A0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv7.f(this.x).n(this, rv7.A0);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if ((this.F || this.y) && (i5 = this.G) > 0 && i5 != getMeasuredHeight()) {
            float measuredHeight = (this.G - getMeasuredHeight()) / 2.0f;
            qyb qybVar = this.a;
            qybVar.setTranslationY(qybVar.getTranslationY() + measuredHeight);
            if (!this.y) {
                qybVar.animate().translationY(0.0f).setInterpolator(f73.f).setDuration(250L);
            }
            RadialProgressView radialProgressView = this.c;
            if (radialProgressView != null) {
                radialProgressView.setTranslationY(radialProgressView.getTranslationY() + measuredHeight);
                if (!this.y) {
                    radialProgressView.animate().translationY(0.0f).setInterpolator(f73.f).setDuration(250L);
                }
            }
        }
        this.G = getMeasuredHeight();
    }

    public void setAnimateLayoutChange(boolean z) {
        this.F = z;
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

    public wcb(Context context) {
        this(context, null, 1, null);
    }
}
