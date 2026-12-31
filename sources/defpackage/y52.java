package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.TextureView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class y52 extends bc9 implements hm5 {
    public Drawable a;
    public final Drawable c;
    public final n52 d;
    public final ChatAttachAlertPhotoLayout f;
    private final Path b = new Path();
    public int e = -1;

    public y52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, n52 n52Var) {
        this.f = chatAttachAlertPhotoLayout;
        this.d = n52Var;
        this.c = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(2131230931).mutate();
    }

    @Override
    public final void a(thb thbVar, RectF rectF) {
        i(null, this.d, thbVar, rectF);
    }

    @Override
    public final void e(Canvas canvas, RectF rectF) {
        i(canvas, this.d, null, rectF);
    }

    @Override
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        i(canvas, recyclerView, null, null);
    }

    public final TextureView h(Canvas canvas) {
        TextureView textureView = this.f.h0.getTextureView();
        if (canvas.isHardwareAccelerated() && l() && textureView != null && textureView.isAvailable() && textureView.getWidth() > 0 && textureView.getHeight() > 0) {
            return textureView;
        }
        return null;
    }

    public final void i(Canvas canvas, RecyclerView recyclerView, thb thbVar, RectF rectF) {
        boolean z;
        int top;
        x52 x52Var;
        boolean z2;
        boolean z3;
        x52 x52Var2;
        Canvas canvas2 = canvas;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        o12 o12Var = chatAttachAlertPhotoLayout.b1;
        boolean z4 = chatAttachAlertPhotoLayout.s0;
        boolean z5 = false;
        if (z4 && canvas2 != null && rectF != null) {
            z = true;
        } else {
            z = false;
        }
        if ((z || (!z4 && !chatAttachAlertPhotoLayout.q0)) && chatAttachAlertPhotoLayout.V.e && !chatAttachAlertPhotoLayout.j1 && !chatAttachAlertPhotoLayout.k1) {
            if (chatAttachAlertPhotoLayout.B0()) {
                if (thbVar != null) {
                    thbVar.b = true;
                    return;
                }
                return;
            }
            rc9 N = recyclerView.N(0);
            if (N != null) {
                top = N.a.getTop();
            } else {
                N = recyclerView.N(chatAttachAlertPhotoLayout.a1);
                if (N != null) {
                    top = (N.a.getTop() - o12Var.b) - chatAttachAlertPhotoLayout.Z0;
                } else if (thbVar != null) {
                    thbVar.b = true;
                    return;
                } else {
                    return;
                }
            }
            int i = top;
            int left = N.a.getLeft();
            int i2 = chatAttachAlertPhotoLayout.Z0;
            int i3 = left + i2;
            int i4 = (i2 << 1) + i + o12Var.b;
            if (thbVar != null) {
                thbVar.a(left);
                thbVar.a(i);
                thbVar.a(i3);
                thbVar.a(i4);
            }
            if (rectF == null || rectF.intersects(left, i, i3, i4)) {
                Drawable drawable = this.c;
                if (thbVar != null) {
                    if (this.a != null && ((x52Var2 = chatAttachAlertPhotoLayout.h0) == null || !x52Var2.isInited() || chatAttachAlertPhotoLayout.f0)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    thbVar.b(z2);
                    if (chatAttachAlertPhotoLayout.h0 != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    thbVar.b(z3);
                    if (drawable != null) {
                        z5 = true;
                    }
                    thbVar.b(z5);
                }
                if (canvas2 != null) {
                    float M = pm.M(16.0f);
                    this.b.rewind();
                    float f = left;
                    float f2 = i;
                    this.b.addRoundRect(f, f2, i3 + M, i4 + M, M, M, Path.Direction.CW);
                    canvas2.save();
                    canvas2.clipPath(this.b);
                    Drawable drawable2 = this.a;
                    if (z) {
                        if (drawable2 != null) {
                            drawable2.setBounds(left, i, i3, i4);
                            this.a.draw(canvas2);
                        }
                        canvas2.restore();
                        return;
                    }
                    if (drawable2 != null && ((x52Var = chatAttachAlertPhotoLayout.h0) == null || !x52Var.isInited() || chatAttachAlertPhotoLayout.f0)) {
                        this.a.setBounds(left, i, i3, i4);
                        this.a.draw(canvas2);
                    }
                    x52 x52Var3 = chatAttachAlertPhotoLayout.h0;
                    if (x52Var3 != null) {
                        if (rectF != null) {
                            this.e = chatAttachAlertPhotoLayout.d.P4;
                            if (x52Var3.isInited() && !chatAttachAlertPhotoLayout.f0) {
                                TextureView h = h(canvas);
                                if (h == null) {
                                    Drawable drawable3 = this.a;
                                    if (drawable3 != null) {
                                        drawable3.setBounds(left, i, i3, i4);
                                        this.a.draw(canvas2);
                                    }
                                } else {
                                    j(canvas2, f, f2, i3 - left, i4 - i, h);
                                }
                            }
                            canvas2 = canvas;
                        } else {
                            canvas2 = canvas;
                            j(canvas2, f, f2, i3 - left, i4 - i, null);
                        }
                    }
                    if (drawable != null) {
                        int M2 = pm.M(24.0f);
                        int A = zo6.A(7.0f, i3, M2);
                        int M3 = pm.M(7.0f) + i;
                        drawable.setBounds(A, M3, A + M2, M2 + M3);
                        drawable.draw(canvas2);
                    }
                    canvas2.restore();
                    if (Build.VERSION.SDK_INT < 26) {
                        chatAttachAlertPhotoLayout.T.invalidate();
                    }
                }
            }
        } else if (thbVar != null) {
            thbVar.b = true;
        }
    }

    public final void j(Canvas canvas, float f, float f2, float f3, float f4, TextureView textureView) {
        canvas.save();
        canvas.clipRect(f, f2, f + f3, f2 + f4);
        canvas.translate(f, f2);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        int width = chatAttachAlertPhotoLayout.h0.getWidth();
        int height = chatAttachAlertPhotoLayout.h0.getHeight();
        if (width > 0 && height > 0) {
            float f5 = width;
            if (f5 != f3 || height != f4) {
                canvas.scale(f3 / f5, f4 / height);
            }
        }
        if (textureView != null) {
            canvas.translate(textureView.getLeft(), textureView.getTop());
            textureView.draw(canvas);
        } else {
            x52 x52Var = chatAttachAlertPhotoLayout.h0;
            x52Var.b = true;
            x52Var.draw(canvas);
            chatAttachAlertPhotoLayout.h0.b = false;
        }
        canvas.restore();
    }

    public final void k(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        boolean z2;
        TextureView textureView;
        float f5 = f + f3;
        float f6 = f2 + f4;
        float M = pm.M(16.0f);
        this.b.rewind();
        this.b.addRoundRect(f, f2, f5 + M, f6 + M, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        x52 x52Var = chatAttachAlertPhotoLayout.h0;
        boolean z3 = false;
        if (x52Var != null && x52Var.isInited() && !chatAttachAlertPhotoLayout.f0 && chatAttachAlertPhotoLayout.h0.getWidth() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && chatAttachAlertPhotoLayout.h0 != null) {
            this.e = chatAttachAlertPhotoLayout.d.P4;
        }
        if (z && z2) {
            textureView = h(canvas);
        } else {
            textureView = null;
        }
        TextureView textureView2 = textureView;
        if (z) {
            if (textureView2 != null) {
                z3 = true;
            }
        } else {
            z3 = z2;
        }
        Drawable drawable = this.a;
        if (drawable != null && !z3) {
            drawable.setBounds((int) f, (int) f2, (int) Math.ceil(f5), (int) Math.ceil(f6));
            this.a.draw(canvas);
        }
        if (z3) {
            j(canvas, f, f2, f3, f4, textureView2);
        }
        Drawable drawable2 = this.c;
        if (drawable2 != null) {
            int M2 = pm.M(24.0f);
            int M3 = (int) ((f5 - pm.M(7.0f)) - M2);
            int M4 = (int) (pm.M(7.0f) + f2);
            drawable2.setBounds(M3, M4, M3 + M2, M2 + M4);
            drawable2.draw(canvas);
        }
        canvas.restore();
    }

    public final boolean l() {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        s12 s12Var = chatAttachAlertPhotoLayout.d;
        if (s12Var.K4 != null && chatAttachAlertPhotoLayout.h0 != null && !chatAttachAlertPhotoLayout.f0 && !chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0 && !s12Var.j3 && !s12Var.Q) {
            if ((s12Var.K1 == chatAttachAlertPhotoLayout || s12Var.L1 == chatAttachAlertPhotoLayout) && j35.f().a) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void m() {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeFile(new File(a.h(), "cthumb.jpg").getAbsolutePath());
        } catch (Throwable unused) {
            bitmap = null;
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.f;
        if (bitmap != null) {
            this.a = new BitmapDrawable(chatAttachAlertPhotoLayout.getContext().getResources(), bitmap);
        } else {
            this.a = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(2131231501).mutate();
        }
        n52 n52Var = chatAttachAlertPhotoLayout.T;
        if (n52Var != null) {
            n52Var.invalidate();
        }
    }
}
