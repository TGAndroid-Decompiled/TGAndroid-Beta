package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.voip.GroupCallMessagesController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class zd5 extends RecyclerView {
    public final wd5 T0;
    public final Paint U0;
    public RenderNode V0;
    public float W0;
    public View X0;
    public yd5 Y0;
    public od5 Z0;
    public int a1;
    public int b1;
    public int c1;

    public zd5(LaunchActivity launchActivity) {
        super(launchActivity);
        Paint paint = new Paint(1);
        this.U0 = paint;
        this.b1 = Integer.MIN_VALUE;
        this.c1 = Integer.MIN_VALUE;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pl.M(16.0f), 0, -16777216, Shader.TileMode.CLAMP));
        setLayoutManager(new ms((byte) 7, 1, true));
        i(new cs1((byte) 7));
        wd5 wd5Var = new wd5(this);
        this.T0 = wd5Var;
        setAdapter(wd5Var);
        xd5 xd5Var = new xd5(this);
        xd5Var.m = false;
        xd5Var.C = false;
        xd5Var.o(k63.h);
        xd5Var.n(320L);
        setItemAnimator(xd5Var);
    }

    private float getMinChildY() {
        int childCount = getChildCount();
        float f = 2.1474836E9f;
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0) {
                f = Math.min(f, childAt.getY());
            }
        }
        return f;
    }

    public final void H0(int i, TLRPC.InputGroupCall inputGroupCall) {
        int i2;
        wd5 wd5Var = this.T0;
        if (wd5Var.d && (i2 = wd5Var.e) != -1 && wd5Var.f != null) {
            GroupCallMessagesController.getInstance(i2).unsubscribeFromCallMessages(wd5Var.f.id, wd5Var);
        }
        wd5Var.e = i;
        wd5Var.f = inputGroupCall;
        if (wd5Var.d) {
            wd5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(wd5Var.f.id);
            wd5Var.f();
            GroupCallMessagesController.getInstance(i).subscribeToCallMessages(wd5Var.f.id, wd5Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int measuredHeight = getMeasuredHeight() - this.a1;
        int M = pl.M(16.0f);
        int i = measuredHeight + M;
        int measuredHeight2 = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        float f = i;
        if (f < getMinChildY()) {
            super.dispatchDraw(canvas);
            return;
        }
        float f2 = measuredHeight;
        float f3 = measuredWidth;
        int saveLayer = canvas.saveLayer(0.0f, f2, f3, f, null);
        canvas.clipRect(0, measuredHeight, measuredWidth, i);
        this.b1 = measuredHeight;
        this.c1 = i;
        super.dispatchDraw(canvas);
        canvas.translate(0.0f, f2);
        canvas.drawRect(0.0f, 0.0f, f3, M, this.U0);
        canvas.restoreToCount(saveLayer);
        canvas.save();
        canvas.clipRect(0, i, measuredWidth, measuredHeight2);
        this.b1 = i;
        this.c1 = getMeasuredHeight();
        super.dispatchDraw(canvas);
        canvas.restore();
        this.b1 = Integer.MIN_VALUE;
        this.c1 = Integer.MIN_VALUE;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean contains;
        if (motionEvent.getAction() == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (y >= getMeasuredHeight() - this.a1) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    if (childAt instanceof rd5) {
                        rd5 rd5Var = (rd5) childAt;
                        if (rd5Var.getVisibility() == 0) {
                            float x2 = x - childAt.getX();
                            float y2 = y - childAt.getY();
                            pd5 pd5Var = rd5Var.x;
                            if (pd5Var == null) {
                                contains = false;
                            } else {
                                contains = pd5Var.c.contains(x2, y2);
                            }
                            if (!contains) {
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.b1 != Integer.MIN_VALUE && view.getY() + view.getHeight() < this.b1) {
            return true;
        }
        if (this.c1 != Integer.MIN_VALUE && view.getY() > this.c1) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        wd5 wd5Var = this.T0;
        wd5Var.d = true;
        int i = wd5Var.e;
        if (i != -1 && wd5Var.f != null) {
            wd5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(wd5Var.f.id);
            wd5Var.f();
            GroupCallMessagesController.getInstance(wd5Var.e).subscribeToCallMessages(wd5Var.f.id, wd5Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wd5 wd5Var = this.T0;
        wd5Var.d = false;
        int i = wd5Var.e;
        if (i != -1 && wd5Var.f != null) {
            GroupCallMessagesController.getInstance(i).unsubscribeFromCallMessages(wd5Var.f.id, wd5Var);
        }
    }

    public void setBlurRoot(View view) {
        this.X0 = view;
    }

    public void setClickCellDelegate(od5 od5Var) {
        this.Z0 = od5Var;
    }

    public void setDelegate(yd5 yd5Var) {
        this.Y0 = yd5Var;
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            invalidate();
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).invalidate();
            }
        }
    }

    public void setVisibleHeight(int i) {
        if (this.a1 != i) {
            this.a1 = i;
            invalidate();
        }
    }
}
