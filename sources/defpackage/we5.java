package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class we5 extends RadialProgressView {
    public final byte O = 0;
    public final Paint P;
    public final Object Q;

    public we5(af5 af5Var, Context context) {
        super(context, null);
        this.Q = af5Var;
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
                af5 af5Var = (af5) obj;
                ne0 ne0Var = af5Var.b;
                if (ne0Var.getImageReceiver().E() && ne0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (ne0Var.getAlpha() * ne0Var.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                af5Var.y.setProgressColor(yn2.o(-1, (int) (ne0Var.getAlpha() * ne0Var.getImageReceiver().i1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                av8 av8Var = profileActivity.f0;
                if (av8Var != null && av8Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (profileActivity.f0.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                qga qgaVar = (qga) obj;
                ne0 ne0Var2 = qgaVar.H;
                if (ne0Var2 != null && ne0Var2.getImageReceiver().E()) {
                    paint.setAlpha((int) (qgaVar.H.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public we5(qga qgaVar, Context context) {
        super(context, null);
        this.Q = qgaVar;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    public we5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.Q = profileActivity;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }
}
