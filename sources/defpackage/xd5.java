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
public final class xd5 extends RecyclerView {
    public final ud5 T0;
    public final Paint U0;
    public RenderNode V0;
    public float W0;
    public View X0;
    public wd5 Y0;
    public md5 Z0;
    public int a1;
    public int b1;
    public int c1;

    public xd5(LaunchActivity launchActivity) {
        super(launchActivity);
        Paint paint = new Paint(1);
        this.U0 = paint;
        this.b1 = Integer.MIN_VALUE;
        this.c1 = Integer.MIN_VALUE;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, ol.M(16.0f), 0, -16777216, Shader.TileMode.CLAMP));
        setLayoutManager(new ls((byte) 7, 1, true));
        i(new bs1((byte) 7));
        ud5 ud5Var = new ud5(this);
        this.T0 = ud5Var;
        setAdapter(ud5Var);
        vd5 vd5Var = new vd5(this);
        vd5Var.m = false;
        vd5Var.C = false;
        vd5Var.o(j63.h);
        vd5Var.n(320L);
        setItemAnimator(vd5Var);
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
        ud5 ud5Var = this.T0;
        if (ud5Var.d && (i2 = ud5Var.e) != -1 && ud5Var.f != null) {
            GroupCallMessagesController.getInstance(i2).unsubscribeFromCallMessages(ud5Var.f.id, ud5Var);
        }
        ud5Var.e = i;
        ud5Var.f = inputGroupCall;
        if (ud5Var.d) {
            ud5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(ud5Var.f.id);
            ud5Var.f();
            GroupCallMessagesController.getInstance(i).subscribeToCallMessages(ud5Var.f.id, ud5Var);
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int measuredHeight = getMeasuredHeight() - this.a1;
        int M = ol.M(16.0f);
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
                    if (childAt instanceof pd5) {
                        pd5 pd5Var = (pd5) childAt;
                        if (pd5Var.getVisibility() == 0) {
                            float x2 = x - childAt.getX();
                            float y2 = y - childAt.getY();
                            nd5 nd5Var = pd5Var.x;
                            if (nd5Var == null) {
                                contains = false;
                            } else {
                                contains = nd5Var.c.contains(x2, y2);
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
        ud5 ud5Var = this.T0;
        ud5Var.d = true;
        int i = ud5Var.e;
        if (i != -1 && ud5Var.f != null) {
            ud5Var.c = GroupCallMessagesController.getInstance(i).getCallMessages(ud5Var.f.id);
            ud5Var.f();
            GroupCallMessagesController.getInstance(ud5Var.e).subscribeToCallMessages(ud5Var.f.id, ud5Var);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ud5 ud5Var = this.T0;
        ud5Var.d = false;
        int i = ud5Var.e;
        if (i != -1 && ud5Var.f != null) {
            GroupCallMessagesController.getInstance(i).unsubscribeFromCallMessages(ud5Var.f.id, ud5Var);
        }
    }

    public void setBlurRoot(View view) {
        this.X0 = view;
    }

    public void setClickCellDelegate(md5 md5Var) {
        this.Z0 = md5Var;
    }

    public void setDelegate(wd5 wd5Var) {
        this.Y0 = wd5Var;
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
