package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.function.IntSupplier;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.tl.TL_iv;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
public final class wn9 implements ww3, jo9, anc, im3, vd, r7a, xu9, lh0, wm0, au5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, wf9, yz7, vj9, vf9, lgb, aj2 {
    public final byte a;
    public final Object b;

    public wn9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean G() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void a() {
        zna znaVar = (zna) this.b;
        float progress = 1.0f - (znaVar.d.getProgress() * 0.143f);
        mf0 mf0Var = znaVar.a;
        mf0Var.setScaleX(progress);
        mf0Var.setScaleY(progress);
        znaVar.invalidate();
    }

    public final void b(int i) {
        xn9 xn9Var = (xn9) this.b;
        xn9Var.c = i;
        xn9Var.e(i);
    }

    @Override
    public final boolean c(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                a5a a5aVar = (a5a) obj;
                wy0 wy0Var = a5aVar.c;
                db7 E = wy0Var.E(i);
                a5a a5aVar2 = (a5a) wy0Var.d;
                if (E == null) {
                    return false;
                }
                if (!a5aVar.J.u()) {
                    a5aVar.J.h();
                    wy0Var.m(0, a5aVar2.r);
                }
                if (a5aVar.J.u()) {
                    a5aVar.J.i(E, view, 0);
                    if (!a5aVar.J.u()) {
                        wy0Var.m(0, a5aVar2.r);
                    }
                    rk4 rk4Var = a5aVar.K;
                    int f1 = E.f1();
                    rk4Var.a = db7.B0(E.k);
                    rk4Var.b = f1;
                }
                return true;
            default:
                return ((lba) obj).U0(i, view);
        }
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override
    public final v06 d(bp9 bp9Var) {
        return v06.K((wp9) ((nx8) this.b).b, bp9Var);
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                ((RtpSender) obj).lambda$dispose$8(j);
                return;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                return;
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                oo9 oo9Var = (oo9) obj;
                bp9 bp9Var = oo9Var.d;
                wl0 wl0Var = oo9Var.f;
                if (wl0Var != null) {
                    wl0Var.s = true;
                    wl0Var.r = bp9Var.r2;
                }
                if (wl0Var != null) {
                    TL_iv.PageBlock pageBlock = wl0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = lv9.f(bp9Var.getText());
                    }
                }
                vq9 vq9Var = oo9Var.h;
                if (vq9Var != null && oo9Var.f != null) {
                    vq9Var.a.d4();
                    return;
                }
                return;
            case 7:
                ((ou9) obj).g();
                return;
            default:
                wu9 wu9Var = (wu9) obj;
                wl0 wl0Var2 = wu9Var.a;
                if (wl0Var2 != null) {
                    wl0Var2.s = true;
                    wl0Var2.r = wu9Var.r.r2;
                }
                wu9Var.w();
                uq9 uq9Var = wu9Var.F;
                if (uq9Var != null && wu9Var.a != null) {
                    uq9Var.a.d4();
                    return;
                }
                return;
        }
    }

    @Override
    public final void f(float f) {
        db7 db7Var = ((at9) this.b).Z;
        if (db7Var == null) {
            return;
        }
        db7Var.b0 = f;
        MediaController.y().f0(db7Var, f);
    }

    @Override
    public final void g(float r18, float r19, int r20, android.view.View r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wn9.g(float, float, int, android.view.View):void");
    }

    @Override
    public final void i(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 27:
                zca zcaVar = (zca) obj;
                if (zcaVar != null) {
                    zcaVar.c();
                    return;
                }
                return;
            default:
                xfb xfbVar = (xfb) obj;
                if (z) {
                    xfbVar.p(30, false);
                    return;
                }
                return;
        }
    }

    @Override
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        kic kicVar = (kic) obj;
        View view = (View) obj2;
        Integer num = (Integer) number;
        Float f = (Float) serializable;
        Float f2 = (Float) serializable2;
        if (((mr9[]) this.b)[0] != null && (view instanceof jv9)) {
            ((jv9) view).A();
        }
    }

    public final void k(Canvas canvas) {
        e0a e0aVar = (e0a) this.b;
        Paint paint = e0aVar.K;
        RectF rectF = e0aVar.d;
        e0aVar.d(canvas);
        f0a f0aVar = e0aVar.P;
        FrameLayout frameLayout = f0aVar.h;
        TextureView textureView = f0aVar.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - f0aVar.U) * bm.M(12.0f);
            rectF.set(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight());
            canvas.clipRect(rectF);
            paint.setColor(-16777216);
            canvas.drawRoundRect(rectF, M, M, paint);
            if (textureView.isAvailable() && textureView.isAttachedToWindow()) {
                canvas.translate(textureView.getLeft(), textureView.getTop());
                canvas.concat(textureView.getMatrix());
                textureView.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override
    public final int m(cyb cybVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final void o(de deVar, int i) {
        ((qi7) this.b).run();
    }

    @Override
    public final boolean r(defpackage.om3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.dac r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wn9.r(om3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, dac):boolean");
    }

    @Override
    public final rdd r1(View view, rdd rddVar) {
        xw5 I0 = bm.I0(rddVar, false);
        ((p7a) this.b).setPadding(I0.a, I0.b, I0.c, I0.d);
        return rdd.b;
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 15:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                return;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                return;
        }
    }

    @Override
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        h0a h0aVar = (h0a) this.b;
        if (z && !z2) {
            h0aVar.a();
        }
    }

    @Override
    public final void u(long j, v68 v68Var) {
        s6e.a(j, v68Var, ((p8a) this.b).c);
    }

    @Override
    public final boolean v(om3 om3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override
    public final void x(int i, Drawable drawable) {
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
