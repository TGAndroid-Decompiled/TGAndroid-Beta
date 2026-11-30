package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.ProfileActivity;
public final class xd5 extends RadialProgressView {
    public final byte O = 0;
    public final Paint P;
    public final Object Q;

    public xd5(be5 be5Var, Context context) {
        super(context, null);
        this.Q = be5Var;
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
                be5 be5Var = (be5) obj;
                de0 de0Var = be5Var.b;
                if (de0Var.getImageReceiver().E() && de0Var.getAlpha() > 0.0f) {
                    paint.setAlpha((int) (de0Var.getAlpha() * de0Var.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                be5Var.y.setProgressColor(fn2.o(-1, (int) (de0Var.getAlpha() * de0Var.getImageReceiver().i1 * 255.0f)));
                super.onDraw(canvas);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                wt8 wt8Var = profileActivity.f0;
                if (wt8Var != null && wt8Var.getImageReceiver().E()) {
                    paint.setAlpha((int) (profileActivity.f0.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
            default:
                mfa mfaVar = (mfa) obj;
                de0 de0Var2 = mfaVar.H;
                if (de0Var2 != null && de0Var2.getImageReceiver().E()) {
                    paint.setAlpha((int) (mfaVar.H.getImageReceiver().i1 * 85.0f));
                    canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, getMeasuredWidth() / 2.0f, paint);
                }
                super.onDraw(canvas);
                return;
        }
    }

    public xd5(mfa mfaVar, Context context) {
        super(context, null);
        this.Q = mfaVar;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }

    public xd5(ProfileActivity profileActivity, Context context) {
        super(context, null);
        this.Q = profileActivity;
        Paint paint = new Paint(1);
        this.P = paint;
        paint.setColor(1426063360);
    }
}
