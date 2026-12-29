package defpackage;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.widget.FrameLayout;
public final class yc1 implements Runnable {
    public final byte a;
    public final fd1 b;

    public yc1(fd1 fd1Var, byte b) {
        this.a = b;
        this.b = fd1Var;
    }

    @Override
    public final void run() {
        float f;
        int i;
        int i2;
        byte b = this.a;
        fd1 fd1Var = this.b;
        switch (b) {
            case 0:
                fd1Var.t();
                return;
            default:
                boolean z = fd1Var.p0;
                FrameLayout frameLayout = fd1Var.N;
                cd1 cd1Var = fd1Var.r;
                ad1 ad1Var = fd1Var.f;
                if (fd1Var.s0 != z) {
                    fd1Var.s0 = z;
                    ValueAnimator valueAnimator = fd1Var.t0;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        fd1Var.t0 = null;
                    }
                    ubf ubfVar = fd1Var.n0;
                    if (ubfVar != null) {
                        ubfVar.a(Boolean.valueOf(z));
                    }
                    fd1Var.d(z);
                    if (z) {
                        bd1 bd1Var = fd1Var.Q;
                        if (bd1Var != null) {
                            bd1Var.setVisibility(0);
                        }
                        cd1Var.setVisibility(0);
                    } else {
                        ad1Var.getEditText().scrollBy(0, -ad1Var.getEditText().getScrollY());
                    }
                    float f2 = fd1Var.r0;
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    fd1Var.t0 = ofFloat;
                    ofFloat.addUpdateListener(new f0(fd1Var, (byte) 27));
                    if (!z) {
                        ad1Var.getEditText().setAllowDrawCursor(false);
                    }
                    fd1Var.t0.addListener(new y7(fd1Var, z, (byte) 10));
                    ValueAnimator valueAnimator2 = fd1Var.t0;
                    if (z) {
                        valueAnimator2.setInterpolator(ib.w);
                        fd1Var.t0.setDuration(250L);
                    } else {
                        valueAnimator2.setInterpolator(new qc4((byte) 1));
                        fd1Var.t0.setDuration(420L);
                    }
                    fd1Var.t0.start();
                    ox3 editText = ad1Var.getEditText();
                    if (editText != null && editText.getLayout() != null) {
                        ObjectAnimator objectAnimator = fd1Var.j0;
                        if (objectAnimator != null) {
                            objectAnimator.cancel();
                        }
                        int scrollY = editText.getScrollY();
                        if (z) {
                            i = ad1Var.a.length();
                        } else {
                            i = 0;
                        }
                        ad1Var.setSelection(i);
                        ad1Var.getEditText().setForceCursorEnd(false);
                        int lineTop = editText.getLayout().getLineTop(editText.getLineCount());
                        int height = (editText.getHeight() - editText.getPaddingTop()) - editText.getPaddingBottom();
                        if (z) {
                            i2 = lineTop - height;
                        } else {
                            i2 = 0;
                        }
                        ObjectAnimator ofInt = ObjectAnimator.ofInt(editText, "scrollY", scrollY, i2);
                        fd1Var.j0 = ofInt;
                        ofInt.setDuration(360L);
                        fd1Var.j0.setInterpolator(i63.h);
                        fd1Var.j0.start();
                    }
                    ad1Var.setSuggestionsEnabled(z);
                    if (!z) {
                        ad1Var.getEditText().j(false, true);
                        return;
                    } else if (apa.o() >= 1 && !tuh.f()) {
                        Bitmap bitmap = fd1Var.u0;
                        if (bitmap == null) {
                            bitmap = Bitmap.createBitmap((int) (frameLayout.getWidth() / 12.0f), (int) (frameLayout.getHeight() / 12.0f), Bitmap.Config.ARGB_8888);
                            fd1Var.u0 = bitmap;
                        }
                        fd1Var.B0 = true;
                        fd1Var.i(bitmap);
                        fd1Var.B0 = false;
                        Bitmap bitmap2 = fd1Var.u0;
                        if (bitmap2 != null && !bitmap2.isRecycled()) {
                            Bitmap bitmap3 = fd1Var.u0;
                            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                            fd1Var.v0 = new BitmapShader(bitmap3, tileMode, tileMode);
                            Matrix matrix = fd1Var.w0;
                            if (matrix == null) {
                                fd1Var.w0 = new Matrix();
                            } else {
                                matrix.reset();
                            }
                            fd1Var.v0.setLocalMatrix(fd1Var.w0);
                            if (fd1Var.x0 == null) {
                                Paint paint = new Paint(3);
                                fd1Var.x0 = paint;
                                paint.setColor(-1);
                            }
                            fd1Var.x0.setShader(fd1Var.v0);
                            return;
                        }
                        fd1Var.u0 = null;
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
