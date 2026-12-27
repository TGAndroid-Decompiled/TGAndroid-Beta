package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class zn5 extends RadialProgressView {
    public final byte R = 0;
    public final Paint S;
    public final Object T;

    public zn5(do5 do5Var, Context context) {
        super(context, null);
        this.T = do5Var;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.R;
        Object obj = this.T;
        Paint paint = this.S;
        switch (b) {
            case 0:
                do5 do5Var = (do5) obj;
                vg0 vg0Var = do5Var.b;
                if (vg0Var.getImageReceiver().D() && vg0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (vg0Var.getAlpha() * vg0Var.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                do5Var.y.setProgressColor(gr2.p(-1, (int) (vg0Var.getAlpha() * vg0Var.getImageReceiver().l1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                n79 n79Var = profileActivity.i0;
                if (n79Var != null && n79Var.getImageReceiver().D()) {
                    paint.setAlpha((int) (profileActivity.i0.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                jua juaVar = (jua) obj;
                vg0 vg0Var2 = juaVar.K;
                if (vg0Var2 != null && vg0Var2.getImageReceiver().D()) {
                    paint.setAlpha((int) (juaVar.K.getImageReceiver().l1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public zn5(jua juaVar, Context context) {
        super(context, null);
        this.T = juaVar;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }

    public zn5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.T = profileActivity;
        Paint paint = new Paint(1);
        this.S = paint;
        paint.setColor(1426063360);
    }
}
