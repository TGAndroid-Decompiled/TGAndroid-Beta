package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public final class zm5 extends LinearLayout implements VoIPService.StateListener, a38 {
    public boolean H;
    public float I;
    public float J;
    public TextView a;
    public TextView b;
    public ate c;
    public ate d;
    public vg0 e;
    public RectF f;
    public Paint h;
    public LinearGradient n;
    public byte r;
    public float s;
    public float w;
    public boolean x;
    public int y;

    public final void a(float f, float f2, int i) {
        this.r = i;
        this.s = f;
        this.w = f2;
        invalidate();
        this.x = true;
    }

    public final void b(boolean z) {
        VoIPService sharedInstance;
        boolean z2;
        boolean z3;
        float f;
        int i;
        ate ateVar = this.d;
        ate ateVar2 = this.c;
        if (ateVar2 != null && ateVar != null && (sharedInstance = VoIPService.getSharedInstance()) != null) {
            boolean isBluetoothOn = sharedInstance.isBluetoothOn();
            if (!isBluetoothOn && sharedInstance.isSpeakerphoneOn()) {
                z2 = true;
            } else {
                z2 = false;
            }
            ateVar2.b(z2, z);
            if (isBluetoothOn) {
                z3 = z;
                ateVar2.c(2131230920, -1, 0, 0.1f, true, qo6.M0(2131742948, null), false, z3);
            } else {
                z3 = z;
                if (z2) {
                    ateVar2.c(2131230928, -1, 0, 0.3f, true, qo6.M0(2131742684, null), false, z3);
                } else if (sharedInstance.isHeadsetPlugged()) {
                    ateVar2.c(2131230923, -1, 0, 0.1f, true, qo6.M0(2131742946, null), false, z3);
                } else {
                    ateVar2.c(2131230928, -1, 0, 0.1f, true, qo6.M0(2131742684, null), false, z3);
                }
            }
            if (sharedInstance.mutedByAdmin()) {
                ateVar.c(2131230929, -1, gr2.p(-1, 76), 0.1f, true, qo6.M0(2131742736, null), true, z3);
            } else {
                if (sharedInstance.isMicMute()) {
                    f = 0.3f;
                } else {
                    f = 0.15f;
                }
                int p = gr2.p(-1, (int) (f * 255.0f));
                if (sharedInstance.isMicMute()) {
                    i = 2131742675;
                } else {
                    i = 2131742738;
                }
                ateVar.c(2131230929, -1, p, 0.1f, true, qo6.M0(i, null), sharedInstance.isMicMute(), z3);
            }
            invalidate();
        }
    }

    public final void c() {
        String str;
        TextView textView = this.b;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null) {
            int callState = sharedInstance.getCallState();
            if (!sharedInstance.isSwitchingStream() && (callState == 1 || callState == 2 || callState == 6 || callState == 5)) {
                textView.setText(qo6.M0(2131742837, "VoipGroupConnecting"));
                return;
            }
            TLRPC.GroupCall groupCall = sharedInstance.groupCall.b;
            if (groupCall.rtmp_stream) {
                str = "ViewersWatching";
            } else {
                str = "Participants";
            }
            textView.setText(qo6.G(groupCall.participants_count, str, new Object[0]));
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean mutedByAdmin;
        if (i == e38.x2) {
            c();
            if (VoIPService.getSharedInstance() != null && (mutedByAdmin = VoIPService.getSharedInstance().mutedByAdmin()) != this.H) {
                this.H = mutedByAdmin;
                invalidate();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        String str;
        float f;
        wg2 wg2Var;
        int i = this.y;
        super.onAttachedToWindow();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && sharedInstance.groupCall != null) {
            je0 je0Var = new je0((krd) null);
            TLRPC.Chat chat = sharedInstance.getChat();
            int[] iArr = ord.j8;
            long j2 = 0;
            if (chat != null) {
                j = chat.id;
            } else {
                j = 0;
            }
            int v0 = ord.v0(null, iArr[je0.d(j)], false);
            int[] iArr2 = ord.k8;
            if (chat != null) {
                j2 = chat.id;
            }
            je0Var.h(v0, ord.v0(null, iArr2[je0.d(j2)], false));
            je0Var.p(chat);
            if (chat != null) {
                this.e.m(oz5.e(chat.photo.photo_small), "50_50", je0Var, null);
            }
            if (sharedInstance.isConference() && (wg2Var = sharedInstance.groupCall) != null) {
                if (wg2Var.e.size() == 1) {
                    str = qo6.M0(2131751746, null);
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < Math.min(3, sharedInstance.groupCall.e.size()); i2++) {
                        if (i2 > 0) {
                            sb.append(", ");
                        }
                        sb.append(dm3.s(dm3.n(((TLRPC.GroupCallParticipant) sharedInstance.groupCall.e.get(i2)).peer)));
                    }
                    if (sharedInstance.groupCall.e.size() > 3) {
                        sb.append(" ");
                        sb.append(qo6.G(sharedInstance.groupCall.e.size() - 3, "AndOther", new Object[0]));
                    }
                    str = sb.toString();
                }
            } else if (!TextUtils.isEmpty(sharedInstance.groupCall.b.title)) {
                str = sharedInstance.groupCall.b.title;
            } else if (chat != null) {
                str = chat.title;
            } else {
                str = "";
            }
            if (str != null) {
                str = str.replace("\n", " ").replaceAll(" +", " ").trim();
            }
            this.a.setText(str);
            c();
            sharedInstance.registerStateListener(this);
            if (VoIPService.getSharedInstance() != null) {
                this.H = VoIPService.getSharedInstance().mutedByAdmin();
            }
            float f2 = 0.0f;
            if (this.H) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            this.J = f;
            this.I = (VoIPService.getSharedInstance() == null || VoIPService.getSharedInstance().isMicMute() || this.H) ? 1.0f : 1.0f;
        }
        e38.f(i).b(this, e38.x2);
        b(false);
    }

    @Override
    public final void onAudioSettingsChanged() {
        b(true);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            sharedInstance.unregisterStateListener(this);
        }
        e38.f(this.y).n(this, e38.x2);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        boolean z;
        float translationX;
        float measuredHeight;
        Paint paint = this.h;
        RectF rectF = this.f;
        if (VoIPService.getSharedInstance() != null && !VoIPService.getSharedInstance().isMicMute() && !this.H) {
            z = false;
        } else {
            z = true;
        }
        float f = this.I;
        if (z) {
            if (f != 1.0f) {
                float f2 = f + 0.10666667f;
                this.I = f2;
                if (f2 >= 1.0f) {
                    this.I = 1.0f;
                }
                this.x = true;
                invalidate();
            }
        } else if (f != 0.0f) {
            float f3 = f - 0.10666667f;
            this.I = f3;
            if (f3 < 0.0f) {
                this.I = 0.0f;
            }
            this.x = true;
            invalidate();
        }
        boolean z2 = this.H;
        float f4 = this.J;
        if (z2) {
            if (f4 != 1.0f) {
                float f5 = f4 + 0.10666667f;
                this.J = f5;
                if (f5 >= 1.0f) {
                    this.J = 1.0f;
                }
                this.x = true;
                invalidate();
            }
        } else if (f4 != 0.0f) {
            float f6 = f4 - 0.10666667f;
            this.J = f6;
            if (f6 < 0.0f) {
                this.J = 0.0f;
            }
            this.x = true;
            invalidate();
        }
        if (this.x) {
            int f7 = gr2.f(1.0f - this.I, ord.v0(null, ord.Lh, false), ord.v0(null, ord.Nh, false));
            int f8 = gr2.f(1.0f - this.I, ord.v0(null, ord.Mh, false), ord.v0(null, ord.Oh, false));
            int f9 = gr2.f(this.J, f7, ord.v0(null, ord.Ph, false));
            int f10 = gr2.f(this.J, f8, ord.v0(null, ord.Qh, false));
            this.x = false;
            byte b = this.r;
            if (b == 0) {
                this.n = new LinearGradient(-an.M(60.0f), this.w - getTranslationY(), getMeasuredWidth(), getMeasuredHeight() / 2.0f, new int[]{f9, f10}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (b == 1) {
                this.n = new LinearGradient(0.0f, getMeasuredHeight() / 2.0f, an.M(60.0f) + getMeasuredWidth(), this.w - getTranslationY(), new int[]{f10, f9}, (float[]) null, Shader.TileMode.CLAMP);
            } else if (b == 2) {
                this.n = new LinearGradient(this.s - getTranslationX(), -an.M(60.0f), getMeasuredWidth() / 2.0f, getMeasuredHeight(), new int[]{f9, f10}, (float[]) null, Shader.TileMode.CLAMP);
            } else {
                this.n = new LinearGradient(getMeasuredWidth() / 2.0f, 0.0f, this.s - getTranslationX(), an.M(60.0f) + getMeasuredHeight(), new int[]{f10, f9}, (float[]) null, Shader.TileMode.CLAMP);
            }
        }
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        paint.setShader(this.n);
        canvas.drawRoundRect(rectF, an.M(10.0f), an.M(10.0f), paint);
        byte b2 = this.r;
        if (b2 == 0) {
            measuredHeight = this.w - getTranslationY();
            translationX = 0.0f;
        } else if (b2 == 1) {
            measuredHeight = this.w - getTranslationY();
            translationX = getMeasuredWidth();
        } else {
            float f11 = this.s;
            if (b2 == 2) {
                translationX = f11 - getTranslationX();
                measuredHeight = 0.0f;
            } else {
                translationX = f11 - getTranslationX();
                measuredHeight = getMeasuredHeight();
            }
        }
        setPivotX(translationX);
        setPivotY(measuredHeight);
        canvas.save();
        byte b3 = this.r;
        if (b3 == 0) {
            canvas.clipRect(translationX - an.M(15.0f), measuredHeight - an.M(15.0f), translationX, an.M(15.0f) + measuredHeight);
            canvas.translate(an.M(3.0f), 0.0f);
            canvas.rotate(45.0f, translationX, measuredHeight);
        } else if (b3 == 1) {
            canvas.clipRect(translationX, measuredHeight - an.M(15.0f), an.M(15.0f) + translationX, an.M(15.0f) + measuredHeight);
            canvas.translate(-an.M(3.0f), 0.0f);
            canvas.rotate(45.0f, translationX, measuredHeight);
        } else if (b3 == 2) {
            canvas.clipRect(translationX - an.M(15.0f), measuredHeight - an.M(15.0f), an.M(15.0f) + translationX, measuredHeight);
            canvas.rotate(45.0f, translationX, measuredHeight);
            canvas.translate(0.0f, an.M(3.0f));
        } else {
            canvas.clipRect(translationX - an.M(15.0f), measuredHeight, an.M(15.0f) + translationX, an.M(15.0f) + measuredHeight);
            canvas.rotate(45.0f, translationX, measuredHeight);
            canvas.translate(0.0f, -an.M(3.0f));
        }
        rectF.set(translationX - an.M(10.0f), measuredHeight - an.M(10.0f), translationX + an.M(10.0f), measuredHeight + an.M(10.0f));
        canvas.drawRoundRect(rectF, an.M(4.0f), an.M(4.0f), paint);
        canvas.restore();
        super.onDraw(canvas);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(an.M(230.0f), 1073741824), i2);
    }

    @Override
    public final void onStateChanged(int i) {
        c();
    }

    @Override
    public final void onCameraFirstFrameAvailable() {
    }

    @Override
    public final void onCameraSwitch(boolean z) {
    }

    @Override
    public final void onScreenOnChange(boolean z) {
    }

    @Override
    public final void onSignalBarsCountChanged(int i) {
    }

    @Override
    public final void onVideoAvailableChange(boolean z) {
    }

    @Override
    public final void onMediaStateUpdated(int i, int i2) {
    }
}
