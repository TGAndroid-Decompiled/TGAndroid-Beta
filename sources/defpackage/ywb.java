package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class ywb extends td9 {
    public boolean f3;
    public float g3;
    public final cyb h3;

    public ywb(cyb cybVar, Context context) {
        super(context, null);
        this.h3 = cybVar;
    }

    @Override
    public final boolean J0(View view) {
        ue9 U;
        ywb ywbVar = this.h3.w0;
        View G = ywbVar.G(view);
        if (G == null) {
            U = null;
        } else {
            U = ywbVar.U(G);
        }
        if (U != null && U.f == 2) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ue9 U;
        boolean drawChild = super.drawChild(canvas, view, j);
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            ld2Var.getMessageObject();
            ImageReceiver avatarImage = ld2Var.getAvatarImage();
            if (avatarImage != null) {
                int top = view.getTop();
                boolean K2 = ld2Var.K2();
                cyb cybVar = this.h3;
                if (K2 && (U = cybVar.w0.U(view)) != null) {
                    if (cybVar.w0.L(U.b() - 1) != null) {
                        avatarImage.M0 = -pl.M(1000.0f);
                        avatarImage.h(canvas, null);
                        return drawChild;
                    }
                }
                float translationX = ld2Var.getTranslationX();
                int layoutHeight = ld2Var.getLayoutHeight() + view.getTop();
                int measuredHeight = cybVar.w0.getMeasuredHeight() - cybVar.w0.getPaddingBottom();
                if (layoutHeight > measuredHeight) {
                    layoutHeight = measuredHeight;
                }
                if (ld2Var.L2() && (r11 = cybVar.w0.U(view)) != null) {
                    int i = 0;
                    while (i < 20) {
                        i++;
                        ue9 U2 = cybVar.w0.L(U2.b() + 1);
                        if (U2 == null) {
                            break;
                        }
                        View view2 = U2.a;
                        int top2 = view2.getTop();
                        if (layoutHeight - pl.M(48.0f) < view2.getBottom()) {
                            translationX = Math.min(view2.getTranslationX(), translationX);
                        }
                        if ((view2 instanceof ld2) && ((ld2) view2).L2()) {
                            top = top2;
                        } else {
                            top = top2;
                            break;
                        }
                    }
                }
                if (layoutHeight - pl.M(48.0f) < top) {
                    layoutHeight = pl.M(48.0f) + top;
                }
                int i2 = (translationX > 0.0f ? 1 : (translationX == 0.0f ? 0 : -1));
                if (i2 != 0) {
                    canvas.save();
                    canvas.translate(translationX, 0.0f);
                }
                avatarImage.M0 = layoutHeight - pl.M(44.0f);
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
        this.h3.X0();
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        cyb cybVar = this.h3;
        if (action == 1) {
            if (!cybVar.t0 && (cybVar.D1 instanceof d4d) && cybVar.N0[0].getVisibility() == 0) {
                cybVar.k1(0, false, true);
            }
            cybVar.t0 = false;
        }
        if (cybVar.c2) {
            if (motionEvent.getAction() == 0) {
                this.g3 = motionEvent.getX();
                motionEvent.getY();
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.f3 = true;
            } else if (motionEvent.getAction() == 2) {
                if (!this.f3 && Math.abs(this.g3 - motionEvent.getX()) > pl.e) {
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    this.f3 = true;
                }
            } else if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
                this.f3 = false;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            cybVar.U1.a(motionEvent);
        }
        if (!this.f3 && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final void q1(View view, float f, float f2, boolean z) {
        if (z && (view instanceof ld2) && !((ld2) view).E2(f)) {
            return;
        }
        super.q1(view, f, f2, z);
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        cyb cybVar = this.h3;
        int i = 0;
        if (cybVar.L0 != null) {
            int i2 = 0;
            while (true) {
                h3d[] h3dVarArr = cybVar.L0;
                if (i2 >= h3dVarArr.length) {
                    break;
                }
                h3dVarArr[i2].invalidate();
                i2++;
            }
        }
        if (cybVar.M0 != null) {
            while (true) {
                h3d[] h3dVarArr2 = cybVar.M0;
                if (i >= h3dVarArr2.length) {
                    break;
                }
                h3dVarArr2[i].invalidate();
                i++;
            }
        }
        bxb bxbVar = cybVar.F0;
        if (bxbVar != null) {
            bxbVar.invalidate();
        }
        bxb bxbVar2 = cybVar.G0;
        if (bxbVar2 != null) {
            bxbVar2.invalidate();
        }
    }
}
