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
public abstract class yr6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final zic b;
    public final rr3 c;
    public final iu6 d;
    public final lj9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final r58 x;
    public ewa y;

    public yr6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, iu6 iu6Var) {
        super(context);
        uk8 uk8Var = (uk8) this;
        q58 vl4Var = new vl4(uk8Var, (byte) 15);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        zic zicVar = new zic();
        this.b = zicVar;
        zicVar.a = new oef((byte) 21);
        rr3 rr3Var = new rr3("MaskPaint", true);
        this.c = rr3Var;
        this.d = iu6Var;
        this.f = bitmap;
        this.h = i2;
        y58 y58Var = new y58(getPaintingSize(), bitmap2, i2, null);
        y58Var.G = true;
        lj9 lj9Var = new lj9(context, y58Var, bitmap, null, null);
        this.e = lj9Var;
        lj9Var.setAlpha(0.0f);
        lj9Var.setDelegate(new t64(uk8Var));
        lj9Var.setUndoStore(zicVar);
        lj9Var.setQueue(rr3Var);
        lj9Var.setVisibility(4);
        lj9Var.setBrush(new Object());
        lj9Var.setBrushSize(vl4Var.get());
        lj9Var.setColor(-65536);
        addView(lj9Var, x2f.e(-1, -1, 51));
        r58 r58Var = new r58(context);
        this.x = r58Var;
        r58Var.b(0.05f, 1.0f);
        r58Var.setBrushWeight(vl4Var.get());
        r58Var.setRenderView(lj9Var);
        r58Var.setValueOverride(vl4Var);
        r58Var.setTranslationX(-bm.M(18.0f));
        r58Var.setAlpha(0.0f);
        addView(r58Var, x2f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, x2f.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(bm.o());
        textView.setBackground(vxb.c0(vxb.p1(0.15f, -1), 3, -1));
        textView.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
        textView.setText(fi6.M0(2131752564, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = zs8.l(frameLayout, textView, x2f.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        zu2.r(l, 1, 15.0f);
        int i3 = vxb.ig;
        tv9 c0 = vxb.c0(vxb.p1(0.15f, vxb.v0(null, i3, false)), 3, -1);
        tyb K = xyb.K(0.15f, i3);
        l.setBackground(c0);
        xyb.j(l, c0, null, K, null);
        l.setPadding(bm.M(28.0f), 0, bm.M(28.0f), 0);
        l.setText(fi6.M0(2131745586, null).toUpperCase());
        xyb.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, x2f.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private ewa getPaintingSize() {
        float f;
        float f2;
        ewa ewaVar = this.y;
        if (ewaVar != null) {
            return ewaVar;
        }
        Bitmap bitmap = this.f;
        ewa ewaVar2 = new ewa(bitmap.getWidth(), bitmap.getHeight());
        ewaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        ewaVar2.b = floor;
        if (floor > 1280.0f) {
            ewaVar2.b = 1280.0f;
            ewaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = ewaVar2;
        return ewaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        lj9 lj9Var = this.e;
        float translationX = ((x - lj9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / lj9Var.getScaleX();
        float y = ((motionEvent.getY() - lj9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / lj9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-lj9Var.getRotation());
        double d2 = y;
        float measuredWidth = (lj9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (lj9Var.getMeasuredHeight() / 2.0f) + ((float) zs8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        lj9Var.e(obtain);
        obtain.recycle();
    }

    public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
        float f7;
        float f8;
        float f9;
        float f10;
        this.F = f2;
        float f11 = 0.0f + f3;
        this.G = f11;
        float f12 = 1.0f;
        lj9 lj9Var = this.e;
        iu6 iu6Var = this.d;
        if (iu6Var != null) {
            float f13 = iu6Var.c * 1.0f;
            int measuredWidth = lj9Var.getMeasuredWidth();
            int measuredHeight = lj9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = iu6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (iu6Var.e * f9)), f6 / ((int) (iu6Var.f * f10)));
                f7 = f13 * max;
                float B = c4c.B(iu6Var.a, measuredWidth, f, max);
                float f14 = iu6Var.c;
                f2 += B * f14;
                f11 += iu6Var.b * measuredHeight * f * max * f14;
                f8 = iu6Var.d + i + f4;
            } else {
                return;
            }
        } else {
            f7 = this.I * 1.0f;
            f8 = f4;
        }
        float f15 = f * f7;
        if (!Float.isNaN(f15)) {
            f12 = f15;
        }
        lj9Var.setScaleX(f12);
        lj9Var.setScaleY(f12);
        lj9Var.setTranslationX(f2);
        lj9Var.setTranslationY(f11);
        lj9Var.setRotation(f8);
        lj9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        iu6 iu6Var;
        int i = 0;
        if (view == this.e && (iu6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = bm.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = iu6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * iu6Var.e)) / iu6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * iu6Var.f)) / iu6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.F;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - bm.M(48.0f))) - scaleY) / 2.0f) + bm.M(8.0f) + i + this.G;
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
            RectF rectF = bm.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public lj9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = bm.a;
        }
        lj9 lj9Var = this.e;
        int ceil = (int) Math.ceil((i5 - lj9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - lj9Var.getMeasuredHeight()) / 2;
        lj9Var.layout(ceil, measuredHeight, lj9Var.getMeasuredWidth() + ceil, lj9Var.getMeasuredHeight() + measuredHeight);
        FrameLayout frameLayout = this.r;
        frameLayout.layout(0, i6 - frameLayout.getMeasuredHeight(), frameLayout.getMeasuredWidth(), i6);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        float f;
        float f2;
        this.H = true;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        int i3 = bm.q.y;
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
        this.I = 1.0f;
        measureChild(this.x, i, i2);
        measureChild(this.r, i, i2);
        this.H = false;
        if (Build.VERSION.SDK_INT >= 29) {
            ArrayList arrayList = this.J;
            arrayList.clear();
            Rect rect = this.K;
            arrayList.add(rect);
            int measuredHeight = (int) (getMeasuredHeight() * 0.3f);
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, bm.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
            setSystemGestureExclusionRects(arrayList);
        }
    }

    @Override
    public final void requestLayout() {
        if (this.H) {
            return;
        }
        super.requestLayout();
    }

    public void setEraser(boolean z) {
        ?? r2;
        if (this.E == z) {
            return;
        }
        this.E = z;
        if (z) {
            r2 = new Object();
        } else {
            r2 = new Object();
        }
        this.e.setBrush(r2);
    }
}
