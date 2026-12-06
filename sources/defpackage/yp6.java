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
public abstract class yp6 extends FrameLayout {
    public boolean E;
    public float F;
    public float G;
    public boolean H;
    public float I;
    public final ArrayList J;
    public final Rect K;
    public final int a;
    public final xgc b;
    public final br3 c;
    public final us6 d;
    public final ph9 e;
    public final Bitmap f;
    public final int h;
    public final boolean n;
    public final FrameLayout r;
    public final TextView s;
    public final TextView w;
    public final t38 x;
    public fua y;

    public yp6(Context context, int i, Bitmap bitmap, Bitmap bitmap2, int i2, us6 us6Var) {
        super(context);
        yi8 yi8Var = (yi8) this;
        s38 xu4Var = new xu4(yi8Var, (byte) 11);
        this.J = new ArrayList();
        this.K = new Rect();
        this.a = i;
        this.n = context instanceof BubbleActivity;
        xgc xgcVar = new xgc();
        this.b = xgcVar;
        xgcVar.a = new lcf((byte) 21);
        br3 br3Var = new br3("MaskPaint", true);
        this.c = br3Var;
        this.d = us6Var;
        this.f = bitmap;
        this.h = i2;
        a48 a48Var = new a48(getPaintingSize(), bitmap2, i2, null);
        a48Var.G = true;
        ph9 ph9Var = new ph9(context, a48Var, bitmap, null, null);
        this.e = ph9Var;
        ph9Var.setAlpha(0.0f);
        ph9Var.setDelegate(new pm4(yi8Var));
        ph9Var.setUndoStore(xgcVar);
        ph9Var.setQueue(br3Var);
        ph9Var.setVisibility(4);
        ph9Var.setBrush(new Object());
        ph9Var.setBrushSize(xu4Var.get());
        ph9Var.setColor(-65536);
        addView(ph9Var, n0f.e(-1, -1, 51));
        t38 t38Var = new t38(context);
        this.x = t38Var;
        t38Var.b(0.05f, 1.0f);
        t38Var.setBrushWeight(xu4Var.get());
        t38Var.setRenderView(ph9Var);
        t38Var.setValueOverride(xu4Var);
        t38Var.setTranslationX(-ul.M(18.0f));
        t38Var.setAlpha(0.0f);
        addView(t38Var, n0f.c(-1.0f, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.r = frameLayout;
        frameLayout.setAlpha(0.0f);
        frameLayout.setVisibility(8);
        addView(frameLayout, n0f.e(-1, 44, 80));
        TextView textView = new TextView(context);
        this.s = textView;
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(ul.o());
        textView.setBackground(svb.f0(svb.r1(0.15f, -1), 3, -1));
        textView.setPadding(ul.M(28.0f), 0, ul.M(28.0f), 0);
        textView.setText(fg6.M0(2131752563, null).toUpperCase());
        textView.setTextColor(-1);
        textView.setGravity(17);
        TextView l = er8.l(frameLayout, textView, n0f.d(-2, 44.0f, 3, -8.0f, 0.0f, 0.0f, 0.0f), context);
        this.w = l;
        gu2.s(l, 1, 15.0f);
        int i3 = svb.og;
        kg0 f0 = svb.f0(svb.r1(0.15f, svb.x0(null, i3, false)), 3, -1);
        mwb K = qwb.K(0.15f, i3);
        l.setBackground(f0);
        qwb.j(l, f0, null, K, null);
        l.setPadding(ul.M(28.0f), 0, ul.M(28.0f), 0);
        l.setText(fg6.M0(2131745619, null).toUpperCase());
        qwb.X(l, i3, null);
        l.setGravity(17);
        frameLayout.addView(l, n0f.d(-2, 44.0f, 5, 0.0f, 0.0f, -8.0f, 0.0f));
    }

    private fua getPaintingSize() {
        float f;
        float f2;
        fua fuaVar = this.y;
        if (fuaVar != null) {
            return fuaVar;
        }
        Bitmap bitmap = this.f;
        fua fuaVar2 = new fua(bitmap.getWidth(), bitmap.getHeight());
        fuaVar2.a = 1280.0f;
        float floor = (float) Math.floor((1280.0f * f2) / f);
        fuaVar2.b = floor;
        if (floor > 1280.0f) {
            fuaVar2.b = 1280.0f;
            fuaVar2.a = (float) Math.floor((1280.0f * f) / f2);
        }
        this.y = fuaVar2;
        return fuaVar2;
    }

    public final void a(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        ph9 ph9Var = this.e;
        float translationX = ((x - ph9Var.getTranslationX()) - (getMeasuredWidth() / 2.0f)) / ph9Var.getScaleX();
        float y = ((motionEvent.getY() - ph9Var.getTranslationY()) - (getMeasuredHeight() / 2.0f)) / ph9Var.getScaleY();
        double d = translationX;
        double radians = (float) Math.toRadians(-ph9Var.getRotation());
        double d2 = y;
        float measuredWidth = (ph9Var.getMeasuredWidth() / 2.0f) + ((float) ((Math.cos(radians) * d) - (Math.sin(radians) * d2)));
        float measuredHeight = (ph9Var.getMeasuredHeight() / 2.0f) + ((float) er8.d(radians, d2, Math.sin(radians) * d));
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.setLocation(measuredWidth, measuredHeight);
        ph9Var.e(obtain);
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
        ph9 ph9Var = this.e;
        us6 us6Var = this.d;
        if (us6Var != null) {
            float f13 = us6Var.c * 1.0f;
            int measuredWidth = ph9Var.getMeasuredWidth();
            int measuredHeight = ph9Var.getMeasuredHeight();
            if (measuredWidth != 0 && measuredHeight != 0) {
                int i = us6Var.k;
                if (i == 90 || i == 270) {
                    measuredHeight = measuredWidth;
                    measuredWidth = measuredHeight;
                }
                float max = Math.max(f5 / ((int) (us6Var.e * f9)), f6 / ((int) (us6Var.f * f10)));
                f7 = f13 * max;
                float C = pvb.C(us6Var.a, measuredWidth, f, max);
                float f14 = us6Var.c;
                f2 += C * f14;
                f11 += us6Var.b * measuredHeight * f * max * f14;
                f8 = us6Var.d + i + f4;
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
        ph9Var.setScaleX(f12);
        ph9Var.setScaleY(f12);
        ph9Var.setTranslationX(f2);
        ph9Var.setTranslationY(f11);
        ph9Var.setRotation(f8);
        ph9Var.invalidate();
        invalidate();
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        us6 us6Var;
        int i = 0;
        if (view == this.e && (us6Var = this.d) != null) {
            canvas.save();
            if (!this.n) {
                i = ul.m;
            }
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int i2 = us6Var.k;
            if (i2 == 90 || i2 == 270) {
                measuredHeight = measuredWidth;
                measuredWidth = measuredHeight;
            }
            int scaleX = (int) ((view.getScaleX() * (measuredWidth * us6Var.e)) / us6Var.c);
            int scaleY = (int) ((view.getScaleY() * (measuredHeight * us6Var.f)) / us6Var.c);
            float ceil = ((float) Math.ceil((getMeasuredWidth() - scaleX) / 2.0f)) + this.F;
            float additionalBottom = (((getAdditionalBottom() + ((getMeasuredHeight() - currentActionBarHeight) - ul.M(48.0f))) - scaleY) / 2.0f) + ul.M(8.0f) + i + this.G;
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
            RectF rectF = ul.P;
            rectF.set((-c.getWidth()) / 2.0f, (-c.getHeight()) / 2.0f, c.getWidth() / 2.0f, c.getHeight() / 2.0f);
            canvas.drawBitmap(c, (Rect) null, rectF, new Paint(3));
            c.recycle();
            return createBitmap;
        }
        return c;
    }

    public ph9 getRenderView() {
        return this.e;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int i5 = i3 - i;
        int i6 = i4 - i2;
        if (!this.n) {
            Typeface typeface = ul.a;
        }
        ph9 ph9Var = this.e;
        int ceil = (int) Math.ceil((i5 - ph9Var.getMeasuredWidth()) / 2.0f);
        int measuredHeight = (i6 - ph9Var.getMeasuredHeight()) / 2;
        ph9Var.layout(ceil, measuredHeight, ph9Var.getMeasuredWidth() + ceil, ph9Var.getMeasuredHeight() + measuredHeight);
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
        int i3 = ul.q.y;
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
            rect.set(0, (getMeasuredHeight() - measuredHeight) / 2, ul.M(20.0f), (getMeasuredHeight() + measuredHeight) / 2);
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
