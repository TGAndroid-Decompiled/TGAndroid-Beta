package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import org.telegram.messenger.a;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
public final class y52 extends db9 implements bl5 {
    public Drawable a;
    private final Path b = new Path();
    public final Drawable c;
    public final n52 d;
    public final ChatAttachAlertPhotoLayout e;

    public y52(ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout, n52 n52Var) {
        this.e = chatAttachAlertPhotoLayout;
        this.d = n52Var;
        this.c = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(2131230930).mutate();
    }

    @Override
    public final void a(oib oibVar, RectF rectF) {
        h(null, this.d, oibVar, rectF);
    }

    @Override
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        h(canvas, recyclerView, null, null);
    }

    @Override
    public final void f(Canvas canvas, RectF rectF) {
        h(canvas, this.d, null, rectF);
    }

    public final void h(Canvas canvas, RecyclerView recyclerView, oib oibVar, RectF rectF) {
        int top;
        x52 x52Var;
        boolean z;
        boolean z2;
        boolean z3;
        x52 x52Var2;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        if (!chatAttachAlertPhotoLayout.e0 && !chatAttachAlertPhotoLayout.c0 && chatAttachAlertPhotoLayout.H.e && !chatAttachAlertPhotoLayout.P0 && !chatAttachAlertPhotoLayout.Q0) {
            ub9 L = recyclerView.L(0);
            if (L != null) {
                top = L.a.getTop();
            } else {
                L = recyclerView.L(chatAttachAlertPhotoLayout.N0);
                if (L != null) {
                    top = (L.a.getTop() - hl.M(2.0f)) - chatAttachAlertPhotoLayout.L0;
                } else if (oibVar != null) {
                    oibVar.b = true;
                    return;
                } else {
                    return;
                }
            }
            int left = L.a.getLeft();
            int i = chatAttachAlertPhotoLayout.L0;
            int i2 = left + i;
            int M = hl.M(2.0f) + (i << 1) + top;
            if (oibVar != null) {
                oibVar.a(left);
                oibVar.a(top);
                oibVar.a(i2);
                oibVar.a(M);
            }
            if (rectF == null || rectF.intersects(left, top, i2, M)) {
                Drawable drawable = this.c;
                if (oibVar != null) {
                    if (this.a != null && ((x52Var2 = chatAttachAlertPhotoLayout.Q) == null || !x52Var2.isInited() || chatAttachAlertPhotoLayout.O)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    oibVar.b(z);
                    if (chatAttachAlertPhotoLayout.Q != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    oibVar.b(z2);
                    if (drawable != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    oibVar.b(z3);
                }
                if (canvas != null) {
                    float M2 = hl.M(16.0f);
                    this.b.rewind();
                    float f = left;
                    float f2 = top;
                    this.b.addRoundRect(f, f2, i2 + M2, M + M2, M2, M2, Path.Direction.CW);
                    canvas.save();
                    canvas.clipPath(this.b);
                    if (this.a != null && ((x52Var = chatAttachAlertPhotoLayout.Q) == null || !x52Var.isInited() || chatAttachAlertPhotoLayout.O)) {
                        this.a.setBounds(left, top, i2, M);
                        this.a.draw(canvas);
                    }
                    x52 x52Var3 = chatAttachAlertPhotoLayout.Q;
                    if (x52Var3 != null) {
                        x52Var3.b = true;
                        canvas.save();
                        canvas.clipRect(left, top, i2, M);
                        canvas.translate(f, f2);
                        chatAttachAlertPhotoLayout.Q.draw(canvas);
                        canvas.restore();
                        chatAttachAlertPhotoLayout.Q.b = false;
                    }
                    if (drawable != null) {
                        int M3 = hl.M(24.0f);
                        int y = uv6.y(7.0f, i2, M3);
                        int M4 = hl.M(7.0f) + top;
                        drawable.setBounds(y, M4, y + M3, M3 + M4);
                        drawable.draw(canvas);
                    }
                    canvas.restore();
                    if (Build.VERSION.SDK_INT < 26) {
                        chatAttachAlertPhotoLayout.F.invalidate();
                    }
                }
            }
        } else if (oibVar != null) {
            oibVar.b = true;
        }
    }

    public final void i() {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeFile(new File(a.h(), "cthumb.jpg").getAbsolutePath());
        } catch (Throwable unused) {
            bitmap = null;
        }
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = this.e;
        if (bitmap != null) {
            this.a = new BitmapDrawable(chatAttachAlertPhotoLayout.getContext().getResources(), bitmap);
        } else {
            this.a = chatAttachAlertPhotoLayout.getContext().getResources().getDrawable(2131231498).mutate();
        }
        n52 n52Var = chatAttachAlertPhotoLayout.F;
        if (n52Var != null) {
            n52Var.invalidate();
        }
    }
}
