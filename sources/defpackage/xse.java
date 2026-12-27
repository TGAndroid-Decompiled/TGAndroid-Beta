package defpackage;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.webrtc.RendererCommon;
public class xse extends FrameLayout {
    public float H;
    public boolean I;
    public long J;
    public final ArrayList K;
    public int L;
    public int M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public float S;
    public float T;
    public float U;
    public float V;
    public float W;
    public final boolean a;
    public float a0;
    public float b;
    public float b0;
    public boolean c;
    public float c0;
    public final wse d;
    public float d0;
    public final TextureView e;
    public byte e0;
    public final ImageView f;
    public ValueAnimator f0;
    public boolean g0;
    public final View h;
    public float h0;
    public boolean i0;
    public boolean j0;
    public View n;
    public final FrameLayout r;
    public final ImageView s;
    public final TextView w;
    public Bitmap x;
    public final Bitmap y;

    public xse(Context context, boolean z, boolean z2, boolean z3, boolean z4) {
        super(context);
        this.H = 1.0f;
        this.K = new ArrayList();
        this.T = 1.0f;
        this.U = 1.0f;
        this.V = 1.0f;
        this.a = z2;
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        wse wseVar = new wse(this, context);
        this.d = wseVar;
        wseVar.setFpsReduction(30.0f);
        wseVar.setOpaque(false);
        wseVar.setEnableHardwareScaler(true);
        wseVar.setIsCamera(!z2);
        if (!z) {
            if (z2) {
                View view = new View(context);
                this.h = view;
                view.setBackgroundColor(-14999773);
                addView(view, tzg.c(-1.0f, -1));
                if (z4) {
                    TextureView textureView = new TextureView(context);
                    this.e = textureView;
                    addView(textureView, tzg.e(-1, -2, 17));
                }
                wseVar.setScalingType(RendererCommon.ScalingType.SCALE_ASPECT_FIT);
                addView(wseVar, tzg.e(-1, -2, 17));
            } else {
                if (z4) {
                    TextureView textureView2 = new TextureView(context);
                    this.e = textureView2;
                    addView(textureView2, tzg.e(-1, -2, 17));
                }
                addView(wseVar, tzg.e(-1, -2, 17));
            }
        } else {
            if (z4) {
                TextureView textureView3 = new TextureView(context);
                this.e = textureView3;
                addView(textureView3, tzg.e(-1, -2, 17));
            }
            addView(wseVar);
        }
        addView(imageView);
        TextureView textureView4 = this.e;
        if (textureView4 != null) {
            textureView4.setOpaque(false);
        }
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.r = frameLayout;
        frameLayout.setBackground(new zu7(false, -14602694, -13935795, -14395293, -14203560));
        addView(frameLayout, tzg.c(-1.0f, -1));
        frameLayout.setVisibility(8);
        ImageView imageView2 = new ImageView(getContext());
        this.s = imageView2;
        imageView2.setScaleType(ImageView.ScaleType.CENTER);
        imageView2.setImageResource(2131232710);
        frameLayout.addView(imageView2, tzg.d(82, 82.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView = new TextView(getContext());
        this.w = textView;
        textView.setText(qo6.M0(2131742667, null));
        textView.setGravity(17);
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setTypeface(an.o());
        frameLayout.addView(textView, tzg.d(-1, -2.0f, 17, 21.0f, 28.0f, 21.0f, 0.0f));
        if (z3) {
            setOutlineProvider(new yn0(this, (byte) 10));
            setClipToOutline(true);
        }
        if (z && this.y == null) {
            try {
                Bitmap decodeFile = BitmapFactory.decodeFile(new File(a.h(), "voip_icthumb.jpg").getAbsolutePath());
                this.y = decodeFile;
                if (decodeFile == null) {
                    decodeFile = BitmapFactory.decodeFile(new File(a.h(), "icthumb.jpg").getAbsolutePath());
                    this.y = decodeFile;
                }
                imageView.setImageBitmap(decodeFile);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            } catch (Throwable unused) {
            }
        }
        if (!z2) {
            this.d.setScreenRotation(((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation());
        }
    }

    public void a() {
        if (!this.I && getMeasuredHeight() != 0 && getMeasuredWidth() != 0) {
            this.L = getMeasuredHeight();
            this.M = getMeasuredWidth();
            if (this.j0 && getParent() != null) {
                View view = (View) getParent();
                this.N = view.getY();
                this.O = view.getX();
            } else {
                this.N = getY();
                this.O = getX();
            }
            this.T = this.a0;
            this.U = this.b0;
            this.V = this.c0;
            wse wseVar = this.d;
            this.W = wseVar.getMeasuredWidth();
            wseVar.getMeasuredHeight();
            this.I = true;
            requestLayout();
        }
    }

    public void b() {
        invalidate();
        wse wseVar = this.d;
        if (wseVar.getAlpha() != 1.0f) {
            wseVar.animate().setDuration(300L).alpha(1.0f);
        }
        TextureView textureView = this.e;
        if (textureView != null && textureView.getAlpha() != 1.0f) {
            textureView.animate().setDuration(300L).alpha(1.0f);
        }
    }

    public final void c() {
        Bitmap bitmap = this.d.getBitmap(150, 150);
        if (bitmap != null && bitmap.getPixel(0, 0) != 0) {
            Utilities.blurBitmap(bitmap, 3);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(a.h(), "voip_icthumb.jpg"));
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                fileOutputStream.close();
            } catch (Throwable unused) {
            }
        }
    }

    public final void d(boolean z, float f) {
        float f2;
        if (!this.c) {
            return;
        }
        float scaleX = ((View) getParent()).getScaleX();
        this.w.setAlpha(1.0f - f);
        if (!z) {
            f2 = ayb.x(0.4f, scaleX, f, 1.0f / scaleX);
        } else {
            f2 = 1.0f - (0.4f * f);
        }
        ImageView imageView = this.s;
        imageView.setScaleX(f2);
        imageView.setScaleY(f2);
        imageView.setTranslationY(an.M(60.0f) * f);
    }

    @Override
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        boolean z = an.n0;
        wse wseVar = this.d;
        if (z) {
            TextureView textureView = this.e;
            if (textureView != null) {
                canvas.save();
                canvas.translate(textureView.getX(), textureView.getY());
                Bitmap bitmap = textureView.getBitmap();
                if (bitmap != null) {
                    canvas.scale(textureView.getWidth() / bitmap.getWidth(), textureView.getHeight() / bitmap.getHeight());
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                }
                canvas.restore();
            }
            if (wseVar != null) {
                canvas.save();
                canvas.translate(wseVar.getX(), wseVar.getY());
                Bitmap bitmap2 = wseVar.getBitmap();
                if (bitmap2 != null) {
                    canvas.scale(wseVar.getWidth() / bitmap2.getWidth(), wseVar.getHeight() / bitmap2.getHeight());
                    canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                }
                canvas.restore();
            }
        }
        ImageView imageView = this.f;
        if (imageView.getVisibility() == 0 && wseVar.c.S) {
            float f = this.H - 0.10666667f;
            this.H = f;
            if (f <= 0.0f) {
                this.H = 0.0f;
                imageView.setVisibility(8);
                return;
            }
            invalidate();
            imageView.setAlpha(this.H);
        }
    }

    @Override
    public boolean drawChild(Canvas canvas, View view, long j) {
        if (an.n0 && (view == this.d || view == this.e)) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    public void e() {
        TextureView textureView = this.e;
        if (textureView != null) {
            ViewGroup.LayoutParams layoutParams = textureView.getLayoutParams();
            wse wseVar = this.d;
            layoutParams.width = wseVar.getMeasuredWidth();
            textureView.getLayoutParams().height = wseVar.getMeasuredHeight();
        }
    }

    public View getPlaceholderView() {
        if (this.n == null) {
            View view = new View(getContext());
            this.n = view;
            addView(view, tzg.g());
        }
        return this.n;
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float top;
        final float left;
        super.onLayout(z, i, i2, i3, i4);
        TextureView textureView = this.e;
        if (textureView != null) {
            this.b0 = Math.max(getMeasuredHeight() / textureView.getMeasuredHeight(), getMeasuredWidth() / textureView.getMeasuredWidth());
        }
        boolean z2 = this.a;
        wse wseVar = this.d;
        if (!z2) {
            wseVar.f();
        }
        if (this.e0 == 3) {
            if (textureView != null) {
                textureView.setScaleX(this.b0);
                textureView.setScaleY(this.b0);
                return;
            }
            return;
        }
        if (wseVar.getMeasuredHeight() != 0 && wseVar.getMeasuredWidth() != 0 && getMeasuredHeight() != 0 && getMeasuredWidth() != 0) {
            byte b = this.e0;
            if (b == 0) {
                this.a0 = Math.max(getMeasuredHeight() / wseVar.getMeasuredHeight(), getMeasuredWidth() / wseVar.getMeasuredWidth());
            } else if (b == 2) {
                if (Math.abs((getMeasuredHeight() / getMeasuredWidth()) - 1.0f) < 0.02f) {
                    this.a0 = Math.max(getMeasuredHeight() / wseVar.getMeasuredHeight(), getMeasuredWidth() / wseVar.getMeasuredWidth());
                } else if (getMeasuredWidth() > getMeasuredHeight() && wseVar.getMeasuredHeight() > wseVar.getMeasuredWidth()) {
                    this.a0 = Math.max(getMeasuredHeight() / wseVar.getMeasuredHeight(), (getMeasuredWidth() / 2.0f) / wseVar.getMeasuredWidth());
                } else {
                    this.a0 = Math.min(getMeasuredHeight() / wseVar.getMeasuredHeight(), getMeasuredWidth() / wseVar.getMeasuredWidth());
                }
            } else if (b == 1) {
                this.a0 = Math.min(getMeasuredHeight() / wseVar.getMeasuredHeight(), getMeasuredWidth() / wseVar.getMeasuredWidth());
                if (this.g0 && !this.j0 && this.f0 == null && !this.I) {
                    this.S = (getMeasuredWidth() - wseVar.getMeasuredWidth()) / 2.0f;
                    this.R = (getMeasuredHeight() - wseVar.getMeasuredHeight()) / 2.0f;
                    invalidateOutline();
                }
            }
        } else {
            this.a0 = 1.0f;
            if (this.f0 == null && !this.I) {
                this.S = 0.0f;
                this.R = 0.0f;
            }
        }
        if (this.x != null) {
            this.c0 = Math.max(getMeasuredWidth() / this.x.getWidth(), getMeasuredHeight() / this.x.getHeight());
        }
        if (this.I) {
            this.T /= wseVar.getMeasuredWidth() / this.W;
            this.U /= wseVar.getMeasuredWidth() / this.W;
            this.I = false;
            if (this.j0 && getParent() != null) {
                View view = (View) getParent();
                top = this.N - view.getTop();
                left = this.O - view.getLeft();
            } else {
                top = this.N - getTop();
                left = this.O - getLeft();
            }
            this.P = 0.0f;
            this.Q = 0.0f;
            if (this.L != getMeasuredHeight()) {
                float measuredHeight = (getMeasuredHeight() - this.L) / 2.0f;
                this.P = measuredHeight;
                top -= measuredHeight;
            }
            final float f = top;
            if (this.M != getMeasuredWidth()) {
                float measuredWidth = (getMeasuredWidth() - this.M) / 2.0f;
                this.Q = measuredWidth;
                left -= measuredWidth;
            }
            setTranslationY(f);
            setTranslationX(left);
            ValueAnimator valueAnimator = this.f0;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
                this.f0.cancel();
            }
            wseVar.setScaleX(this.T);
            wseVar.setScaleY(this.T);
            if (textureView != null) {
                textureView.setScaleX(this.U);
                textureView.setScaleY(this.U);
            }
            this.R = this.P;
            this.S = this.Q;
            invalidateOutline();
            invalidate();
            final float f2 = this.T;
            final float f3 = this.U;
            final float f4 = this.V;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            this.f0 = ofFloat;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    float f5 = 1.0f - floatValue;
                    xse xseVar = xse.this;
                    xseVar.h0 = f5;
                    xseVar.R = xseVar.P * floatValue;
                    xseVar.S = xseVar.Q * floatValue;
                    xseVar.invalidateOutline();
                    xseVar.invalidate();
                    float f6 = (xseVar.a0 * f5) + (f2 * floatValue);
                    wse wseVar2 = xseVar.d;
                    wseVar2.setScaleX(f6);
                    wseVar2.setScaleY(f6);
                    float f7 = (xseVar.b0 * f5) + (f3 * floatValue);
                    TextureView textureView2 = xseVar.e;
                    if (textureView2 != null) {
                        textureView2.setScaleX(f7);
                        textureView2.setScaleY(f7);
                    }
                    xseVar.setTranslationX(left * floatValue);
                    xseVar.setTranslationY(f * floatValue);
                    xseVar.d0 = (xseVar.c0 * f5) + (f4 * floatValue);
                }
            });
            long j = this.J;
            int i5 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            ValueAnimator valueAnimator2 = this.f0;
            if (i5 != 0) {
                valueAnimator2.setDuration(j);
            } else {
                valueAnimator2.setDuration(350L);
            }
            this.f0.setInterpolator(d93.f);
            this.f0.addListener(new dqe(this, (byte) 1));
            this.f0.start();
            ArrayList arrayList = this.K;
            if (!arrayList.isEmpty()) {
                for (int i6 = 0; i6 < arrayList.size(); i6++) {
                    ((Animator) arrayList.get(i6)).start();
                }
            }
            arrayList.clear();
            this.J = 0L;
        } else if (this.f0 == null) {
            wseVar.setScaleX(this.a0);
            wseVar.setScaleY(this.a0);
            if (textureView != null) {
                textureView.setScaleX(this.b0);
                textureView.setScaleY(this.b0);
            }
            this.d0 = this.c0;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        boolean z = this.a;
        wse wseVar = this.d;
        if (!z) {
            this.i0 = true;
            wseVar.setScreenRotation(((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getRotation());
            this.i0 = false;
        }
        super.onMeasure(i, i2);
        e();
        super.onMeasure(i, i2);
        wseVar.f();
    }

    @Override
    public void requestLayout() {
        if (this.i0) {
            return;
        }
        super.requestLayout();
    }

    public void setAnimateNextDuration(long j) {
        this.J = j;
    }

    public void setAnimateWithParent(boolean z) {
        this.j0 = z;
    }

    public void setIsScreencast(boolean z) {
        int i;
        this.c = z;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.r.setVisibility(i);
        boolean z2 = this.c;
        TextureView textureView = this.e;
        wse wseVar = this.d;
        if (z2) {
            wseVar.setVisibility(8);
            if (textureView != null) {
                textureView.setVisibility(8);
            }
            this.f.setVisibility(8);
            return;
        }
        wseVar.setVisibility(0);
        if (textureView != null) {
            textureView.setVisibility(0);
        }
    }

    public void setRoundCorners(float f) {
        if (this.b != f) {
            this.b = f;
            invalidateOutline();
        }
    }

    public void setStub(xse xseVar) {
        if (this.c) {
            return;
        }
        Bitmap bitmap = xseVar.d.getBitmap();
        ImageView imageView = this.f;
        if (bitmap != null && bitmap.getPixel(0, 0) != 0) {
            imageView.setImageBitmap(bitmap);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            imageView.setImageDrawable(xseVar.f.getDrawable());
        }
        this.H = 1.0f;
        imageView.setVisibility(0);
        imageView.setAlpha(1.0f);
    }

    public void setThumb(Bitmap bitmap) {
        this.x = bitmap;
    }

    public xse(Context context, boolean z, boolean z2) {
        this(context, z, z2, true, false);
    }
}
