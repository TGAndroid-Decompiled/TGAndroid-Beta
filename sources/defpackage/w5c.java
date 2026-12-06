package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class w5c {
    public final int a;
    public final View b;
    public final nvb c;
    public final boolean d;
    public hsb e;
    public final ImageReceiver g;
    public jm h;
    public ur4 i;
    public int k;
    public int l;
    public boolean m;
    public boolean n;
    public final Paint o;
    private final Path p;
    public final RectF q;
    public final z51 r;
    public Runnable s;
    public long t;
    public final uc0 f = new uc0((nvb) null);
    private final Path j = new Path();

    public w5c(int i, View view, nvb nvbVar, boolean z) {
        Paint paint = new Paint(1);
        this.o = paint;
        Path path = new Path();
        this.p = path;
        this.q = new RectF();
        this.a = i;
        this.b = view;
        this.c = nvbVar;
        this.d = z;
        this.r = new z51(view);
        this.g = new ImageReceiver(view);
        path.rewind();
        path.moveTo(-ul.M(1.75f), -ul.M(4.0f));
        path.lineTo(ul.M(1.75f), 0.0f);
        path.lineTo(-ul.M(1.75f), ul.M(4.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a() {
        this.g.I();
        jm jmVar = this.h;
        if (jmVar != null) {
            jmVar.b(this.b);
        }
    }

    public final void b() {
        this.g.K();
        jm jmVar = this.h;
        if (jmVar != null) {
            jmVar.o(this.b);
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        int i2;
        hsb hsbVar = this.e;
        if (hsbVar != null) {
            hsbVar.p = i - ul.M(144.66f);
            float j = this.e.j() + ul.M(48.66f);
            float f7 = i;
            float f8 = (f7 - j) / 2.0f;
            int i3 = this.l;
            int i4 = (int) j;
            boolean z2 = this.d;
            if (i3 == i4 && this.k == i && this.n == z && this.m == z2) {
                f6 = j;
                f5 = 2.0f;
            } else {
                this.j.rewind();
                RectF rectF = ul.P;
                rectF.set(f8, ul.M(4.5f), f8 + j, ul.M(28.5f));
                if (z) {
                    f5 = 2.0f;
                    this.j.addRoundRect(rectF, ul.M(12.0f), ul.M(12.0f), Path.Direction.CW);
                } else {
                    f5 = 2.0f;
                }
                if (z2) {
                    float f9 = f7 / f5;
                    float f10 = 1.833f;
                    float M = f9 - ul.M(1.833f);
                    while (M > 0.0f) {
                        RectF rectF2 = ul.P;
                        rectF2.set(M - ul.M(3.66f), ul.M(15.5f), M, ul.M(17.5f));
                        this.j.addRoundRect(rectF2, ul.M(1.0f), ul.M(1.0f), Path.Direction.CW);
                        M -= ul.M(8.33f);
                        f10 = f10;
                        f7 = f7;
                        j = j;
                    }
                    float f11 = f7;
                    f6 = j;
                    int M2 = ul.M(f10);
                    while (true) {
                        f9 += M2;
                        if (f9 >= f11) {
                            break;
                        }
                        RectF rectF3 = ul.P;
                        rectF3.set(f9, ul.M(15.5f), ul.M(3.66f) + f9, ul.M(17.5f));
                        this.j.addRoundRect(rectF3, ul.M(1.0f), ul.M(1.0f), Path.Direction.CW);
                        M2 = ul.M(8.33f);
                    }
                } else {
                    f6 = j;
                }
                this.l = i4;
                this.k = i;
                this.m = z2;
                this.n = z;
            }
            canvas.save();
            float f12 = f / f5;
            canvas.translate(f12, f2);
            nvb nvbVar = this.c;
            Paint V0 = svb.V0("paintChatActionBackground", nvbVar);
            int alpha = V0.getAlpha();
            V0.setAlpha((int) (alpha * f4 * f3));
            canvas.drawPath(this.j, V0);
            V0.setAlpha(alpha);
            if (nvbVar != null ? nvbVar.h() : svb.d1()) {
                Paint V02 = svb.V0("paintChatActionBackgroundDarken", nvbVar);
                int alpha2 = V02.getAlpha();
                V02.setAlpha((int) (alpha2 * f4 * f3));
                canvas.drawPath(this.j, V02);
                V02.setAlpha(alpha2);
            }
            canvas.restore();
            float f13 = f12 + f8;
            float f14 = f13 + f6;
            this.q.set(f13 - ul.M(4.0f), f2 - ul.M(4.0f), ul.M(4.0f) + f14, ul.M(32.0f) + f2);
            if (z) {
                jm jmVar = this.h;
                if (jmVar != null) {
                    jmVar.setBounds((int) (ul.M(2.66f) + f13), (int) (ul.M(6.5f) + f2), (int) (ul.M(22.66f) + f13), (int) (ul.M(26.5f) + f2));
                    this.h.setAlpha((int) (255.0f * f4));
                    this.h.draw(canvas);
                } else {
                    ur4 ur4Var = this.i;
                    if (ur4Var != null) {
                        ur4Var.a(svb.w0(svb.v8, nvbVar));
                    }
                    ImageReceiver imageReceiver = this.g;
                    imageReceiver.i0(ul.M(2.66f) + f13, ul.M(6.5f) + f2, ul.M(20.0f), ul.M(20.0f));
                    imageReceiver.setAlpha(f4);
                    imageReceiver.h(canvas, null);
                }
                if (svb.i1(nvbVar)) {
                    i2 = svb.za;
                } else {
                    i2 = svb.Zc;
                }
                int w0 = svb.w0(i2, nvbVar);
                this.e.c(f13 + ul.M(27.66f), ul.M(16.5f) + f2, f4, w0, canvas);
                canvas.save();
                canvas.translate(f14 - ul.M(11.25f), ul.M(16.5f) + f2);
                int r1 = svb.r1(0.75f * f4, w0);
                Paint paint = this.o;
                paint.setColor(r1);
                paint.setStrokeWidth(ul.M(1.66f));
                canvas.drawPath(this.p, paint);
                canvas.restore();
            }
        }
    }

    public final boolean d(android.view.MotionEvent r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w5c.d(android.view.MotionEvent, boolean):boolean");
    }

    public final boolean e(k97 k97Var) {
        jm jmVar = this.h;
        View view = this.b;
        hsb hsbVar = null;
        if (jmVar != null) {
            jmVar.o(view);
            this.h = null;
        }
        this.l = 0;
        this.t = 0L;
        this.i = null;
        if (k97Var == null) {
            this.e = null;
            this.t = 0L;
        } else {
            int i = this.a;
            boolean p0 = se2.p0(qh7.s1(i).M0(Long.valueOf(-k97.B0(k97Var.k))));
            ImageReceiver imageReceiver = this.g;
            if (p0) {
                imageReceiver.q0(ul.M(10.0f));
                long v1 = k97.v1(k97Var.k);
                TLObject b2 = qh7.s1(i).b2(v1);
                this.t = v1;
                if (b2 == null) {
                    this.e = null;
                    return false;
                }
                uc0 uc0Var = this.f;
                uc0Var.k(b2);
                imageReceiver.U(b2, uc0Var, null);
                hsbVar = new hsb(ai3.l(b2), 14.0f, ul.o());
                this.e = hsbVar;
            } else {
                imageReceiver.q0(0);
                long Z1 = k97Var.Z1();
                this.t = Z1;
                TLRPC.TL_forumTopic f = qh7.s1(i).j4.f(-k97.B0(k97Var.k), Z1);
                if (f == null) {
                    this.e = null;
                    return false;
                }
                if (Z1 == 1) {
                    ur4 d = vr4.d(view.getContext(), 0.75f, svb.w0(svb.v8, this.c), false);
                    this.i = d;
                    imageReceiver.g0(d);
                } else if (f.icon_emoji_id != 0) {
                    this.h = new jm(0, i, f.icon_emoji_id);
                    imageReceiver.K();
                    this.h.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                } else {
                    imageReceiver.g0(vr4.f(f));
                }
                hsbVar = new hsb(f.title, 14.0f, ul.o());
                this.e = hsbVar;
            }
        }
        if (hsbVar == null) {
            return false;
        }
        return true;
    }
}
