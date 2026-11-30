package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.ui.Components.CheckBoxBase;
public final class yu4 extends FrameLayout {
    public static int e0;
    public float E;
    public float F;
    public StaticLayout G;
    public float H;
    public float I;
    public final FrameLayout J;
    public final za K;
    public final float L;
    public final boolean M;
    public vu4 N;
    public vu4 O;
    public String P;
    public final qm4 Q;
    public hp3 R;
    public String S;
    public Object T;
    public uf4 U;
    public boolean V;
    public boolean W;
    public Bitmap a;
    private final Path a0;
    public final Paint b;
    public final float[] b0;
    public final Paint c;
    public final Paint c0;
    public final Paint d;
    public LinearGradient e;
    public final Matrix f;
    public final Matrix h;
    public final Paint n;
    public final TextPaint r;
    public final TextPaint s;
    public final Drawable w;
    public boolean x;
    public StaticLayout y;
    public static final ArrayList d0 = new ArrayList();
    public static final HashMap f0 = new HashMap();
    public static final xu4 g0 = new xu4(45, (byte) 0);

    public yu4(Context context, j63 j63Var, float f, boolean z) {
        super(context);
        this.b = new Paint(3);
        Paint paint = new Paint(1);
        this.c = paint;
        this.d = new Paint(1);
        this.f = new Matrix();
        this.h = new Matrix();
        Paint paint2 = new Paint(1);
        this.n = paint2;
        TextPaint textPaint = new TextPaint(1);
        this.r = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.s = textPaint2;
        this.Q = new qm4(this, (byte) 8);
        this.a0 = new Path();
        this.b0 = new float[8];
        this.c0 = new Paint(1);
        this.L = f;
        this.M = z;
        paint.setColor(285212671);
        paint2.setColor(1275068416);
        textPaint.setTypeface(hl.o());
        textPaint.setTextSize(hl.O(12.66f));
        textPaint.setColor(-1);
        textPaint2.setTextSize(hl.M(11.33f));
        textPaint2.setColor(-1);
        this.w = context.getResources().getDrawable(2131232568).mutate();
        za zaVar = new za(this, context, j63Var);
        this.K = zaVar;
        if (!z) {
            zaVar.setDrawBackgroundAsArc(6);
        } else {
            zaVar.setDrawBackgroundAsArc(7);
        }
        zaVar.b(xrb.W9, xrb.X9, xrb.V9);
        CheckBoxBase checkBoxBase = zaVar.getCheckBoxBase();
        int i = xrb.G6;
        if (checkBoxBase.u != i) {
            checkBoxBase.u = i;
            checkBoxBase.b();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.J = frameLayout;
        frameLayout.addView(zaVar, rwe.e(26, 26, 17));
        addView(frameLayout, rwe.d(36, 36.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        frameLayout.setVisibility(0);
        frameLayout.setImportantForAccessibility(2);
        zaVar.setImportantForAccessibility(2);
        setWillNotDraw(false);
    }

    public static void d(String str) {
        if (str != null) {
            HashMap hashMap = f0;
            Integer num = (Integer) hashMap.get(str);
            if (num != null) {
                int intValue = num.intValue() - 1;
                Integer valueOf = Integer.valueOf(intValue);
                if (intValue <= 0) {
                    hashMap.remove(str);
                } else {
                    hashMap.put(str, valueOf);
                }
            }
        }
    }

    public final hp3 a() {
        hp3 hp3Var = this.R;
        if (hp3Var != null) {
            return hp3Var;
        }
        ArrayList arrayList = d0;
        if (arrayList.size() < 4) {
            hp3 hp3Var2 = new hp3("gallery_load_" + arrayList.size(), true);
            this.R = hp3Var2;
            arrayList.add(hp3Var2);
        } else {
            int i = e0 + 1;
            e0 = i;
            if (i >= arrayList.size()) {
                e0 = 0;
            }
            this.R = (hp3) arrayList.get(e0);
        }
        return this.R;
    }

    public final void b(Object obj) {
        String str;
        Bitmap bitmap;
        if (obj == null) {
            d(this.S);
            this.S = null;
            this.a = null;
            invalidate();
            return;
        }
        boolean z = obj instanceof uq6;
        if (z) {
            uq6 uq6Var = (uq6) obj;
            str = uq6Var.c;
            if (str == null) {
                if (uq6Var.b && !uq6Var.d()) {
                    str = String.valueOf(uq6Var.C);
                } else {
                    str = uq6Var.I;
                }
            }
        } else if (obj instanceof zbb) {
            str = "d" + ((zbb) obj).b;
        } else {
            str = null;
        }
        if (TextUtils.equals(str, this.S)) {
            return;
        }
        String str2 = this.S;
        if (str2 != null) {
            this.a = null;
            d(str2);
            invalidate();
        }
        this.S = str;
        Paint paint = this.d;
        paint.setShader(null);
        this.e = null;
        if (z) {
            uq6 uq6Var2 = (uq6) obj;
            if (uq6Var2.T != 0 && uq6Var2.U != 0) {
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, new int[]{uq6Var2.T, uq6Var2.U}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                this.e = linearGradient;
                paint.setShader(linearGradient);
                h();
            }
        }
        if (str == null) {
            bitmap = null;
        } else {
            bitmap = (Bitmap) g0.get(str);
            if (bitmap != null) {
                HashMap hashMap = f0;
                Integer num = (Integer) hashMap.get(str);
                int i = 1;
                if (num != null) {
                    i = 1 + num.intValue();
                }
                hashMap.put(str, Integer.valueOf(i));
            }
        }
        this.a = bitmap;
        if (bitmap != null) {
            invalidate();
            return;
        }
        if (this.U != null) {
            a().cancelRunnable(this.U);
            this.U = null;
        }
        hp3 a = a();
        uf4 uf4Var = new uf4(this, obj, str, (byte) 7);
        this.U = uf4Var;
        a.postRunnable(uf4Var);
    }

    public final Bitmap c(uq6 uq6Var, BitmapFactory.Options options) {
        if (uq6Var == null) {
            return null;
        }
        int i = uq6Var.C;
        String str = uq6Var.c;
        if (str != null) {
            return BitmapFactory.decodeFile(str, options);
        }
        if (uq6Var.b && !uq6Var.d()) {
            return MediaStore.Video.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options);
        }
        return MediaStore.Images.Thumbnails.getThumbnail(getContext().getContentResolver(), i, 1, options);
    }

    @Override
    public final void draw(Canvas canvas) {
        float f;
        float f2;
        boolean z;
        Canvas canvas2;
        int M;
        int M2;
        boolean z2 = true;
        if (!this.V && !this.W) {
            z = false;
        } else {
            canvas.save();
            this.a0.rewind();
            RectF rectF = hl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            if (this.V) {
                f = hl.M(6.0f);
            } else {
                f = 0.0f;
            }
            float[] fArr = this.b0;
            fArr[1] = f;
            fArr[0] = f;
            if (this.W) {
                f2 = hl.M(6.0f);
            } else {
                f2 = 0.0f;
            }
            fArr[3] = f2;
            fArr[2] = f2;
            this.a0.addRoundRect(rectF, fArr, Path.Direction.CW);
            canvas.clipPath(this.a0);
            z = true;
        }
        float progress = this.K.getProgress() * hl.M(12.66f);
        if (progress > 0.0f) {
            if (!z) {
                canvas.save();
            }
            float width = (getWidth() - (progress * 2.0f)) / getWidth();
            Paint paint = this.c0;
            paint.setColor(218103807);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
            canvas.scale(width, width, getWidth() / 2.0f, getHeight() / 2.0f);
            canvas.clipRect(0, 0, getWidth(), getHeight());
        } else {
            z2 = z;
        }
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.c);
        if (this.e != null) {
            canvas2 = canvas;
            canvas2.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.d);
        } else {
            canvas2 = canvas;
        }
        Bitmap bitmap = this.a;
        if (bitmap != null && !bitmap.isRecycled()) {
            canvas2.drawBitmap(this.a, this.f, this.b);
        }
        StaticLayout staticLayout = this.G;
        Paint paint2 = this.n;
        if (staticLayout != null) {
            RectF rectF2 = hl.P;
            rectF2.set(hl.M(4.0f), hl.M(4.0f), hl.M(10.0f) + this.H + hl.M(6.0f), hl.M(2.0f) + this.G.getHeight() + hl.M(5.0f));
            canvas2.drawRoundRect(rectF2, hl.M(10.0f), hl.M(10.0f), paint2);
            canvas2.save();
            canvas2.translate((rectF2.left + hl.M(6.0f)) - this.I, rectF2.top + hl.M(1.33f));
            this.G.draw(canvas2);
            canvas2.restore();
        }
        if (this.y != null) {
            RectF rectF3 = hl.P;
            float M3 = hl.M(4.0f);
            float height = ((getHeight() - hl.M(4.0f)) - this.y.getHeight()) - hl.M(2.0f);
            int M4 = hl.M(4.0f);
            if (this.x) {
                M = hl.M(16.0f);
            } else {
                M = hl.M(4.0f);
            }
            rectF3.set(M3, height, M4 + M + this.E + hl.M(5.0f), getHeight() - hl.M(4.0f));
            canvas2.drawRoundRect(rectF3, hl.M(10.0f), hl.M(10.0f), paint2);
            if (this.x) {
                Drawable drawable = this.w;
                drawable.setBounds((int) (rectF3.left + hl.M(6.0f)), (int) (rectF3.centerY() - (hl.M(8.0f) / 2)), (int) (rectF3.left + hl.M(13.0f)), (int) (rectF3.centerY() + (hl.M(8.0f) / 2)));
                drawable.draw(canvas2);
            }
            canvas2.save();
            float f3 = rectF3.left;
            if (this.x) {
                M2 = hl.M(16.0f);
            } else {
                M2 = hl.M(5.0f);
            }
            canvas2.translate((f3 + M2) - this.F, rectF3.top + hl.M(1.0f));
            this.y.draw(canvas2);
            canvas2.restore();
        }
        if (z2) {
            canvas2.restore();
        }
        super.draw(canvas);
    }

