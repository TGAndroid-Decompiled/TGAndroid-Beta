package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.animation.LinearInterpolator;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.RadialProgress2;
public final class y8d implements tf7 {
    public final bf2 a;
    public final bn9 b;
    public final float c;
    public float d;
    public final Paint e = new Paint(1);
    public final ValueAnimator f;
    public final ChatActivityEnterView.RecordCircle g;
    public final int h;
    public final uf7 i;
    public final f6c j;
    public float k;
    public float l;

    public y8d(bf2 bf2Var, ot1 ot1Var, bn9 bn9Var, uf7 uf7Var, f6c f6cVar) {
        this.j = f6cVar;
        this.a = bf2Var;
        this.i = uf7Var;
        this.b = bn9Var;
        bf2Var.setEnterTransitionInProgress(true);
        ChatActivityEnterView.RecordCircle recordCircle = ot1Var.getRecordCircle();
        this.g = recordCircle;
        if (recordCircle != null) {
            this.c = recordCircle.P;
            recordCircle.Q = true;
            recordCircle.R = true;
        }
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, cm.M(12.0f), 0.0f, 0.0f, 0, -16777216, Shader.TileMode.CLAMP));
        this.h = bf2Var.getMessageObject().m1;
        uf7Var.a.add(this);
        uf7Var.a();
        uf7Var.c.invalidate();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f = ofFloat;
        ofFloat.addUpdateListener(new umb(this, uf7Var, (byte) 5));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setDuration(220L);
        ofFloat.addListener(new x8d(this, bf2Var, uf7Var));
        if (bf2Var.getSeekBarWaveform() != null) {
            qfa seekBarWaveform = bf2Var.getSeekBarWaveform();
            seekBarWaveform.v.e(true, 0.0f);
            bf2 bf2Var2 = seekBarWaveform.n;
            if (bf2Var2 != null) {
                bf2Var2.invalidate();
            }
        }
    }

    @Override
    public final void a(final Canvas canvas) {
        float f;
        float x;
        final float y;
        float y2;
        float x2;
        float f2;
        float f3;
        final float f4 = this.d;
        if (f4 > 0.6f) {
            f = 1.0f;
        } else {
            f = f4 / 0.6f;
        }
        ChatActivityEnterView.RecordCircle recordCircle = this.g;
        uf7 uf7Var = this.i;
        if (recordCircle == null) {
            x = 0.0f;
            y = 0.0f;
        } else {
            x = (recordCircle.getX() + recordCircle.N) - uf7Var.getX();
            y = (recordCircle.getY() + recordCircle.O) - uf7Var.getY();
        }
        bf2 bf2Var = this.a;
        int i = bf2Var.getMessageObject().m1;
        int i2 = this.h;
        bn9 bn9Var = this.b;
        if (i != i2) {
            x2 = this.k;
            y2 = this.l;
        } else {
            y2 = (bn9Var.getY() + (bf2Var.getY() + bf2Var.getRadialProgress().a.centerY())) - uf7Var.getY();
            x2 = (bn9Var.getX() + (bf2Var.getX() + bf2Var.getRadialProgress().a.centerX())) - uf7Var.getX();
        }
        this.k = x2;
        this.l = y2;
        float interpolation = i83.f.getInterpolation(f4);
        float interpolation2 = i83.h.getInterpolation(f4);
        final float f5 = (x2 * interpolation2) + ((1.0f - interpolation2) * x);
        float f6 = 1.0f - interpolation;
        final float f7 = (y2 * interpolation) + (y * f6);
        float height = bf2Var.getRadialProgress().a.height() / 2.0f;
        float f8 = (height * interpolation) + (this.c * f6);
        bn9Var.getY();
        uf7Var.getY();
        bn9Var.getMeasuredHeight();
        if (uf7Var.getMeasuredHeight() > 0) {
            uf7Var.getMeasuredHeight();
        }
        int i3 = bf2Var.getRadialProgress().p;
        int i4 = j6c.Je;
        f6c f6cVar = this.j;
        float f9 = f;
        int u0 = j6c.u0(i4, f6cVar);
        if (i3 < 0) {
            i3 = i4;
        }
        int f10 = lq2.f(interpolation, u0, j6c.u0(i3, f6cVar));
        Paint paint = this.e;
        paint.setColor(f10);
        if (recordCircle != null) {
            float f11 = 1.0f - f9;
            gm0 gm0Var = recordCircle.h;
            gm0 gm0Var2 = recordCircle.n;
            f2 = x;
            float interpolation3 = i83.g.getInterpolation(recordCircle.L);
            ChatActivityEnterView chatActivityEnterView = ChatActivityEnterView.this;
            float f12 = chatActivityEnterView.a5;
            if (f12 > 0.7f) {
                f3 = 1.0f;
            } else {
                f3 = f12 / 0.7f;
            }
            int save = canvas.save();
            float f13 = f3;
            float f14 = ((gm0Var2.t * 1.4f) + 0.878f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f11;
            canvas.scale(f14, f14, f5, f7);
            gm0Var2.a(f5, f7, canvas, gm0Var2.d);
            canvas.restoreToCount(save);
            float f15 = ((gm0Var.t * 1.4f) + 0.926f) * chatActivityEnterView.Y4 * f13 * interpolation3 * f11;
            int save2 = canvas.save();
            canvas.scale(f15, f15, f5, f7);
            gm0Var.a(f5, f7, canvas, gm0Var.d);
            canvas.restoreToCount(save2);
        } else {
            f2 = x;
        }
        canvas.drawCircle(f5, f7, f8, paint);
        canvas.save();
        final float f16 = f8 / height;
        canvas.scale(f16, f16, f5, f7);
        final float centerX = f5 - bf2Var.getRadialProgress().a.centerX();
        final float centerY = f7 - bf2Var.getRadialProgress().a.centerY();
        canvas.translate(centerX, centerY);
        bf2Var.getRadialProgress().E = interpolation;
        bf2Var.getRadialProgress().B = false;
        final float f17 = f2;
        bf2Var.D1(canvas, interpolation, new Runnable() {
            @Override
            public final void run() {
                float f18;
                Canvas canvas2;
                Drawable drawable;
                Drawable drawable2;
                Drawable drawable3;
                y8d y8dVar = y8d.this;
                RadialProgress2 radialProgress = y8dVar.a.getRadialProgress();
                Canvas canvas3 = canvas;
                radialProgress.draw(canvas3);
                float f19 = centerX;
                float f20 = centerY;
                canvas3.translate(-f19, -f20);
                float f21 = f16;
                float f22 = 1.0f / f21;
                float f23 = f5;
                float f24 = f7;
                canvas3.scale(f22, f22, f23, f24);
                ChatActivityEnterView.RecordCircle recordCircle2 = y8dVar.g;
                if (recordCircle2 != null) {
                    int i5 = (int) f17;
                    int i6 = (int) y;
                    float f25 = 1.0f - f4;
                    recordCircle2.b();
                    ChatActivityEnterView chatActivityEnterView2 = ChatActivityEnterView.this;
                    boolean z = chatActivityEnterView2.m5;
                    Rect rect = chatActivityEnterView2.K4;
                    Drawable drawable4 = null;
                    if (z) {
                        if (recordCircle2.f != 1.0f) {
                            if (chatActivityEnterView2.g1) {
                                drawable3 = chatActivityEnterView2.H4;
                            } else {
                                drawable3 = chatActivityEnterView2.G4;
                            }
                            drawable4 = drawable3;
                        }
                        drawable2 = chatActivityEnterView2.I4;
                        f18 = f25;
                        canvas2 = canvas3;
                        rect.set(fr1.z(2, i5, drawable2), fr1.y(2, i6, drawable2), fr1.w(2, i5, drawable2), fr1.j(2, i6, drawable2));
                        if (drawable4 != null) {
                            drawable4.setBounds(fr1.z(2, i5, drawable4), fr1.y(2, i6, drawable4), fr1.w(2, i5, drawable4), fr1.j(2, i6, drawable4));
                        }
                    } else {
                        f18 = f25;
                        canvas2 = canvas3;
                        if (chatActivityEnterView2.g1) {
                            drawable = chatActivityEnterView2.H4;
                        } else {
                            drawable = chatActivityEnterView2.G4;
                        }
                        drawable2 = drawable;
                        rect.set(i5 - cm.M(12.0f), i6 - cm.M(12.0f), cm.M(12.0f) + i5, cm.M(12.0f) + i6);
                    }
                    Drawable drawable5 = drawable2;
                    Drawable drawable6 = drawable4;
                    drawable5.setBounds(rect);
                    recordCircle2.k0 = ChatActivityEnterView.RecordCircle.c((recordCircle2.P - cm.M(19.0f)) / Math.max(1.0f, recordCircle2.r - cm.M(19.0f)));
                    canvas3 = canvas2;
                    recordCircle2.d(canvas3, drawable5, drawable6, recordCircle2.f, (int) (255.0f * f18));
                }
                canvas3.scale(f21, f21, f23, f24);
                canvas3.translate(f19, f20);
            }
        });
        bf2Var.getRadialProgress().B = true;
        bf2Var.getRadialProgress().E = 1.0f;
        canvas.restore();
    }
}
