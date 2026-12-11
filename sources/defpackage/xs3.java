package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
public final class xs3 extends View implements nu7, bwb {
    public boolean E;
    public int F;
    public final Paint a;
    public final Paint b;
    public final int c;
    public final ArrayList d;
    public float e;
    public float f;
    public float h;
    public final ImageReceiver n;
    public final ImageReceiver r;
    public final z99 s;
    public final z99 w;
    public boolean x;
    public int y;

    public xs3(Context context, int i) {
        super(context);
        this.a = new Paint(1);
        this.b = new Paint(1);
        this.d = new ArrayList();
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.n = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.r = imageReceiver2;
        this.c = i;
        imageReceiver.y = true;
        imageReceiver2.y = true;
        z99 z99Var = new z99(2131624005, am.M(28.0f), am.M(28.0f), true, null);
        this.s = z99Var;
        z99 z99Var2 = new z99(2131624004, am.M(28.0f), am.M(28.0f), true, null);
        this.w = z99Var2;
        imageReceiver.g0(z99Var);
        imageReceiver2.g0(z99Var2);
        imageReceiver.M(1);
        z99Var.G(1);
        z99Var.start();
    }

    public final void a() {
        ArrayList arrayList;
        int i = this.c;
        ArrayList arrayList2 = us3.q(i).H;
        HashMap hashMap = new HashMap();
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            hashMap.put(((ws3) arrayList.get(i2)).c, (ws3) arrayList.get(i2));
            us3.q(i).v((ss3) arrayList.get(i2));
            i2++;
        }
        arrayList.clear();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            String T0 = ((ca7) arrayList2.get(i3)).T0();
            if (gf4.H(i).U(T0)) {
                ws3 ws3Var = (ws3) hashMap.get(T0);
                if (ws3Var == null) {
                    ws3Var = new ws3(this, T0);
                }
                us3.q(i).a(T0, null, ws3Var);
                arrayList.add(ws3Var);
            }
        }
        if (arrayList.size() == 0 && !this.E) {
            if (us3.q(i).J.size() > 0) {
                this.e = 1.0f;
                this.f = 1.0f;
                this.x = true;
                return;
            }
            this.e = 0.0f;
            this.f = 0.0f;
            this.x = false;
        }
    }

    public final void b() {
        float f;
        zk7.a0(this.c);
        int i = 0;
        long j = 0;
        long j2 = 0;
        while (true) {
            ArrayList arrayList = this.d;
            if (i >= arrayList.size()) {
                break;
            }
            j += ((ws3) arrayList.get(i)).a;
            j2 += ((ws3) arrayList.get(i)).b;
            i++;
        }
        float f2 = 1.0f;
        if (j == 0) {
            this.e = 1.0f;
            f = 1.0f;
        } else {
            f = ((float) j2) / ((float) j);
            this.e = f;
        }
        if (f > 1.0f) {
            this.e = 1.0f;
        } else {
            f2 = 0.0f;
            if (f < 0.0f) {
                this.e = 0.0f;
            } else {
                f2 = f;
            }
        }
        this.h = ((f2 - this.f) * 16.0f) / 150.0f;
        invalidate();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.g5) {
            a();
            b();
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        ru7.f(this.c).b(this, ru7.g5);
        this.n.I();
        this.r.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = 0;
        while (true) {
            ArrayList arrayList = this.d;
            int size = arrayList.size();
            int i2 = this.c;
            if (i < size) {
                us3.q(i2).v((ss3) arrayList.get(i));
                i++;
            } else {
                arrayList.clear();
                ru7.f(i2).n(this, ru7.g5);
                this.n.K();
                this.r.K();
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getAlpha() != 0.0f) {
            int i = this.y;
            int i2 = jwb.v8;
            int x0 = jwb.x0(null, i2, false);
            ImageReceiver imageReceiver = this.r;
            ImageReceiver imageReceiver2 = this.n;
            Paint paint = this.a;
            Paint paint2 = this.b;
            if (i != x0) {
                this.y = jwb.x0(null, i2, false);
                paint.setColor(jwb.x0(null, i2, false));
                paint2.setColor(jwb.x0(null, i2, false));
                int x02 = jwb.x0(null, i2, false);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                imageReceiver2.p1 = new PorterDuffColorFilter(x02, mode);
                imageReceiver.p1 = new PorterDuffColorFilter(jwb.x0(null, i2, false), mode);
                paint2.setAlpha(100);
            }
            float f = this.f;
            float f2 = this.e;
            if (f != f2) {
                float f3 = this.h;
                float f4 = f + f3;
                this.f = f4;
                if (f3 > 0.0f && f4 > f2) {
                    this.f = f2;
                } else if (f3 < 0.0f && f4 < f2) {
                    this.f = f2;
                } else {
                    invalidate();
                }
            }
            int M = am.M(8.0f);
            float M2 = am.M(1.0f);
            float M3 = am.M(16.0f);
            RectF rectF = am.P;
            float measuredHeight = M + (getMeasuredHeight() / 2);
            float f5 = measuredHeight - M2;
            float f6 = measuredHeight + M2;
            rectF.set(M3, f5, getMeasuredWidth() - M3, f6);
            canvas.drawRoundRect(rectF, M2, M2, paint2);
            rectF.set(M3, f5, ((getMeasuredWidth() - (2.0f * M3)) * this.f) + M3, f6);
            canvas.drawRoundRect(rectF, M2, M2, paint);
            canvas.save();
            canvas.clipRect(0.0f, 0.0f, getMeasuredWidth(), f5);
            if (this.e != 1.0f) {
                this.x = false;
            }
            if (this.x) {
                imageReceiver.h(canvas, null);
            } else {
                imageReceiver2.h(canvas, null);
            }
            if (this.e == 1.0f && !this.x && this.s.b0 == 0) {
                z99 z99Var = this.w;
                z99Var.J(0, false, false);
                z99Var.start();
                this.x = true;
            }
            canvas.restore();
            if (getAlpha() != 0.0f) {
                this.E = true;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
        int M = am.M(15.0f);
        float f = M;
        int i3 = M << 1;
        this.n.i0(f, f, getMeasuredWidth() - i3, getMeasuredHeight() - i3);
        this.r.i0(f, f, getMeasuredWidth() - i3, getMeasuredHeight() - i3);
    }

    @Override
    public void setAlpha(float f) {
        if (f == 0.0f) {
            this.E = false;
        }
        super.setAlpha(f);
    }

    @Override
    public void setVisibility(int i) {
        if (i != 0) {
            this.E = false;
        }
        super.setVisibility(i);
    }

    @Override
    public final void updateColors() {
        z99 z99Var;
        z99 z99Var2 = this.s;
        if (z99Var2 != null && (z99Var = this.w) != null) {
            int x0 = jwb.x0(null, jwb.v8, false);
            if (x0 != this.F || z99Var2.getColorFilter() == null) {
                this.F = x0;
                z99Var2.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC_IN));
                z99Var.setColorFilter(new PorterDuffColorFilter(x0, PorterDuff.Mode.SRC));
                invalidate();
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
