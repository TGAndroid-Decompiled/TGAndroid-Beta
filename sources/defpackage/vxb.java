package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class vxb extends ye9 {
    public boolean g3;
    public float h3;
    public final zyb i3;

    public vxb(zyb zybVar, Context context) {
        super(context, null);
        this.i3 = zybVar;
    }

    @Override
    public final boolean K0(View view) {
        zf9 U;
        vxb vxbVar = this.i3.w0;
        View G = vxbVar.G(view);
        if (G == null) {
            U = null;
        } else {
            U = vxbVar.U(G);
        }
        if (U != null && U.f == 2) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        zf9 U;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof td2) {
            td2 td2Var = (td2) view;
            td2Var.getMessageObject();
            ImageReceiver avatarImage = td2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean M2 = td2Var.M2();
                zyb zybVar = this.i3;
                if (M2 && (U = zybVar.w0.U(view)) != null) {
                    if (zybVar.w0.L(U.b() - 1) != null) {
                        avatarImage.M0 = -am.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = td2Var.getTranslationX();
                int layoutHeight = td2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = zybVar.w0.getMeasuredHeight() - zybVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (td2Var.N2() && (r11 = zybVar.w0.U(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        zf9 U2 = zybVar.w0.L(U2.b() + 1);
                        if (U2 == null) {
                            break;
                        }
                        View view2 = U2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - am.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if ((view2 instanceof td2) && ((td2) view2).N2()) {
                            top = top2;
                        } else {
                            top = top2;
                            break;
                        }
                    }
                }
                if (layoutHeight - am.M(48.0f) < top) {
                    layoutHeight = am.M(48.0f) + top;
                }
                int i2 = (translationX > 0.0f ? 1 : (translationX == 0.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.M0 = layoutHeight - am.M(44.0f);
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
        this.i3.Y0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        zyb zybVar = this.i3;
        if (action == 1) {
            if (!zybVar.t0 && (zybVar.D1 instanceof w4d) && zybVar.N0[0].getVisibility() == 0) {
                zybVar.l1(0, false, true);
            }
            zybVar.t0 = false;
        }
        if (zybVar.c2) {
            if (motionEvent.getAction() == 0) {
                this.h3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.g3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.g3 && Math.abs(this.h3 - motionEvent.getX()) > am.e) {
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
            zybVar.U1.a(motionEvent);
        }
        if (!this.g3 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void r1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof td2) && !((td2) view).F2(f)) {
            return;
        }
        super.r1(view, f, f2, z);
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        zyb zybVar = this.i3;
        int i = 0;
        if (zybVar.L0 != null) {
            int i2 = 0;
            while (true) {
                z3d[] z3dVarArr = zybVar.L0;
                if (i2 >= z3dVarArr.length) {
                    break;
                }
                z3dVarArr[i2].invalidate();
                i2++;
            }
        }
        if (zybVar.M0 != null) {
            while (true) {
                z3d[] z3dVarArr2 = zybVar.M0;
                if (i >= z3dVarArr2.length) {
                    break;
                }
                z3dVarArr2[i].invalidate();
                i++;
            }
        }
        yxb yxbVar = zybVar.F0;
        if (yxbVar != null) {
            yxbVar.invalidate();
        }
        yxb yxbVar2 = zybVar.G0;
        if (yxbVar2 != null) {
            yxbVar2.invalidate();
        }
    }
}
