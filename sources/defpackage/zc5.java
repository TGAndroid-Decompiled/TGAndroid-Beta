package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zc5 implements b99 {
    private final Path a = new Path();
    public final Paint b;
    public final rd5 c;

    public zc5(rd5 rd5Var) {
        this.c = rd5Var;
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-14603467);
    }

    @Override
    public final boolean C0() {
        return false;
    }

    @Override
    public final boolean O1() {
        return true;
    }

    @Override
    public final void o0(View view, p99 p99Var, boolean z, boolean z2) {
        ?? tLObject = new TLObject();
        String str = p99Var.f;
        if (str == null) {
            str = "👍";
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        tL_textWithEntities.text = str;
        long j = p99Var.g;
        if (j != 0) {
            tLObject.document_id = j;
            tLObject.offset = 0;
            tLObject.length = str.length();
            tL_textWithEntities.entities.add(tLObject);
        }
        rd5 rd5Var = this.c;
        rd5Var.p1(tL_textWithEntities);
        jc5 jc5Var = rd5Var.z1;
        if (jc5Var.o()) {
            jc5Var.k();
        } else {
            jc5Var.l();
        }
        n53 reactionsWindow = rd5Var.C1.getReactionsWindow();
        if (reactionsWindow != null && !reactionsWindow.r) {
            rd5Var.C1.getReactionsWindow().e();
            rd5Var.C1.k();
        }
    }

    @Override
    public final void o1(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        int i2 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i2 > 0) {
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            canvas.drawRect(rectF, paint);
        }
        if (Build.VERSION.SDK_INT >= 29 && canvas.isHardwareAccelerated()) {
            rd5 rd5Var = this.c;
            if (rd5Var.F4 != null) {
                canvas.save();
                if (i2 > 0) {
                    this.a.rewind();
                    this.a.addRoundRect(rectF, f, f, Path.Direction.CW);
                    this.a.close();
                    canvas.clipPath(this.a);
                } else {
                    canvas.clipRect(rectF);
                }
                canvas.translate(-rd5Var.C1.getX(), -rd5Var.C1.getY());
                float f4 = rd5Var.G4;
                canvas.scale(f4, f4);
                canvas.drawRenderNode(rd5Var.F4);
                canvas.restore();
            }
        }
    }

    @Override
    public final boolean p0() {
        return false;
    }

    @Override
    public final void p1() {
    }
}
