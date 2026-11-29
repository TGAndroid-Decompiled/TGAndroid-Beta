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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.webrtc.FrameDecryptor;
import org.webrtc.FrameEncryptor;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.RtpParameters;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
public final class y89 implements pfc, ev3, di9, vk3, fe, j1a, qo9, dh0, nm0, jp5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, k99, ld9, j99, h9b {
    public final byte a;
    public final Object b;

    public y89(gg3 gg3Var, xb9 xb9Var) {
        this.a = (byte) 1;
        this.b = gg3Var;
    }

    @Override
    public final boolean E() {
        byte b = this.a;
        return false;
    }

    public final void a(int i) {
        rh9 rh9Var = (rh9) this.b;
        rh9Var.c = i;
        rh9Var.e(i);
    }

    @Override
    public final bw5 b(vi9 vi9Var) {
        return bw5.I((qj9) ((ha9) this.b).b, vi9Var);
    }

    @Override
    public final void c() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 4:
                ji9 ji9Var = (ji9) obj;
                vi9 vi9Var = ji9Var.d;
                ml0 ml0Var = ji9Var.f;
                if (ml0Var != null) {
                    ml0Var.s = true;
                    ml0Var.r = vi9Var.r2;
                }
                if (ml0Var != null) {
                    TL_iv.PageBlock pageBlock = ml0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = ep9.f(vi9Var.getText());
                    }
                }
                qk9 qk9Var = ji9Var.h;
                if (qk9Var != null && ji9Var.f != null) {
                    qk9Var.a.Y3();
                    return;
                }
                return;
            case 10:
                ((ho9) obj).g();
                return;
            default:
                po9 po9Var = (po9) obj;
                ml0 ml0Var2 = po9Var.a;
                if (ml0Var2 != null) {
                    ml0Var2.s = true;
                    ml0Var2.r = po9Var.r.r2;
                }
                po9Var.w();
                pk9 pk9Var = po9Var.F;
                if (pk9Var != null && po9Var.a != null) {
                    pk9Var.a.Y3();
                    return;
                }
                return;
        }
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 20:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 24:
                sy9 sy9Var = (sy9) obj;
                ny0 ny0Var = sy9Var.c;
                s67 E = ny0Var.E(i);
                sy9 sy9Var2 = (sy9) ny0Var.d;
                if (E == null) {
                    return false;
                }
                if (!sy9Var.J.u()) {
                    sy9Var.J.e();
                    ny0Var.l(0, sy9Var2.r);
                }
                if (sy9Var.J.u()) {
                    sy9Var.J.h(E, view, 0);
                    if (!sy9Var.J.u()) {
                        ny0Var.l(0, sy9Var2.r);
                    }
                    wh4 wh4Var = sy9Var.K;
                    int e1 = E.e1();
                    wh4Var.a = s67.B0(E.k);
                    wh4Var.b = e1;
                }
                return true;
            default:
                return ((c5a) obj).a1(i, view);
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                ((RtpSender) obj).lambda$dispose$8(j);
                return;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                return;
        }
    }

    @Override
    public final int e(wqb wqbVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    public final void f(Canvas canvas) {
        vt9 vt9Var = (vt9) this.b;
        Paint paint = vt9Var.K;
        RectF rectF = vt9Var.d;
        vt9Var.d(canvas);
        wt9 wt9Var = vt9Var.P;
        FrameLayout frameLayout = wt9Var.h;
        TextureView textureView = wt9Var.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float L = (1.0f - wt9Var.U) * hm.L(12.0f);
            rectF.set(0.0f, 0.0f, frameLayout.getWidth(), frameLayout.getHeight());
            canvas.clipRect(rectF);
            paint.setColor(-16777216);
            canvas.drawRoundRect(rectF, L, L, paint);
            if (textureView.isAvailable() && textureView.isAttachedToWindow()) {
                canvas.translate(textureView.getLeft(), textureView.getTop());
                canvas.concat(textureView.getMatrix());
                textureView.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override
    public final void g(float f) {
        s67 s67Var = ((um9) this.b).X;
        if (s67Var == null) {
            return;
        }
        s67Var.b0 = f;
        MediaController.z().k0(s67Var, f);
    }

    @Override
    public final void h(float r19, float r20, int r21, android.view.View r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y89.h(float, float, int, android.view.View):void");
    }

    @Override
    public final void j(boolean z) {
        q6a q6aVar = (q6a) this.b;
        if (q6aVar != null) {
            q6aVar.c();
        }
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((u99) obj3).Q0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                return;
            case 1:
            default:
                ebc ebcVar = (ebc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                if (((hl9[]) obj3)[0] != null && (view instanceof cp9)) {
                    ((cp9) view).A();
                    return;
                }
                return;
            case 2:
                ge9 ge9Var = (ge9) obj3;
                ebc ebcVar2 = (ebc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                he9 he9Var = ge9Var.w;
                if (ebcVar2.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = ge9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(ebcVar2.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i = he9.v1;
                            he9Var.L0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = ge9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(ebcVar2.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i2 = he9.v1;
                            he9Var.L0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = ge9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i3 = he9.v1;
                            he9Var.L0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = ebcVar2.m;
                    int i4 = he9.v1;
                    he9Var.L0(charSequence, null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void o(long j, n08 n08Var) {
        tyd.a(j, n08Var, ((h2a) this.b).c);
    }

    @Override
    public final boolean q(defpackage.bl3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.u2c r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y89.q(bl3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, u2c):boolean");
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 18:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                return;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                return;
        }
    }

    @Override
    public final boolean s(bl3 bl3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        ((pd7) this.b).run();
    }

    @Override
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        zt9 zt9Var = (zt9) this.b;
        if (z && !z2) {
            zt9Var.a();
        }
    }

    public y89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override
    public final void G(int i, Drawable drawable) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
