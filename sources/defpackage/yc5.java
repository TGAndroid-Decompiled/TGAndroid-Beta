package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class yc5 implements hb9 {
    private final Path a = new Path();
    public final Paint b;
    public final td5 c;

    public yc5(td5 td5Var) {
        this.c = td5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override
    public final boolean E() {
        return true;
    }

    @Override
    public final void p(View view, wb9 wb9Var, boolean z, boolean z2) {
        TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
        String str = wb9Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = wb9Var.g;
        if (j != 0) {
            tL_messageEntityCustomEmoji.document_id = j;
            tL_messageEntityCustomEmoji.offset = 0;
            tL_messageEntityCustomEmoji.length = str.length();
            tL_textWithEntities.entities.add(tL_messageEntityCustomEmoji);
        }
        td5 td5Var = this.c;
        td5Var.o1(tL_textWithEntities);
        yb5 yb5Var = td5Var.w1;
        if (yb5Var.o()) {
            yb5Var.k();
        } else {
            yb5Var.l();
        }
        h73 reactionsWindow = td5Var.z1.getReactionsWindow();
        if (reactionsWindow != null && !reactionsWindow.r) {
            td5Var.z1.getReactionsWindow().e();
            td5Var.z1.k();
        }
    }

    @Override
    public final boolean r() {
        return false;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void v(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i2 > 0) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            td5 td5Var = this.c;
            if (td5Var.C4 != null) {
                canvas.save();
                if (i2 > 0) {
                    this.a.rewind();
                    this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                    this.a.close();
                    canvas.clipPath(this.a);
                } else {
                    canvas.clipRect(rectF);
                }
                canvas.translate(-td5Var.z1.getX(), -td5Var.z1.getY());
                float f4 = td5Var.D4;
                canvas.scale(f4, f4);
                canvas.drawRenderNode(td5Var.C4);
                canvas.restore();
            }
        }
    }

    @Override
    public final void z() {
    }
}
