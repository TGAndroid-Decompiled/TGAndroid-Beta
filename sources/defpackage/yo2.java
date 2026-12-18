package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;
public final class yo2 {
    public int a;
    public final hn b;
    public final ImageReceiver c;
    public xo2 d;
    public TextureView e;
    public boolean f;
    public oo2 h;
    public boolean m;
    public aqb n;
    public ValueAnimator o;
    public final zo2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public yo2(zo2 zo2Var) {
        this.p = zo2Var;
        this.b = new hn(zo2Var, 0L, 1200L, i83.g);
        this.c = new ImageReceiver(zo2Var);
    }

    public final void a(aqb aqbVar) {
        String str;
        float f;
        xo2 xo2Var = this.d;
        if (xo2Var != null) {
            xo2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            cm.E2(textureView);
            this.e = null;
        }
        this.f = false;
        this.n = aqbVar;
        StringBuilder sb = new StringBuilder();
        Point point = cm.q;
        sb.append((int) Math.ceil(point.x / cm.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / cm.p));
        if (aqbVar != null && aqbVar.K) {
            str = "_g";
        } else {
            str = "";
        }
        String k = y40.k(sb, str, "_exif");
        aqb aqbVar2 = this.n;
        zo2 zo2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (aqbVar2 == null) {
            imageReceiver.f();
        } else if (aqbVar2.K) {
            Bitmap bitmap = aqbVar2.M0;
            if (bitmap != null) {
                imageReceiver.e0(bitmap);
            } else {
                Bitmap bitmap2 = aqbVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.e0(bitmap2);
                } else {
                    String str2 = aqbVar2.N;
                    if (str2 != null) {
                        imageReceiver.d0(str2, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(zo2Var.getContext());
            this.e = textureView2;
            zo2Var.addView(textureView2);
            xo2 xo2Var2 = new xo2(this, (byte) 0);
            this.d = xo2Var2;
            xo2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            xo2 xo2Var3 = this.d;
            if (!zo2Var.z0) {
                aqb aqbVar3 = this.n;
                if (!aqbVar3.Y && zo2Var.r0) {
                    f = aqbVar3.P;
                    xo2Var3.setVolume(f);
                    if (!zo2Var.r0 && !zo2Var.u0) {
                        this.d.pause();
                    } else {
                        this.d.play();
                    }
                }
            }
            f = 0.0f;
            xo2Var3.setVolume(f);
            if (!zo2Var.r0) {
            }
            this.d.play();
        } else {
            imageReceiver.d0(aqbVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        zo2Var.invalidate();
    }

    public final void b(oo2 oo2Var, boolean z) {
        oo2 oo2Var2 = this.h;
        if (oo2Var != null) {
            this.h = oo2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        zo2 zo2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (!z2) {
                zo2Var.k(rectF2, oo2Var);
            } else {
                cm.Y1(this.l, rectF2, rectF, rectF2);
            }
            if (oo2Var == null) {
                zo2Var.k(rectF, oo2Var2);
            } else {
                zo2Var.j(rectF, oo2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new wf0(this, (byte) 2));
            this.o.addListener(new bk2(this, (byte) 2));
            this.o.setInterpolator(i83.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            zo2Var.j(rectF, oo2Var);
            this.l = 1.0f;
        }
        zo2Var.invalidate();
        this.i = true;
    }
}
