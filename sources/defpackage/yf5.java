package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class yf5 extends RadialProgressView {
    public final byte O = 0;
    public final Paint P;
    public final Object Q;

    public yf5(cg5 cg5Var, Context context) {
        super(context, null);
        this.Q = cg5Var;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        byte b = this.O;
        Object obj = this.Q;
        Paint paint = this.P;
        switch (b) {
            case 0:
                cg5 cg5Var = (cg5) obj;
                bf0 bf0Var = cg5Var.b;
                if (bf0Var.getImageReceiver().E() && bf0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (bf0Var.getAlpha() * bf0Var.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                cg5Var.y.setProgressColor(mo2.o(-1, (int) (bf0Var.getAlpha() * bf0Var.getImageReceiver().i1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                yw8 yw8Var = profileActivity.f0;
                if (yw8Var != null && yw8Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (profileActivity.f0.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                nia niaVar = (nia) obj;
                bf0 bf0Var2 = niaVar.H;
                if (bf0Var2 != null && bf0Var2.getImageReceiver().E()) {
                    paint.setAlpha((int) (niaVar.H.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public yf5(nia niaVar, Context context) {
        super(context, null);
        this.Q = niaVar;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    public yf5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.Q = profileActivity;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }
}
