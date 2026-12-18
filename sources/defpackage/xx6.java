package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.BubbleActivity;
public abstract class xx6 extends FrameLayout {
    public boolean H;
    public float I;
    public float J;
    public boolean K;
    public float L;
    public final ArrayList M;
    public final Rect N;
    public final int a;
    public final zrc b;
    public final ju3 c;
    public final h07 d;
    public final nq9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final lc8 x;
    public g4b y;

    public xx6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, h07 h07Var) {
        super(context);
        rr8 rr8Var = (rr8) this;
        kc8 hn4Var = new hn4(rr8Var, (byte) 15);
        this.M = new ArrayList();
        this.N = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        zrc zrcVar = new zrc();
        this.b = zrcVar;
        zrcVar.a = new Object();
        ju3 ju3Var = new ju3("MaskPaint", true);
        this.c = ju3Var;
        this.d = h07Var;
        this.f = bitmap;
        this.h = i2;
        sc8 sc8Var = new sc8(getPaintingSize(), bitmap2, i2, null);
        sc8Var.G = true;
        nq9 nq9Var = new nq9(context, sc8Var, bitmap, null, null);
        this.e = nq9Var;
        nq9Var.setAlpha(0.0f);
        nq9Var.setDelegate(new kn4(rr8Var));
        nq9Var.setUndoStore(zrcVar);
        nq9Var.setQueue(ju3Var);
        nq9Var.setVisibility(4);
        nq9Var.setBrush(new Object());
        nq9Var.setBrushSize(hn4Var.get());
        nq9Var.setColor(-65536);
        addView(nq9Var, zdf.e(-1, -1, 51));
        lc8 lc8Var = new lc8(context);
        this.x = lc8Var;
        lc8Var.b(0.05f, 1.0f);
        lc8Var.setBrushWeight(hn4Var.get());
        lc8Var.setRenderView(nq9Var);
        lc8Var.setValueOverride(hn4Var);
        lc8Var.setTranslationX(-cm.M(18.0f));
        lc8Var.setAlpha(0.0f);
        addView(lc8Var, zdf.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, zdf.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(cm.o());
        textView.setBackground(j6c.c0(j6c.p1(0.15f, -1), 3, -1));
        textView.setPadding(cm.M(28.0f), 0, cm.M(28.0f), 0);
        textView.setText(on6.M0(2131752564, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = wz8.l(frameLayout, textView, zdf.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        xv2.t(l, 1, 15.0f);
        int i3 = j6c.ig;
        w2a c0 = j6c.c0(j6c.p1(0.15f, j6c.v0(null, i3, false)), 3, -1);
        i7c K = m7c.K(0.15f, i3);
        l.setBackground(c0);
        m7c.j(l, c0, null, K, null);
        l.setPadding(cm.M(28.0f), 0, cm.M(28.0f), 0);
        l.setText(on6.M0(2131745550, null).toUpperCase());
        m7c.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, zdf.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private g4b getPaintingSize() {
        float f;
        float f2;
        g4b g4bVar = this.y;
        if (g4bVar != null) {
            return g4bVar;
        }
        Bitmap bitmap = this.f;
        g4b g4bVar2 = new g4b(bitmap.getWidth(), bitmap.getHeight());
        g4bVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        g4bVar2.b = floor;
        if (floor > 1280.0f) {
            g4bVar2.b = 1280.0f;
            g4bVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = g4bVar2;
        return g4bVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        nq9 nq9Var = this.e;
        float translationX = ((x - nq9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / nq9Var.getScaleX();
        float y = ((motionEvent.getY() - nq9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / nq9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-nq9Var.getRotation());
        double d2 = y;
        float measuredWidth = (nq9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (nq9Var.getMeasuredHeight() / 2.0f) + ((float) wz8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        nq9Var.e(obtain);
        obtain.recycle();
    }

    public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        float f8;
        float f9;
        float f10;
        this.I = f2;
        float f11 = 0.0f + f3;
        this.J = f11;
        float f12 = 1.0f;
        nq9 nq9Var = this.e;
        h07 h07Var = this.d;
        if (h07Var != null) {
            float f13 = h07Var.c * 1.0f;
            int measuredWidth = nq9Var.getMeasuredWidth();
            int measuredHeight = nq9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = h07Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (h07Var.e * f9)), f6 / ((int) (h07Var.f * f10)));
                f7 = f13 * max;
                float C = cyb.C(h07Var.a, measuredWidth, f, max);
                float f14 = h07Var.c;
                f2 += C * f14;
                f11 += h07Var.b * measuredHeight * f * max * f14;
                f8 = h07Var.d + i + f4;
            } else {
                return;
            }
        } else {
            f7 = this.L * 1.0f;
            f8 = f4;
        }
        float f15 = f * f7;
        if (!Float.isNaN(f15)) {
            f12 = f15;
        }
        nq9Var.setScaleX(f12);
        nq9Var.setScaleY(f12);
        nq9Var.setTranslationX(f2);
        nq9Var.setTranslationY(f11);
        nq9Var.setRotation(f8);
        nq9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        h07 h07Var;
        int i = 0;
        if (view == this.e && (h07Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = cm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = h07Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * h07Var.e)) / h07Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * h07Var.f)) / h07Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.I;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - cm.M(48.0f))) - scaleY) / 2.0f) + cm.M(8.0f) + i + this.J;
            canvas.clipRect(Math.max(0.0f, ceil), Math.max(0.0f, additionalBottom), Math.min(ceil + scaleX, getMeasuredWidth()), Math.min(getMeasuredHeight(), additionalBottom + scaleY));
            i = 1;
        }
        boolean drawChild = super.drawChild(canvas, view, j);
        if (i != 0) {
            canvas.restore();
        }
        return drawChild;
    }

    public int getAdditionalBottom() {
        return 0;
    }

    public int getAdditionalTop() {
        return 0;
    }

    public Bitmap getBitmap() {
        Bitmap c = this.e.c(false, false);
        int i = this.h;
        if (i != 0) {
            int width = c.getWidth();
            int height = c.getHeight();
            if ((i / 90) % 2 != 0) {
                width = c.getHeight();
                height = c.getWidth();
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            canvas.translate(width / 2.0f, height / 2.0f);
            canvas.rotate(-i);
            RectF rectF = cm.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public nq9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = cm.a;
        }
        nq9 nq9Var = this.e;
        int ceil = (int) Math.ceil((i5 - nq9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - nq9Var.getMeasuredHeight()) / 2;
        nq9Var.layout(ceil, measuredHeight, nq9Var.getMeasuredWidth() + ceil, nq9Var.getMeasuredHeight() + measuredHeight);
        FrameLayout frameLayout = this.r;
        frameLayout.layout(0, i6 - frameLayout.getMeasuredHeight(), frameLayout.getMeasuredWidth(), i6);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        float f2;
        this.K = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = cm.q.y;
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            f2 = bitmap.getWidth();
            f = bitmap.getHeight();
        } else {
            f = size2;
            f2 = size;
        }
        float f3 = size;
        float floor = (float) Math.floor((f3 * f) / f2);
        float f4 = i3;
        if (floor > f4) {
            f3 = (float) Math.floor((f2 * f4) / f);
            floor = f4;
        }
        this.e.measure(View.MeasureSpec.makeMeasureSpec((int) f3, 1073741824), View.MeasureSpec.makeMeasureSpec((int) floor, 1073741824));
        this.L = 1.0f;
        measureChild(this.x, i, i2);
        measureChild(this.r, i, i2);
        this.K = false;
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.M;
            arrayList.clear();
            Rect rect = this.N;
            arrayList.add(rect);
            int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, cm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            setSystemGestureExclusionRects(arrayList);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.K) {
            return;
        }
        super.requestLayout();
    }

    public void setEraser(boolean z) {
        ?? r2;
        if (this.H == z) {
            return;
        }
        this.H = z;
        if (z) {
            r2 = new Object();
        } else {
            r2 = new Object();
        }
        this.e.setBrush(r2);
    }
}
