package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.view.Choreographer;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import java.util.WeakHashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class zea extends Dialog {
    public TextView H;
    public final qy3 I;
    public float J;
    public float K;
    public boolean L;
    public float M;
    public boolean N;
    public float O;
    public f6c P;
    public ug7 Q;
    public yea R;
    public bf2 S;
    public TextureView T;
    public boolean U;
    public final RectF V;
    public boolean W;
    public w3a X;
    public float Y;
    public float Z;
    public final Activity a;
    public i60 a0;
    public final la6 b;
    public boolean b0;
    public final xea c;
    public io1 c0;
    public r5c d;
    public ei2 d0;
    public u16 e;
    public final uea e0;
    public Bitmap f;
    public float f0;
    public boolean g0;
    public BitmapShader h;
    public ee h0;
    public ValueAnimator i0;
    public ValueAnimator j0;
    public Paint n;
    public Matrix r;
    public float s;
    public float w;
    public b0d x;
    public pr5 y;

    public zea(Activity activity) {
        super(activity, 2131755352);
        this.e = u16.e;
        this.V = new RectF();
        this.Y = 0.0f;
        this.Z = 0.0f;
        this.e0 = new uea(this, (byte) 0);
        this.f0 = 0.0f;
        this.g0 = false;
        this.a = activity;
        cm.T(getWindow());
        la6 la6Var = new la6((byte) 21, activity, this);
        this.b = la6Var;
        la6Var.setOnClickListener(new vea(this, (byte) 0));
        xea xeaVar = new xea(this, activity);
        this.c = xeaVar;
        xeaVar.setClipToPadding(false);
        la6Var.addView(xeaVar, zdf.e(-1, -1, 119));
        wea weaVar = new wea(this, (byte) 0);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(la6Var, weaVar);
        if (hwa.o0) {
            this.I = new qy3();
        }
    }

    public final void a(boolean z, uea ueaVar) {
        float f;
        long j;
        ValueAnimator valueAnimator = this.i0;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.j0;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        d();
        float f2 = this.s;
        float f3 = 0.0f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
        this.i0 = ofFloat;
        ofFloat.addUpdateListener(new u30((byte) 8, this, z));
        this.i0.addListener(new px(this, z, ueaVar, (byte) 12));
        if (!z && this.d0 == null) {
            j = 330;
        } else {
            j = 520;
        }
        ValueAnimator valueAnimator3 = this.i0;
        i83 i83Var = i83.h;
        valueAnimator3.setInterpolator(i83Var);
        this.i0.setDuration(j);
        this.i0.start();
        float f4 = this.w;
        if (z) {
            f3 = 1.0f;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f4, f3);
        this.j0 = ofFloat2;
        ofFloat2.addUpdateListener(new v79(this, (byte) 28));
        this.j0.addListener(new ro4((byte) 28, this, z));
        this.j0.setDuration(((float) j) * 1.5f);
        this.j0.setInterpolator(i83Var);
        this.j0.start();
    }

    public final void b() {
        super.dismiss();
    }

    public final void c() {
        super.dismiss();
    }

    public final void d() {
        if (!this.L) {
            la6 la6Var = this.b;
            if (la6Var.getWidth() > 0) {
                bf2 bf2Var = this.S;
                if (bf2Var != null) {
                    int[] iArr = new int[2];
                    bf2Var.getLocationOnScreen(iArr);
                    int width = la6Var.getWidth();
                    u16 u16Var = this.e;
                    this.J = (iArr[0] - this.e.a) - ((((width - u16Var.a) - u16Var.c) - this.S.getWidth()) / 2.0f);
                    int height = la6Var.getHeight();
                    u16 u16Var2 = this.e;
                    this.K = nk4.y(((height - u16Var2.b) - u16Var2.d) - this.S.getHeight(), this.O, 2.0f, iArr[1] - this.e.b);
                    if (!this.N) {
                        this.N = true;
                        float i = (Utilities.i((this.S.getHeight() / 2.0f) + iArr[1], la6Var.getHeight() * 0.7f, la6Var.getHeight() * 0.3f) - (this.S.getHeight() / 2.0f)) - ((la6Var.getHeight() - this.S.getHeight()) / 2.0f);
                        this.M = i;
                        if (this.W) {
                            this.M = 0.0f;
                        } else {
                            this.M = cm.U1(0.0f, i, 0.78f);
                        }
                    }
                    e();
                } else {
                    this.K = 0.0f;
                    this.J = 0.0f;
                }
                this.L = true;
            }
        }
    }

    @Override
    public final void dismiss() {
        yea yeaVar;
        if (!this.g0) {
            ee eeVar = this.h0;
            if (eeVar != null) {
                eeVar.dismiss();
                this.h0 = null;
            }
            this.g0 = true;
            pr5 pr5Var = this.y;
            if (pr5Var != null) {
                pr5Var.f(true);
            }
            b0d b0dVar = this.x;
            if (b0dVar != null) {
                b0dVar.f0();
                this.x.l0();
                this.x = null;
            }
            if (!this.W && (yeaVar = this.R) != null && yeaVar.getSeekBarWaveform() != null) {
                qfa seekBarWaveform = this.R.getSeekBarWaveform();
                seekBarWaveform.L = this.s;
                bf2 bf2Var = seekBarWaveform.n;
                if (bf2Var != null) {
                    bf2Var.invalidate();
                }
            }
            this.L = false;
            d();
            a(false, new uea(this, (byte) 3));
            la6 la6Var = this.b;
            la6Var.invalidate();
            ei2 ei2Var = this.d0;
            if (ei2Var != null) {
                bf2 bf2Var2 = this.S;
                if (bf2Var2 != null) {
                    bf2Var2.Nb = true;
                }
                cm.f3(ei2Var);
                this.d0 = null;
                r5c r5cVar = new r5c(this.a, null);
                this.d = r5cVar;
                la6Var.addView(r5cVar, zdf.e(-1, -1, 119));
                r5c r5cVar2 = this.d;
                yea yeaVar2 = this.R;
                uea ueaVar = new uea(this, (byte) 1);
                p5c p5cVar = r5cVar2.a;
                if (p5cVar != null) {
                    p5cVar.b(1.5f, yeaVar2, ueaVar);
                    Choreographer.getInstance().postFrameCallback(r5cVar2.b);
                } else {
                    q5c q5cVar = new q5c(yeaVar2, ueaVar);
                    q5cVar.g = 1.5f;
                    r5cVar2.c.add(q5cVar);
                }
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.flags |= 16;
                getWindow().setAttributes(attributes);
            }
            qy3 qy3Var = this.I;
            if (qy3Var != null) {
                PowerManager.WakeLock wakeLock = qy3Var.h;
                SensorManager sensorManager = qy3Var.a;
                if (qy3Var.n) {
                    Sensor sensor = qy3Var.f;
                    if (sensor != null) {
                        sensorManager.unregisterListener(qy3Var, sensor);
                    }
                    Sensor sensor2 = qy3Var.e;
                    if (sensor2 != null) {
                        sensorManager.unregisterListener(qy3Var, sensor2);
                    }
                    Sensor sensor3 = qy3Var.d;
                    if (sensor3 != null) {
                        sensorManager.unregisterListener(qy3Var, sensor3);
                    }
                    sensorManager.unregisterListener(qy3Var, qy3Var.c);
                    if (wakeLock != null && wakeLock.isHeld()) {
                        wakeLock.release();
                    }
                    qy3Var.n = false;
                }
            }
        }
    }

    public final void e() {
        if (this.d == null) {
            this.R.setTranslationX(cm.U1(this.J, 0.0f, this.s));
            this.R.setTranslationY(cm.U1(this.K, this.M, this.s));
            pr5 pr5Var = this.y;
            if (pr5Var != null) {
                pr5Var.setTranslationX(cm.U1(this.J, 0.0f, this.s));
                this.y.setTranslationY(cm.U1(this.K, this.M, this.s));
            }
            if (this.T != null) {
                this.c.invalidate();
            }
        }
    }

    @Override
    public final void onBackPressed() {
        ug7 ug7Var;
        int i;
        int i2;
        ee eeVar = this.h0;
        if (eeVar != null) {
            eeVar.dismiss();
            this.h0 = null;
        } else if (!this.g0 && (ug7Var = this.Q) != null && !ug7Var.T3()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, this.P, getContext());
            if (this.W) {
                i = 2131743114;
            } else {
                i = 2131743036;
            }
            String M0 = on6.M0(i, null);
            ee eeVar2 = alertDialog$Builder.a;
            eeVar2.V = M0;
            if (this.W) {
                i2 = 2131743115;
            } else {
                i2 = 2131743037;
            }
            eeVar2.X = on6.M0(i2, null);
            alertDialog$Builder.j(on6.M0(2131751730, null), new wea(this, (byte) 1));
            alertDialog$Builder.g(on6.M0(2131751557, null), new wea(this, (byte) 2));
            this.h0 = eeVar2;
            eeVar2.show();
            TextView textView = (TextView) this.h0.d(-2);
            if (textView != null) {
                m7c.X(textView, j6c.k7, null);
            }
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        window.setWindowAnimations(2131755178);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        la6 la6Var = this.b;
        setContentView(la6Var, layoutParams);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        attributes.gravity = 119;
        attributes.dimAmount = 0.0f;
        int i = attributes.flags & (-3);
        attributes.softInputMode = 48;
        attributes.flags = (-2013069056) | i;
        boolean z = g31.a;
        attributes.flags = i | (-2013060864);
        cm.i2();
        attributes.flags |= 1152;
        window.setAttributes(attributes);
        la6Var.setSystemUiVisibility(1284);
        cm.m3(la6Var, !j6c.I.o());
    }

    @Override
    public final void show() {
        if (cm.N1(getContext())) {
            super.show();
            bf2 bf2Var = this.S;
            if (bf2Var != null) {
                bf2Var.setVisibility(4);
            }
            cm.m2(new tv9(this, bf2Var, (byte) 5), 14.0f);
            this.b0 = true;
            a(true, null);
            io1 io1Var = this.c0;
            if (io1Var != null) {
                cm.f3(io1Var);
                this.c0 = null;
            }
            qy3 qy3Var = this.I;
            if (qy3Var != null) {
                PowerManager.WakeLock wakeLock = qy3Var.h;
                SensorManager sensorManager = qy3Var.a;
                if (!qy3Var.n) {
                    Sensor sensor = qy3Var.f;
                    if (sensor != null) {
                        sensorManager.registerListener(qy3Var, sensor, 30000);
                    }
                    Sensor sensor2 = qy3Var.e;
                    if (sensor2 != null) {
                        sensorManager.registerListener(qy3Var, sensor2, 30000);
                    }
                    Sensor sensor3 = qy3Var.d;
                    if (sensor3 != null) {
                        sensorManager.registerListener(qy3Var, sensor3, 30000);
                    }
                    sensorManager.registerListener(qy3Var, qy3Var.c, 3);
                    if (wakeLock != null && Build.MANUFACTURER.equalsIgnoreCase("samsung")) {
                        wakeLock.acquire();
                    }
                    qy3Var.n = true;
                }
            }
        }
    }
}