    public final void e(int i, zbb zbbVar) {
        boolean z;
        String str;
        int i2;
        float f;
        float f2;
        this.T = zbbVar;
        if (i > 0) {
            this.G = null;
            g(xd6.G(i, "StoryDrafts", new Object[0]));
            this.x = false;
            this.P = xd6.G(i, "StoryDrafts", new Object[0]);
        } else {
            if (zbbVar != null && zbbVar.c) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                String N0 = xd6.N0("StoryDraft");
                if (getMeasuredWidth() > 0) {
                    i2 = getMeasuredWidth();
                } else {
                    i2 = hl.q.x;
                }
                StaticLayout staticLayout = new StaticLayout(N0, this.s, i2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
                this.G = staticLayout;
                if (staticLayout.getLineCount() > 0) {
                    f = this.G.getLineWidth(0);
                } else {
                    f = 0.0f;
                }
                this.H = f;
                if (this.G.getLineCount() > 0) {
                    f2 = this.G.getLineLeft(0);
                } else {
                    f2 = 0.0f;
                }
                this.I = f2;
            } else {
                this.G = null;
            }
            if (zbbVar != null && zbbVar.K) {
                str = hl.h0((int) Math.max(0.0f, ((zbbVar.a0 - zbbVar.Z) * ((float) zbbVar.h0)) / 1000.0f), false, false);
            } else {
                str = null;
            }
            g(str);
            if (zbbVar != null && zbbVar.K) {
                float f3 = zbbVar.a0 - zbbVar.Z;
                this.P = xd6.M0(2131744328, null) + ", " + xd6.z((int) Math.max(0.0f, (f3 * ((float) zbbVar.h0)) / 1000.0f));
            } else {
                this.P = xd6.M0(2131744328, null);
            }
        }
        b(zbbVar);
    }

