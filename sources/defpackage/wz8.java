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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public abstract class wz8 extends FrameLayout implements kvb {
    public final hy8 a;
    public final TextView b;
    public final yk2 c;
    public final sh3 d;
    public boolean e;
    public final zm f;
    public final lf6 h;
    public boolean n;

    public wz8(e eVar, hy8 hy8Var) {
        super(eVar.getContext());
        n63 n63Var = n63.h;
        this.f = new zm(320L, n63Var);
        this.n = false;
        Context context = eVar.getContext();
        this.a = hy8Var;
        LinearLayout j = to9.j(context, 0);
        addView(j, n0f.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(fg6.M0(2131746360, null));
        j.addView(textView, n0f.r(-2, -2, 51));
        yk2 yk2Var = new yk2(context);
        this.c = yk2Var;
        yk2Var.getDrawable().r(true, true);
        yk2Var.b(0.3f, 165L, n63Var);
        yk2Var.setTypeface(ul.o());
        yk2Var.setTextSize(ul.M(11.0f));
        yk2Var.setPadding(ul.M(4.33f), 0, ul.M(4.33f), 0);
        yk2Var.setGravity(3);
        j.addView(yk2Var, n0f.t(-1, 17, 51, 4, 1, 4, 0));
        sh3 sh3Var = new sh3(null, context, true, uic.t0, hy8Var);
        this.d = sh3Var;
        sh3Var.setBackgroundColor(0);
        sh3Var.setDialogCellDelegate(new tz8((ly8) this, eVar, context));
        sh3Var.H = (byte) 15;
        sh3Var.I = (byte) 83;
        addView(sh3Var, n0f.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        lf6 lf6Var = new lf6();
        this.h = lf6Var;
        int i = svb.i6;
        lf6Var.f(svb.r1(1.25f, svb.w0(i, hy8Var)), svb.r1(0.8f, svb.w0(i, hy8Var)));
        lf6Var.j(8.0f);
    }

    public final void a(ArrayList arrayList, TLRPC.Chat chat) {
        boolean z;
        float f;
        float f2;
        String S;
        boolean z2;
        float f3;
        boolean z3 = this.n;
        if (chat != null && chat.participants_count <= 0) {
            z = false;
        } else {
            z = true;
        }
        yk2 yk2Var = this.c;
        yk2Var.a();
        float f4 = 0.0f;
        yk2Var.setPivotX(0.0f);
        float f5 = 1.0f;
        if (z3) {
            ViewPropertyAnimator animate = yk2Var.animate();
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
            scaleX.scaleY(f5).setDuration(420L).setInterpolator(n63.h).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            yk2Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            yk2Var.setScaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            yk2Var.setScaleY(f4);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean C1 = ul.C1();
            int i = chat.participants_count;
            if (C1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = fg6.S(iArr, i);
            }
            yk2Var.c(fg6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            sh3 sh3Var = this.d;
            if (z2) {
                sh3Var.e0(-chat.id, null, 0, false, z3);
            } else {
                k97 k97Var = (k97) f10.g(1, arrayList);
                long j = -chat.id;
                int i2 = k97Var.k.date;
                if (sh3Var.H0 != j) {
                    sh3Var.x4 = -1;
                }
                sh3Var.H0 = j;
                sh3Var.B4 = System.currentTimeMillis();
                sh3Var.f1 = k97Var;
                sh3Var.u2 = false;
                sh3Var.N0 = false;
                sh3Var.R0 = i2;
                int i3 = k97Var.k.edit_date;
                sh3Var.S0 = 0;
                sh3Var.T0 = false;
                sh3Var.l1 = k97Var.f1();
                sh3Var.U0 = 0;
                sh3Var.V0 = 0;
                sh3Var.W0 = 0;
                sh3Var.X0 = k97Var.F4();
                sh3Var.g1 = arrayList;
                k97 k97Var2 = sh3Var.f1;
                if (k97Var2 != null) {
                    sh3Var.Y0 = k97Var2.k.send_state;
                }
                sh3Var.j0(0, z3);
            }
        }
        if (!z3) {
            this.f.f(this.e, true);
        }
        invalidate();
        this.n = true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.L6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            lf6 lf6Var = this.h;
            lf6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = ul.P;
            sh3 sh3Var = this.d;
            rectF.set(sh3Var.getX() + ul.M(sh3Var.I + 6), sh3Var.getY() + ul.M(38.0f), (getWidth() * 0.5f) + sh3Var.getX() + ul.M(sh3Var.I + 6), sh3Var.getY() + ul.M(46.33f));
            lf6Var.e(rectF);
            lf6Var.draw(canvas);
            rectF.set(sh3Var.getX() + ul.M(sh3Var.I + 6), sh3Var.getY() + ul.M(56.0f), (getWidth() * 0.36f) + sh3Var.getX() + ul.M(sh3Var.I + 6), sh3Var.getY() + ul.M(64.33f));
            lf6Var.e(rectF);
            lf6Var.draw(canvas);
            rectF.set(((sh3Var.getX() + sh3Var.getWidth()) - ul.M(16.0f)) - ul.M(43.0f), sh3Var.getY() + ul.M(12.0f), (sh3Var.getX() + sh3Var.getWidth()) - ul.M(16.0f), sh3Var.getY() + ul.M(20.33f));
            lf6Var.e(rectF);
            lf6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int w0 = svb.w0(svb.L6, this.a);
        RectF rectF = ProfileActivity.s7;
        yk2 yk2Var = this.c;
        yk2Var.setTextColor(w0);
        yk2Var.setBackground(svb.c0(ul.M(9.0f), ul.M(9.0f), svb.r1(0.1f, w0)));
        this.b.setTextColor(w0);
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.h != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
