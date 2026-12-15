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
public abstract class z19 extends FrameLayout implements vxb {
    public final k09 a;
    public final TextView b;
    public final ol2 c;
    public final ki3 d;
    public boolean e;
    public final gn f;
    public final nh6 h;
    public boolean n;

    public z19(e eVar, k09 k09Var) {
        super(eVar.getContext());
        f73 f73Var = f73.h;
        this.f = new gn(320L, f73Var);
        this.n = false;
        Context context = eVar.getContext();
        this.a = k09Var;
        LinearLayout i = ps9.i(context, 0);
        addView(i, h3f.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(hi6.M0(2131746327, null));
        i.addView(textView, h3f.r(-2, -2, 51));
        ol2 ol2Var = new ol2(context);
        this.c = ol2Var;
        ol2Var.getDrawable().r(true, true);
        ol2Var.b(0.3f, 165L, f73Var);
        ol2Var.setTypeface(bm.o());
        ol2Var.setTextSize(bm.M(11.0f));
        ol2Var.setPadding(bm.M(4.33f), 0, bm.M(4.33f), 0);
        ol2Var.setGravity(3);
        i.addView(ol2Var, h3f.t(-1, 17, 51, 4, 1, 4, 0));
        ki3 ki3Var = new ki3(null, context, true, dlc.t0, k09Var);
        this.d = ki3Var;
        ki3Var.setBackgroundColor(0);
        ki3Var.setDialogCellDelegate(new w19((o09) this, eVar, context));
        ki3Var.H = (byte) 15;
        ki3Var.I = (byte) 83;
        addView(ki3Var, h3f.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        nh6 nh6Var = new nh6();
        this.h = nh6Var;
        int i2 = cyb.c6;
        nh6Var.g(cyb.p1(1.25f, cyb.u0(i2, k09Var)), cyb.p1(0.8f, cyb.u0(i2, k09Var)));
        nh6Var.k(8.0f);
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
        ol2 ol2Var = this.c;
        ol2Var.a();
        float f4 = 0.0f;
        ol2Var.setPivotX(0.0f);
        float f5 = 1.0f;
        if (z3) {
            ViewPropertyAnimator animate = ol2Var.animate();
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
            scaleX.scaleY(f5).setDuration(420L).setInterpolator(f73.h).start();
        } else {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ol2Var.setAlpha(f);
            if (z) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ol2Var.setScaleX(f2);
            if (z) {
                f4 = 1.0f;
            }
            ol2Var.setScaleY(f4);
        }
        if (chat != null) {
            int[] iArr = new int[1];
            boolean D1 = bm.D1();
            int i = chat.participants_count;
            if (D1) {
                iArr[0] = i;
                S = String.valueOf(i);
            } else {
                S = hi6.S(iArr, i);
            }
            ol2Var.c(hi6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            ki3 ki3Var = this.d;
            if (z2) {
                ki3Var.d0(-chat.id, null, 0, false, z3);
            } else {
                ab7 ab7Var = (ab7) o40.h(1, arrayList);
                long j = -chat.id;
                int i2 = ab7Var.k.date;
                if (ki3Var.H0 != j) {
                    ki3Var.x4 = -1;
                }
                ki3Var.H0 = j;
                ki3Var.B4 = System.currentTimeMillis();
                ki3Var.f1 = ab7Var;
                ki3Var.u2 = false;
                ki3Var.N0 = false;
                ki3Var.R0 = i2;
                int i3 = ab7Var.k.edit_date;
                ki3Var.S0 = 0;
                ki3Var.T0 = false;
                ki3Var.l1 = ab7Var.f1();
                ki3Var.U0 = 0;
                ki3Var.V0 = 0;
                ki3Var.W0 = 0;
                ki3Var.X0 = ab7Var.H4();
                ki3Var.g1 = arrayList;
                ab7 ab7Var2 = ki3Var.f1;
                if (ab7Var2 != null) {
                    ki3Var.Y0 = ab7Var2.k.send_state;
                }
                ki3Var.i0(0, z3);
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
        hashSet.add(Integer.valueOf(cyb.F6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            nh6 nh6Var = this.h;
            nh6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = bm.P;
            ki3 ki3Var = this.d;
            rectF.set(ki3Var.getX() + bm.M(ki3Var.I + 6), ki3Var.getY() + bm.M(38.0f), (getWidth() * 0.5f) + ki3Var.getX() + bm.M(ki3Var.I + 6), ki3Var.getY() + bm.M(46.33f));
            nh6Var.f(rectF);
            nh6Var.draw(canvas);
            rectF.set(ki3Var.getX() + bm.M(ki3Var.I + 6), ki3Var.getY() + bm.M(56.0f), (getWidth() * 0.36f) + ki3Var.getX() + bm.M(ki3Var.I + 6), ki3Var.getY() + bm.M(64.33f));
            nh6Var.f(rectF);
            nh6Var.draw(canvas);
            rectF.set(((ki3Var.getX() + ki3Var.getWidth()) - bm.M(16.0f)) - bm.M(43.0f), ki3Var.getY() + bm.M(12.0f), (ki3Var.getX() + ki3Var.getWidth()) - bm.M(16.0f), ki3Var.getY() + bm.M(20.33f));
            nh6Var.f(rectF);
            nh6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int u0 = cyb.u0(cyb.F6, this.a);
        RectF rectF = ProfileActivity.s7;
        ol2 ol2Var = this.c;
        ol2Var.setTextColor(u0);
        ol2Var.setBackground(cyb.Z(bm.M(9.0f), bm.M(9.0f), cyb.p1(0.1f, u0)));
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
