package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public abstract class y29 extends FrameLayout implements rle {
    public final ule a;
    public final TextView b;
    public final xk2 c;
    public final yi3 d;
    public boolean e;
    public final sn f;
    public final uh6 h;
    public boolean n;

    public y29(e eVar) {
        super(eVar.getContext());
        i63 i63Var = i63.h;
        this.f = new sn(320L, i63Var);
        this.n = false;
        Context context = eVar.getContext();
        ule resourceProvider = eVar.getResourceProvider();
        this.a = resourceProvider;
        LinearLayout j = y69.j(context, 0);
        addView(j, euh.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(fj6.M0(2131746216, null));
        j.addView(textView, euh.r(-2, -2, 51));
        xk2 xk2Var = new xk2(context);
        this.c = xk2Var;
        xk2Var.getDrawable().r(true, true);
        xk2Var.b(0.3f, 165L, i63Var);
        xk2Var.setTypeface(nm.o());
        xk2Var.setTextSize(nm.M(11.0f));
        xk2Var.setPadding(nm.M(4.33f), 0, nm.M(4.33f), 0);
        xk2Var.setGravity(3);
        j.addView(xk2Var, euh.t(-1, 17, 51, 4, 1, 4, 0));
        yi3 yi3Var = new yi3(null, context, true, t9f.w0, resourceProvider);
        this.d = yi3Var;
        yi3Var.setBackgroundColor(0);
        yi3Var.setDialogCellDelegate(new v29((p19) this, eVar, context));
        yi3Var.K = (byte) 15;
        yi3Var.L = (byte) 83;
        addView(yi3Var, euh.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        uh6 uh6Var = new uh6();
        this.h = uh6Var;
        int i = yle.c6;
        uh6Var.f(yle.q1(1.25f, yle.u0(i, resourceProvider)), yle.q1(0.8f, yle.u0(i, resourceProvider)));
        uh6Var.j(8.0f);
    }

    public final void a(bxb bxbVar, ArrayList arrayList) {
        boolean z;
        float f;
        float f2;
        String S;
        boolean z2;
        float f3;
        boolean z3 = this.n;
        if (bxbVar != null && bxbVar.participants_count <= 0) {
            z = false;
        } else {
            z = true;
        }
        xk2 xk2Var = this.c;
        xk2Var.a();
        float f4 = 0.0f;
        xk2Var.setPivotX(0.0f);
        float f5 = 1.0f;
        if (z3) {
            ViewPropertyAnimator animate = xk2Var.animate();
            if (z) {
                f4 = 1.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f4);
            if (z) {
                f3 = 1.0f;
            } else {
                f3 = 0.8f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f3);
            if (!z) {
                f5 = 0.8f;
            }
            scaleX.scaleY(f5).setDuration(420L).setInterpolator(i63.h).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            xk2Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            xk2Var.setScaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            xk2Var.setScaleY(f4);
        }
        if (bxbVar != null) {
            int[] iArr = new int[1];
            boolean E1 = nm.E1();
            int i = bxbVar.participants_count;
            if (E1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = fj6.S(iArr, i);
            }
            xk2Var.c(fj6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            yi3 yi3Var = this.d;
            if (z2) {
                yi3Var.d0(-bxbVar.id, null, 0, false, z3);
            } else {
                dc7 dc7Var = (dc7) h50.g(1, arrayList);
                long j = -bxbVar.id;
                int i2 = dc7Var.k.date;
                if (yi3Var.K0 != j) {
                    yi3Var.B4 = -1;
                }
                yi3Var.K0 = j;
                yi3Var.F4 = System.currentTimeMillis();
                yi3Var.i1 = dc7Var;
                yi3Var.y2 = false;
                yi3Var.Q0 = false;
                yi3Var.U0 = i2;
                int i3 = dc7Var.k.edit_date;
                yi3Var.V0 = 0;
                yi3Var.W0 = false;
                yi3Var.o1 = dc7Var.j1();
                yi3Var.X0 = 0;
                yi3Var.Y0 = 0;
                yi3Var.Z0 = 0;
                yi3Var.a1 = dc7Var.T4();
                yi3Var.j1 = arrayList;
                dc7 dc7Var2 = yi3Var.i1;
                if (dc7Var2 != null) {
                    yi3Var.b1 = dc7Var2.k.send_state;
                }
                yi3Var.j0(0, z3);
            }
        }
        if (!z3) {
            this.f.g(this.e, true);
        }
        invalidate();
        this.n = true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.F6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float e = this.f.e(this.e);
        if (e > 0.0f) {
            uh6 uh6Var = this.h;
            uh6Var.setAlpha((int) (e * 255.0f));
            RectF rectF = nm.P;
            yi3 yi3Var = this.d;
            rectF.set(yi3Var.getX() + nm.M(yi3Var.L + 6), yi3Var.getY() + nm.M(38.0f), (getWidth() * 0.5f) + yi3Var.getX() + nm.M(yi3Var.L + 6), yi3Var.getY() + nm.M(46.33f));
            uh6Var.e(rectF);
            uh6Var.draw(canvas);
            rectF.set(yi3Var.getX() + nm.M(yi3Var.L + 6), yi3Var.getY() + nm.M(56.0f), (getWidth() * 0.36f) + yi3Var.getX() + nm.M(yi3Var.L + 6), yi3Var.getY() + nm.M(64.33f));
            uh6Var.e(rectF);
            uh6Var.draw(canvas);
            rectF.set(((yi3Var.getX() + yi3Var.getWidth()) - nm.M(16.0f)) - nm.M(43.0f), yi3Var.getY() + nm.M(12.0f), (yi3Var.getX() + yi3Var.getWidth()) - nm.M(16.0f), yi3Var.getY() + nm.M(20.33f));
            uh6Var.e(rectF);
            uh6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int u0 = yle.u0(yle.F6, this.a);
        RectF rectF = ProfileActivity.o7;
        xk2 xk2Var = this.c;
        xk2Var.setTextColor(u0);
        xk2Var.setBackground(yle.a0(nm.M(9.0f), nm.M(9.0f), yle.q1(0.1f, u0)));
        this.b.setTextColor(u0);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.h != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
