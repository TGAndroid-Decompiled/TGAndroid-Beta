package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class wj5 implements gk9 {
    private final Path a = new Path();
    public final Paint b;
    public final rk5 c;

    public wj5(rk5 rk5Var) {
        this.c = rk5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void K(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i2 > 0) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            rk5 rk5Var = this.c;
            if (rk5Var.F4 != null) {
                canvas.save();
                if (i2 > 0) {
                    this.a.rewind();
                    this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                    this.a.close();
                    canvas.clipPath(this.a);
                } else {
                    canvas.clipRect(rectF);
                }
                canvas.translate(-rk5Var.C1.getX(), -rk5Var.C1.getY());
                float f4 = rk5Var.G4;
                canvas.scale(f4, f4);
                canvas.drawRenderNode(rk5Var.F4);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean S() {
        return true;
    }

    @Override
    public final void z(View view, vk9 vk9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = vk9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = vk9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        rk5 rk5Var = this.c;
        rk5Var.o1(tL_textWithEntities);
        wi5 wi5Var = rk5Var.z1;
        if (wi5Var.o()) {
            wi5Var.k();
        } else {
            wi5Var.l();
        }
        c93 reactionsWindow = rk5Var.C1.getReactionsWindow();
        if (reactionsWindow != null && !reactionsWindow.r) {
            rk5Var.C1.getReactionsWindow().e();
            rk5Var.C1.k();
        }
    }

    @Override
    public final void O() {
    }
}
