package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.ArrayList;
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
public final class zj9 implements kn9, axc, p04, yv9, yp3, we, zfa, j2a, xi0, lo0, xz5, NativeLifecycleLock.NativePointerRunnable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeDisposer, a78, kr9 {
    public final byte a;
    public final Object b;

    public zj9(kl3 kl3Var, vp9 vp9Var) {
        this.a = (byte) 2;
        this.b = kl3Var;
    }

    @Override
    public final boolean J() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void Y(float f) {
        qh7 qh7Var = ((n0a) this.b).c0;
        if (qh7Var == null) {
            return;
        }
        qh7Var.b0 = f;
        MediaController.x().f0(qh7Var, f);
    }

    public final void a(int i) {
        lv9 lv9Var = (lv9) this.b;
        lv9Var.c = i;
        lv9Var.e(i);
    }

    public final void b(Canvas canvas) {
        e8a e8aVar = (e8a) this.b;
        Paint paint = e8aVar.N;
        RectF rectF = e8aVar.d;
        e8aVar.d(canvas);
        f8a f8aVar = e8aVar.S;
        FrameLayout frameLayout = f8aVar.h;
        TextureView textureView = f8aVar.n;
        if (frameLayout.getVisibility() == 0 && frameLayout.getWidth() > 0) {
            canvas.save();
            canvas.translate(frameLayout.getLeft(), frameLayout.getTop());
            canvas.concat(frameLayout.getMatrix());
            float M = (1.0f - f8aVar.X) * cn.M(12.0f);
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
    public final d76 c(pw9 pw9Var) {
        return d76.K((kx9) ((ef9) this.b).b, pw9Var);
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$setParameters$4;
        Boolean lambda$setDirection$5;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 21:
                lambda$setParameters$4 = RtpSender.lambda$setParameters$4((RtpParameters) obj, j);
                return lambda$setParameters$4;
            default:
                lambda$setDirection$5 = RtpTransceiver.lambda$setDirection$5((RtpTransceiver.RtpTransceiverDirection) obj, j);
                return lambda$setDirection$5;
        }
    }

    @Override
    public final boolean d(int i, View view) {
        ik9 ik9Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jk9 jk9Var = (jk9) obj;
                ArrayList arrayList = jk9Var.n;
                if (jk9Var.f.d(i) == 0 && (ik9Var = jk9Var.J) != null) {
                    ik9Var.h(qh7.F1(((TLRPC.MessagePeerReaction) arrayList.get(i)).peer_id), (TLRPC.MessagePeerReaction) arrayList.get(i));
                }
                return true;
            case 25:
                gda gdaVar = (gda) obj;
                i01 i01Var = gdaVar.c;
                qh7 E = i01Var.E(i);
                gda gdaVar2 = (gda) i01Var.d;
                if (E == null) {
                    return false;
                }
                if (!gdaVar.M.r()) {
                    gdaVar.M.c();
                    i01Var.m(0, gdaVar2.r);
                }
                if (!gdaVar.M.r()) {
                    return true;
                }
                gdaVar.M.g(E, view, 0);
                if (!gdaVar.M.r()) {
                    i01Var.m(0, gdaVar2.r);
                }
                mp4 mp4Var = gdaVar.N;
                int i1 = E.i1();
                mp4Var.a = qh7.E0(E.k);
                mp4Var.b = i1;
                return true;
            default:
                return ((vja) obj).V0(i, view);
        }
    }