    public final void f(int i, boolean z, boolean z2) {
        float f;
        float f2;
        int i2;
        if (this.M) {
            z = true;
        }
        za zaVar = this.K;
        FrameLayout frameLayout = this.J;
        if (!z2) {
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            frameLayout.setVisibility(i2);
        } else {
            frameLayout.setVisibility(0);
            ViewPropertyAnimator animate = zaVar.animate();
            float f3 = 1.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.7f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (!z) {
                f3 = 0.7f;
            }
            tn8.t(scaleX.scaleY(f3).withEndAction(new vec((byte) 21, this, z)), v43.h, 320L);
        }
        if (i >= 0) {
            zaVar.a(true, z2);
            zaVar.setNum(i);
            return;
        }
        zaVar.a(false, z2);
    }

    public final void g(String str) {
        int i;
        float f;
        if (!TextUtils.isEmpty(str)) {
            if (getMeasuredWidth() > 0) {
                i = getMeasuredWidth();
            } else {
                i = hl.q.x;
            }
            StaticLayout staticLayout = new StaticLayout(str, this.r, i, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
            this.y = staticLayout;
            float f2 = 0.0f;
            if (staticLayout.getLineCount() > 0) {
                f = this.y.getLineWidth(0);
            } else {
                f = 0.0f;
            }
            this.E = f;
            if (this.y.getLineCount() > 0) {
                f2 = this.y.getLineLeft(0);
            }
            this.F = f2;
        } else {
            this.y = null;
        }
        this.x = true;
    }

    public final void h() {
        Bitmap bitmap;
        float measuredWidth;
        if (getMeasuredWidth() > 0 && getMeasuredHeight() > 0 && (bitmap = this.a) != null) {
            if (bitmap.getHeight() / this.a.getWidth() > this.L - 0.1f) {
                measuredWidth = Math.max(getMeasuredWidth() / this.a.getWidth(), getMeasuredHeight() / this.a.getHeight());
            } else {
                measuredWidth = getMeasuredWidth() / this.a.getWidth();
            }
            Matrix matrix = this.f;
            matrix.reset();
            matrix.postScale(measuredWidth, measuredWidth);
            matrix.postTranslate(b00.c(measuredWidth, this.a.getWidth(), getMeasuredWidth(), 2.0f), b00.c(measuredWidth, this.a.getHeight(), getMeasuredHeight(), 2.0f));
        }
        if (getMeasuredHeight() > 0) {
            Matrix matrix2 = this.h;
            matrix2.reset();
            matrix2.postScale(1.0f, getMeasuredHeight());
            LinearGradient linearGradient = this.e;
            if (linearGradient != null) {
                linearGradient.setLocalMatrix(matrix2);
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hl.r(this.Q);
        Object obj = this.T;
        if (obj != null) {
            b(obj);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hl.e3(this.Q, 250L);
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        FrameLayout frameLayout = this.J;
        if (frameLayout != null && frameLayout.getVisibility() == 0) {
            accessibilityNodeInfo.setClassName("android.widget.CheckBox");
            accessibilityNodeInfo.setCheckable(true);
            za zaVar = this.K;
            if (zaVar != null && zaVar.a.q) {
                z = true;
            } else {
                z = false;
            }
            accessibilityNodeInfo.setChecked(z);
        } else {
            accessibilityNodeInfo.setClassName("android.widget.ImageView");
        }
        accessibilityNodeInfo.setClickable(true);
        accessibilityNodeInfo.setEnabled(true);
        accessibilityNodeInfo.addAction(16);
        if (this.O != null) {
            accessibilityNodeInfo.setLongClickable(true);
            accessibilityNodeInfo.addAction(32);
        }
        String str = this.P;
        if (str != null) {
            accessibilityNodeInfo.setContentDescription(str);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec((int) (size * this.L), 1073741824));
        h();
    }

    @Override
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        vu4 vu4Var;
        vu4 vu4Var2;
        if (i == 16 && (vu4Var2 = this.N) != null) {
            vu4Var2.run();
            return true;
        } else if (i == 32 && (vu4Var = this.O) != null) {
            vu4Var.run();
            return true;
        } else {
            return super.performAccessibilityAction(i, bundle);
        }
    }
}
