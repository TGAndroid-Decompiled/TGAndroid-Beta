package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
public abstract class yib extends FrameLayout implements View.OnClickListener {
    public final sn H;
    private final Path I;
    public Bitmap J;
    public boolean K;
    public wib a;
    public wib b;
    public an5 c;
    public final FrameLayout d;
    public final Matrix e;
    public final float[] f;
    public final ag8 h;
    public final y73 n;
    public ArrayList r;
    public final Rect s;
    public final RectF w;
    public final Paint x;
    public final sn y;

    public yib(Context context, ag8 ag8Var, y73 y73Var) {
        super(context);
        this.a = null;
        this.b = null;
        this.c = null;
        this.e = new Matrix();
        this.f = new float[2];
        this.s = new Rect();
        this.w = new RectF();
        Paint paint = new Paint(1);
        this.x = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        paint.setColor(-1);
        this.I = new Path();
        this.K = false;
        this.h = ag8Var;
        this.n = y73Var;
        this.y = new sn(ag8Var, 0L, 120L, new LinearInterpolator());
        this.H = new sn(ag8Var, 0L, 360L, i63.h);
        setClipChildren(false);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout);
        setLayerType(2, null);
    }

    public static ArrayList a(fib fibVar) {
        if (fibVar != null && fibVar.T0 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < fibVar.T0.size(); i++) {
                if (((wdf) fibVar.T0.get(i)).N instanceof wdc) {
                    arrayList.add(((wdf) fibVar.T0.get(i)).N);
                }
            }
            return arrayList;
        }
        return null;
    }

    public abstract void b(boolean z);

    public final void c(TL_stories.StoryItem storyItem, sz3 sz3Var) {
        ArrayList<mdc> arrayList;
        if (storyItem != null) {
            arrayList = storyItem.media_areas;
        } else {
            arrayList = null;
        }
        d(storyItem, arrayList, sz3Var);
    }

    public final void d(TL_stories.StoryItem storyItem, ArrayList arrayList, sz3 sz3Var) {
        FrameLayout frameLayout;
        akb akbVar;
        ArrayList arrayList2 = this.r;
        if (arrayList != arrayList2 || (arrayList != null && arrayList2 != null && arrayList.size() != this.r.size())) {
            an5 an5Var = this.c;
            if (an5Var != null) {
                an5Var.f(true);
                this.c = null;
            }
            int i = 0;
            while (true) {
                int childCount = getChildCount();
                frameLayout = this.d;
                if (i >= childCount) {
                    break;
                }
                View childAt = getChildAt(i);
                if (childAt != frameLayout) {
                    removeView(childAt);
                    i--;
                }
                i++;
            }
            this.b = null;
            this.H.f(true, 0.0f);
            invalidate();
            b(false);
            this.r = arrayList;
            if (arrayList == null) {
                return;
            }
            this.K = false;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                mdc mdcVar = (mdc) arrayList.get(i2);
                if (mdcVar != null && mdcVar.coordinates != null) {
                    if (mdcVar instanceof wdc) {
                        akb akbVar2 = new akb(getContext(), this, (wdc) mdcVar, sz3Var);
                        if (storyItem != null) {
                            akbVar2.c(storyItem.views, false);
                        }
                        u0i.a(akbVar2);
                        akbVar = akbVar2;
                    } else if (mdcVar instanceof zdc) {
                        zdc zdcVar = (zdc) mdcVar;
                        ?? tLObject = new TLObject();
                        tLObject.c = zdcVar.emoji;
                        tLObject.d = (float) zdcVar.temperature_c;
                        cl6 cl6Var = new cl6(getContext(), nm.p);
                        cl6Var.setMaxWidth(nm.q.x);
                        cl6Var.setIsVideo(true);
                        cl6Var.d(t9f.w0, tLObject.c);
                        cl6Var.setText(tLObject.a());
                        cl6Var.e(3, zdcVar.color);
                        akbVar = new xib(getContext(), cl6Var, mdcVar);
                    } else {
                        akbVar = new wib(getContext(), this.h, mdcVar);
                    }
                    akbVar.setOnClickListener(this);
                    addView(akbVar);
                    double d = mdcVar.coordinates.w;
                }
            }
            frameLayout.bringToFront();
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        boolean z2;
        Canvas canvas2;
        RectF rectF;
        float f;
        float f2;
        wib wibVar;
        float measuredHeight;
        boolean z3;
        if (view == this.d) {
            wib wibVar2 = this.b;
            if (wibVar2 != null && wibVar2.s && !wibVar2.x) {
                z = true;
            } else {
                z = false;
            }
            float e = this.y.e(z);
            wib wibVar3 = this.b;
            if (wibVar3 != null && wibVar3.x) {
                z2 = true;
            } else {
                z2 = false;
            }
            float e2 = this.H.e(z2);
            int i = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
            RectF rectF2 = this.w;
            if (i > 0) {
                rectF = rectF2;
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), 255, 31);
                canvas2.drawColor(yle.q1(e, 402653184));
                for (int i2 = 0; i2 < getChildCount(); i2++) {
                    View childAt = getChildAt(i2);
                    if (childAt instanceof wib) {
                        sn snVar = ((wib) childAt).a;
                        wib wibVar4 = this.b;
                        if (childAt == wibVar4 && wibVar4.s) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        float e3 = snVar.e(z3);
                        if (e3 > 0.0f) {
                            canvas2.save();
                            rectF.set(childAt.getX(), childAt.getY(), childAt.getX() + childAt.getMeasuredWidth(), childAt.getY() + childAt.getMeasuredHeight());
                            canvas2.rotate(childAt.getRotation(), rectF.centerX(), rectF.centerY());
                            int i3 = (int) (e3 * 255.0f);
                            Paint paint = this.x;
                            paint.setAlpha(i3);
                            canvas2.drawRoundRect(rectF, rectF.height() * 0.2f, rectF.height() * 0.2f, paint);
                            canvas2.restore();
                        }
                    }
                }
                f = 0.2f;
                canvas2.restore();
            } else {
                canvas2 = canvas;
                rectF = rectF2;
                f = 0.2f;
            }
            if ((z2 || e2 > 0.0f) && this.a != null) {
                Bitmap bitmap = this.J;
                if (bitmap == null) {
                    bitmap = ((yf8) this).M.getPlayingBitmap();
                    this.J = bitmap;
                }
                if (bitmap != null) {
                    canvas2.drawColor(yle.q1(e2, 805306368));
                    canvas2.save();
                    this.I.rewind();
                    rectF.set(this.a.getX(), this.a.getY(), this.a.getX() + this.a.getMeasuredWidth(), this.a.getY() + this.a.getMeasuredHeight());
                    wib wibVar5 = this.a;
                    if (wibVar5.y) {
                        f2 = wibVar5.r.a(0.05f);
                    } else {
                        f2 = 1.0f;
                    }
                    float V1 = nm.V1(1.0f, f2 * 1.05f, e2);
                    canvas2.scale(V1, V1, rectF.centerX(), rectF.centerY());
                    canvas2.rotate(this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    ndc ndcVar = this.a.b.coordinates;
                    if ((ndcVar.flags & 1) != 0) {
                        measuredHeight = (float) ((ndcVar.radius / 100.0d) * wibVar.getMeasuredWidth());
                    } else {
                        measuredHeight = wibVar.getMeasuredHeight() * f;
                    }
                    this.I.addRoundRect(rectF, measuredHeight, measuredHeight, Path.Direction.CW);
                    canvas2.clipPath(this.I);
                    RectF rectF3 = nm.P;
                    rectF3.set(0.0f, 0.0f, getWidth(), getHeight());
                    int width = this.J.getWidth();
                    int height = this.J.getHeight();
                    Rect rect = this.s;
                    rect.set(0, 0, width, height);
                    canvas2.rotate(-this.a.getRotation(), rectF.centerX(), rectF.centerY());
                    canvas2.drawBitmap(this.J, rect, rectF3, (Paint) null);
                    canvas2.restore();
                    canvas2.save();
                    canvas2.translate(this.a.getX(), this.a.getY());
                    canvas2.rotate(this.a.getRotation(), this.a.getPivotX(), this.a.getPivotY());
                    canvas2.scale(this.a.getScaleX() * V1, this.a.getScaleY() * V1, this.a.getPivotX(), this.a.getPivotY());
                    this.a.b(canvas2);
                    canvas2.restore();
                }
            } else {
                Bitmap bitmap2 = this.J;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    this.J = null;
                }
            }
            invalidate();
        } else if (view instanceof wib) {
            canvas.save();
            canvas.translate(view.getLeft(), view.getTop());
            canvas.concat(view.getMatrix());
            ((wib) view).a(canvas);
            canvas.restore();
        }
        return super.drawChild(canvas, view, j);
    }

    public final void e() {
        if (!this.K) {
            this.K = true;
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt instanceof wib) {
                    wib wibVar = (wib) childAt;
                    vib vibVar = wibVar.L;
                    if (wibVar.w) {
                        nm.r(vibVar);
                        nm.i3(vibVar, 400L);
                    }
                }
            }
        }
    }

    public Bitmap getPlayingBitmap() {
        return null;
    }

    @Override
    public final void onClick(android.view.View r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yib.onClick(android.view.View):void");
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.J;
        if (bitmap != null) {
            bitmap.recycle();
            this.J = null;
        }
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            if (childAt == this.d) {
                childAt.layout(0, 0, i3 - i, i4 - i2);
            } else if (childAt instanceof wib) {
                wib wibVar = (wib) childAt;
                mdc mdcVar = wibVar.b;
                int measuredWidth = wibVar.getMeasuredWidth();
                int measuredHeight = wibVar.getMeasuredHeight();
                wibVar.layout((-measuredWidth) / 2, (-measuredHeight) / 2, measuredWidth / 2, measuredHeight / 2);
                wibVar.setTranslationX((float) ((mdcVar.coordinates.x / 100.0d) * getMeasuredWidth()));
                wibVar.setTranslationY((float) ((mdcVar.coordinates.y / 100.0d) * getMeasuredHeight()));
                wibVar.setRotation((float) mdcVar.coordinates.rotation);
            } else if (childAt instanceof xib) {
                xib xibVar = (xib) childAt;
                mdc mdcVar2 = xibVar.a;
                int measuredWidth2 = xibVar.getMeasuredWidth();
                int measuredHeight2 = xibVar.getMeasuredHeight();
                xibVar.layout((-measuredWidth2) / 2, (-measuredHeight2) / 2, measuredWidth2 / 2, measuredHeight2 / 2);
                xibVar.setTranslationX((float) ((mdcVar2.coordinates.x / 100.0d) * getMeasuredWidth()));
                xibVar.setTranslationY((float) ((mdcVar2.coordinates.y / 100.0d) * getMeasuredHeight()));
                xibVar.setRotation((float) mdcVar2.coordinates.rotation);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            FrameLayout frameLayout = this.d;
            if (childAt == frameLayout) {
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
            } else if (childAt instanceof wib) {
                wib wibVar = (wib) getChildAt(i3);
                wibVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((wibVar.b.coordinates.w / 100.0d) * size), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((wibVar.b.coordinates.h / 100.0d) * size2), 1073741824));
            } else if (childAt instanceof xib) {
                xib xibVar = (xib) getChildAt(i3);
                xibVar.measure(View.MeasureSpec.makeMeasureSpec((int) Math.ceil((xibVar.a.coordinates.w / 100.0d) * size), 1073741824), View.MeasureSpec.makeMeasureSpec((int) Math.ceil((xibVar.a.coordinates.h / 100.0d) * size2), 1073741824));
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        an5 an5Var;
        if (getChildCount() == 0 || (an5Var = this.c) == null || !an5Var.c0) {
            return false;
        }
        if (motionEvent.getAction() == 1) {
            an5 an5Var2 = this.c;
            if (an5Var2 != null) {
                an5Var2.f(true);
                this.c = null;
            }
            this.b = null;
            invalidate();
            b(false);
        }
        super.onTouchEvent(motionEvent);
        return true;
    }
}