    @Override
    public final void dispose(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 22:
                ((RtpSender) obj).lambda$dispose$8(j);
                return;
            default:
                ((RtpTransceiver) obj).lambda$dispose$10(j);
                return;
        }
    }

    @Override
    public final void k(long j, yd8 yd8Var) {
        xie.a(j, yd8Var, ((yga) this.b).c);
    }

    @Override
    public final void m(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 1:
                ((un9) obj3).V0(((Float) number).floatValue(), ((Float) serializable).floatValue(), ((Float) serializable2).floatValue(), (Canvas) obj, (RectF) obj2);
                return;
            case 2:
            default:
                yrc yrcVar = (yrc) obj;
                View view = (View) obj2;
                Integer num = (Integer) number;
                Float f = (Float) serializable;
                Float f2 = (Float) serializable2;
                if (((az9[]) obj3)[0] != null && (view instanceof v2a)) {
                    ((v2a) view).A();
                    return;
                }
                return;
            case 3:
                fs9 fs9Var = (fs9) obj3;
                yrc yrcVar2 = (yrc) obj;
                View view2 = (View) obj2;
                Integer num2 = (Integer) number;
                Float f3 = (Float) serializable;
                Float f4 = (Float) serializable2;
                gs9 gs9Var = fs9Var.w;
                if (yrcVar2.a == 30) {
                    TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = fs9Var.b;
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null) {
                        TLRPC.TL_sponsoredMessageReportOption tL_sponsoredMessageReportOption = tL_channels_sponsoredMessageReportResultChooseOption.options.get(yrcVar2.d);
                        if (tL_sponsoredMessageReportOption != null) {
                            String str = tL_sponsoredMessageReportOption.text;
                            byte[] bArr = tL_sponsoredMessageReportOption.option;
                            int i = gs9.u1;
                            gs9Var.G0(str, bArr, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = fs9Var.c;
                    if (tL_reportResultChooseOption != null) {
                        TLRPC.TL_messageReportOption tL_messageReportOption = tL_reportResultChooseOption.options.get(yrcVar2.d);
                        if (tL_messageReportOption != null) {
                            String str2 = tL_messageReportOption.text;
                            byte[] bArr2 = tL_messageReportOption.option;
                            int i2 = gs9.u1;
                            gs9Var.G0(str2, bArr2, null);
                            return;
                        }
                        return;
                    }
                    TLRPC.TL_reportResultAddComment tL_reportResultAddComment = fs9Var.d;
                    if (tL_reportResultAddComment != null) {
                        byte[] bArr3 = tL_reportResultAddComment.option;
                        if (bArr3 != null) {
                            int i3 = gs9.u1;
                            gs9Var.G0(null, bArr3, null);
                            return;
                        }
                        return;
                    }
                    CharSequence charSequence = yrcVar2.m;
                    int i4 = gs9.u1;
                    gs9Var.G0(charSequence, null, null);
                    return;
                }
                return;
        }
    }

    @Override
    public final int n(z6c z6cVar, boolean z) {
        return ((IntSupplier) this.b).getAsInt();
    }

    @Override
    public final void run(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 19:
                RtpReceiver.lambda$setFrameDecryptor$5((FrameDecryptor) obj, j);
                return;
            default:
                RtpSender.lambda$setFrameEncryptor$7((FrameEncryptor) obj, j);
                return;
        }
    }

    @Override
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        h8a h8aVar = (h8a) this.b;
        if (z && !z2) {
            h8aVar.a();
        }
    }

    @Override
    public final boolean t(defpackage.eq3 r24, java.util.ArrayList r25, java.lang.CharSequence r26, boolean r27, boolean r28, int r29, int r30, defpackage.gjc r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zj9.t(eq3, java.util.ArrayList, java.lang.CharSequence, boolean, boolean, int, int, gjc):boolean");
    }

    @Override
    public final void u() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 5:
                dw9 dw9Var = (dw9) obj;
                pw9 pw9Var = dw9Var.d;
                mn0 mn0Var = dw9Var.f;
                if (mn0Var != null) {
                    mn0Var.s = true;
                    mn0Var.r = pw9Var.u2;
                }
                if (mn0Var != null) {
                    TL_iv.PageBlock pageBlock = mn0Var.b;
                    if (pageBlock instanceof TL_iv.pageBlockDetails) {
                        ((TL_iv.pageBlockDetails) pageBlock).title = x2a.f(pw9Var.getText());
                    }
                }
                iy9 iy9Var = dw9Var.h;
                if (iy9Var != null && dw9Var.f != null) {
                    iy9Var.a.f4();
                    return;
                }
                return;
            case 11:
                ((a2a) obj).h();
                return;
            default:
                i2a i2aVar = (i2a) obj;
                mn0 mn0Var2 = i2aVar.a;
                if (mn0Var2 != null) {
                    mn0Var2.s = true;
                    mn0Var2.r = i2aVar.r.u2;
                }
                i2aVar.w();
                hy9 hy9Var = i2aVar.I;
                if (hy9Var != null && i2aVar.a != null) {
                    hy9Var.a.f4();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean v(eq3 eq3Var) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void y(ef efVar, int i) {
        ((fp7) this.b).run();
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        x26 J0 = cn.J0(ipdVar, false);
        ((xfa) this.b).setPadding(J0.a, J0.b, J0.c, J0.d);
        return ipd.b;
    }

    public zj9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void G0(float f) {
    }

    @Override
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override
    public final void A(int i, Drawable drawable) {
    }
}
