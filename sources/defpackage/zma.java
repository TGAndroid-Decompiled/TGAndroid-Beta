package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class zma extends FrameLayout {
    public final de0 a;
    public final TextView b;
    public final fb8 c;
    public final View d;
    public final yg2 e;
    public final FrameLayout f;
    public AnimatorSet h;
    public a77 n;
    public final dna r;

    public zma(dna dnaVar, Context context) {
        super(context);
        this.r = dnaVar;
        setWillNotDraw(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        addView(frameLayout, rwe.c(-1.0f, -1));
        de0 de0Var = new de0(context);
        this.a = de0Var;
        de0Var.getImageReceiver().G0 = true;
        de0Var.getImageReceiver().H0 = true;
        frameLayout.addView(de0Var, rwe.c(-1.0f, -1));
        fb8 fb8Var = new fb8(context, (byte) 1);
        fb8Var.b = new RectF();
        this.c = fb8Var;
        fb8Var.setWillNotDraw(false);
        fb8Var.setPadding(hl.M(5.0f), 0, hl.M(5.0f), 0);
        frameLayout.addView(fb8Var, rwe.d(-2, 17.0f, 83, 4.0f, 0.0f, 0.0f, 4.0f));
        ImageView imageView = new ImageView(context);
        imageView.setImageResource(2131232568);
        fb8Var.addView(imageView, rwe.e(-2, -2, 19));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTypeface(hl.o());
        textView.setTextSize(1, 12.0f);
        textView.setImportantForAccessibility(2);
        fb8Var.addView(textView, rwe.d(-2, -2.0f, 19, 13.0f, -0.7f, 0.0f, 0.0f));
        View view = new View(context);
        this.d = view;
        view.setBackgroundDrawable(xrb.L0(false));
        addView(view, rwe.c(-1.0f, -1));
        yg2 yg2Var = new yg2(21, null, context);
        this.e = yg2Var;
        yg2Var.setVisibility(4);
        yg2Var.b(-1, xrb.Ci, xrb.k7);
        yg2Var.setDrawUnchecked(false);
        yg2Var.setDrawBackgroundAsArc(1);
        addView(yg2Var, rwe.d(24, 24.0f, 53, 0.0f, 1.0f, 1.0f, 0.0f));
    }

    @Override
    public final void clearAnimation() {
        super.clearAnimation();
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.h = null;
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (!this.e.a.q) {
            de0 de0Var = this.a;
            if (de0Var.getImageReceiver().B() && de0Var.getImageReceiver().i1 == 1.0f && !PhotoViewer.P0(this.n)) {
                return;
            }
        }
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), this.r.n);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.n.D3()) {
            accessibilityNodeInfo.setText(xd6.M0(2131753947, null));
        } else if (a77.K4(this.n.k)) {
            accessibilityNodeInfo.setText(xd6.M0(2131753918, null) + ", " + xd6.z((int) this.n.L0()));
        } else {
            accessibilityNodeInfo.setText(xd6.M0(2131753933, null));
        }
        if (this.e.a.q) {
            accessibilityNodeInfo.setCheckable(true);
            accessibilityNodeInfo.setChecked(true);
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.d.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        return super.onTouchEvent(motionEvent);
    }

    public void setMessageObject(a77 a77Var) {
        int i;
        int i2;
        this.n = a77Var;
        this.a.getImageReceiver().v0(!PhotoViewer.P0(a77Var), false);
        if (!TextUtils.isEmpty(ef7.s1(this.r.s).E1(a77Var.k.restriction_reason))) {
            this.c.setVisibility(4);
            this.a.setImageResource(2131232543);
            return;
        }
        TLRPC.PhotoSize photoSize = null;
        if (a77.K4(a77Var.k)) {
            this.c.setVisibility(0);
            this.b.setText(hl.h0((int) a77Var.L0(), false, false));
            TLRPC.Document F0 = a77Var.F0();
            TLRPC.PhotoSize x = zc4.x(F0.thumbs, 50, false, null, false);
            TLRPC.PhotoSize x2 = zc4.x(F0.thumbs, 320, false, null, false);
            if (x != x2) {
                photoSize = x2;
            }
            if (x != null) {
                BitmapDrawable bitmapDrawable = a77Var.I1;
                de0 de0Var = this.a;
                if (bitmapDrawable != null) {
                    de0Var.o(mp5.c(photoSize, F0), "100_100", null, a77Var.I1, a77Var);
                    return;
                } else {
                    de0Var.m(mp5.c(photoSize, F0), "100_100", mp5.c(x, F0), "b", a.b.getResources().getDrawable(2131232543), null, 0, a77Var);
                    return;
                }
            }
            this.a.setImageResource(2131232543);
            return;
        }
        TLRPC.MessageMedia messageMedia = a77Var.k.media;
        if ((messageMedia instanceof TLRPC.TL_messageMediaPhoto) && messageMedia.photo != null && !a77Var.p0.isEmpty()) {
            this.c.setVisibility(4);
            TLRPC.PhotoSize x3 = zc4.x(a77Var.p0, 50, false, null, false);
            TLRPC.PhotoSize x4 = zc4.x(a77Var.p0, 320, false, x3, false);
            if (!a77Var.z0 && !yq3.q(this.r.s).d(a77Var)) {
                BitmapDrawable bitmapDrawable2 = a77Var.I1;
                de0 de0Var2 = this.a;
                if (bitmapDrawable2 != null) {
                    de0Var2.m(null, null, null, null, bitmapDrawable2, null, 0, a77Var);
                    return;
                } else {
                    de0Var2.m(null, null, mp5.f(x3, a77Var.n0), "b", a.b.getResources().getDrawable(2131232543), null, 0, a77Var);
                    return;
                }
            }
            if (x4 != x3) {
                photoSize = x3;
            }
            BitmapDrawable bitmapDrawable3 = a77Var.I1;
            de0 de0Var3 = this.a;
            if (bitmapDrawable3 != null) {
                ImageReceiver imageReceiver = de0Var3.getImageReceiver();
                mp5 f = mp5.f(x4, a77Var.n0);
                long j = 0;
                BitmapDrawable bitmapDrawable4 = a77Var.I1;
                if (x4 != null) {
                    j = x4.size;
                }
                if (a77.Q5(a77Var.k)) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
                imageReceiver.Z(f, "100_100", null, null, bitmapDrawable4, j, null, a77Var, i2);
                return;
            }
            long j2 = 0;
            ImageReceiver imageReceiver2 = de0Var3.getImageReceiver();
            mp5 f2 = mp5.f(x4, a77Var.n0);
            mp5 f3 = mp5.f(photoSize, a77Var.n0);
            if (x4 != null) {
                j2 = x4.size;
            }
            if (a77.Q5(a77Var.k)) {
                i = 2;
            } else {
                i = 1;
            }
            imageReceiver2.Z(f2, "100_100", f3, "b", null, j2, null, a77Var, i);
            return;
        }
        this.c.setVisibility(4);
        this.a.setImageResource(2131232543);
    }
}
