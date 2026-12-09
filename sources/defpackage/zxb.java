package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class zxb extends hf9 {
    public boolean g3;
    public float h3;
    public final dzb i3;

    public zxb(dzb dzbVar, Context context) {
        super(context, null);
        this.i3 = dzbVar;
    }

    @Override
    public final boolean K0(View view) {
        ig9 U;
        zxb zxbVar = this.i3.w0;
        View G = zxbVar.G(view);
        if (G == null) {
            U = null;
        } else {
            U = zxbVar.U(G);
        }
        if (U != null && U.f == 2) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ig9 U;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof vd2) {
            vd2 vd2Var = (vd2) view;
            vd2Var.getMessageObject();
            ImageReceiver avatarImage = vd2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean I2 = vd2Var.I2();
                dzb dzbVar = this.i3;
                if (I2 && (U = dzbVar.w0.U(view)) != null) {
                    if (dzbVar.w0.L(U.b() - 1) != null) {
                        avatarImage.M0 = -bm.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = vd2Var.getTranslationX();
                int layoutHeight = vd2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = dzbVar.w0.getMeasuredHeight() - dzbVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (vd2Var.J2() && (r11 = dzbVar.w0.U(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        ig9 U2 = dzbVar.w0.L(U2.b() + 1);
                        if (U2 == null) {
                            break;
                        }
                        View view2 = U2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - bm.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if ((view2 instanceof vd2) && ((vd2) view2).J2()) {
                            top = top2;
                        } else {
                            top = top2;
                            break;
                        }
                    }
                }
                if (layoutHeight - bm.M(48.0f) < top) {
                    layoutHeight = bm.M(48.0f) + top;
                }
                int i2 = (translationX > 0.0f ? 1 : (translationX == 0.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.M0 = layoutHeight - bm.M(44.0f);
                avatarImage.h(canvas, null);
                if (i2 != 0) {
                    canvas.restore();
                }
            }
        }
        return drawChild;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.i3.X0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        dzb dzbVar = this.i3;
        if (action == 1) {
            if (!dzbVar.t0 && (dzbVar.D1 instanceof g5d) && dzbVar.N0[0].getVisibility() == 0) {
                dzbVar.k1(0, false, true);
            }
            dzbVar.t0 = false;
        }
        if (dzbVar.c2) {
            if (motionEvent.getAction() == 0) {
                this.h3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.g3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.g3 && Math.abs(this.h3 - motionEvent.getX()) > bm.e) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    this.g3 = true;
                }
            } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.g3 = false;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            dzbVar.U1.a(motionEvent);
        }
        if (!this.g3 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void r1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof vd2) && !((vd2) view).C2(f)) {
            return;
        }
        super.r1(view, f, f2, z);
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        dzb dzbVar = this.i3;
        int i = 0;
        if (dzbVar.L0 != null) {
            int i2 = 0;
            while (true) {
                j4d[] j4dVarArr = dzbVar.L0;
                if (i2 >= j4dVarArr.length) {
                    break;
                }
                j4dVarArr[i2].invalidate();
                i2++;
            }
        }
        if (dzbVar.M0 != null) {
            while (true) {
                j4d[] j4dVarArr2 = dzbVar.M0;
                if (i >= j4dVarArr2.length) {
                    break;
                }
                j4dVarArr2[i].invalidate();
                i++;
            }
        }
        cyb cybVar = dzbVar.F0;
        if (cybVar != null) {
            cybVar.invalidate();
        }
        cyb cybVar2 = dzbVar.G0;
        if (cybVar2 != null) {
            cybVar2.invalidate();
        }
    }
}
