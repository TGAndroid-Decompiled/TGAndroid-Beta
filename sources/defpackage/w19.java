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
public abstract class w19 extends FrameLayout implements oxb {
    public final f09 a;
    public final TextView b;
    public final ol2 c;
    public final ji3 d;
    public boolean e;
    public final gn f;
    public final lh6 h;
    public boolean n;

    public w19(e eVar, f09 f09Var) {
        super(eVar.getContext());
        f73 f73Var = f73.h;
        this.f = new gn(320L, f73Var);
        this.n = false;
        Context context = eVar.getContext();
        this.a = f09Var;
        LinearLayout i = ms9.i(context, 0);
        addView(i, x2f.d(-1, -2.0f, 55, 16.66f, 11.6f, 16.66f, 0.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTypeface(bm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(fi6.M0(2131746327, null));
        i.addView(textView, x2f.r(-2, -2, 51));
        ol2 ol2Var = new ol2(context);
        this.c = ol2Var;
        ol2Var.getDrawable().r(true, true);
        ol2Var.b(0.3f, 165L, f73Var);
        ol2Var.setTypeface(bm.o());
        ol2Var.setTextSize(bm.M(11.0f));
        ol2Var.setPadding(bm.M(4.33f), 0, bm.M(4.33f), 0);
        ol2Var.setGravity(3);
        i.addView(ol2Var, x2f.t(-1, 17, 51, 4, 1, 4, 0));
        ji3 ji3Var = new ji3(null, context, true, wkc.t0, f09Var);
        this.d = ji3Var;
        ji3Var.setBackgroundColor(0);
        ji3Var.setDialogCellDelegate(new t19((l09) this, eVar, context));
        ji3Var.H = (byte) 15;
        ji3Var.I = (byte) 83;
        addView(ji3Var, x2f.e(-1, -2, 87));
        updateColors();
        setWillNotDraw(false);
        lh6 lh6Var = new lh6();
        this.h = lh6Var;
        int i2 = vxb.c6;
        lh6Var.g(vxb.p1(1.25f, vxb.u0(i2, f09Var)), vxb.p1(0.8f, vxb.u0(i2, f09Var)));
        lh6Var.k(8.0f);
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
                S = fi6.S(iArr, i);
            }
            ol2Var.c(fi6.G(iArr[0], "Subscribers", new Object[0]).replace(String.format("%d", Integer.valueOf(iArr[0])), S), true, true);
            if (arrayList != null && !arrayList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.e = z2;
            ji3 ji3Var = this.d;
            if (z2) {
                ji3Var.d0(-chat.id, null, 0, false, z3);
            } else {
                xa7 xa7Var = (xa7) o40.h(1, arrayList);
                long j = -chat.id;
                int i2 = xa7Var.k.date;
                if (ji3Var.H0 != j) {
                    ji3Var.x4 = -1;
                }
                ji3Var.H0 = j;
                ji3Var.B4 = System.currentTimeMillis();
                ji3Var.f1 = xa7Var;
                ji3Var.u2 = false;
                ji3Var.N0 = false;
                ji3Var.R0 = i2;
                int i3 = xa7Var.k.edit_date;
                ji3Var.S0 = 0;
                ji3Var.T0 = false;
                ji3Var.l1 = xa7Var.f1();
                ji3Var.U0 = 0;
                ji3Var.V0 = 0;
                ji3Var.W0 = 0;
                ji3Var.X0 = xa7Var.H4();
                ji3Var.g1 = arrayList;
                xa7 xa7Var2 = ji3Var.f1;
                if (xa7Var2 != null) {
                    ji3Var.Y0 = xa7Var2.k.send_state;
                }
                ji3Var.i0(0, z3);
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
        hashSet.add(Integer.valueOf(vxb.F6));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float d = this.f.d(this.e);
        if (d > 0.0f) {
            lh6 lh6Var = this.h;
            lh6Var.setAlpha((int) (d * 255.0f));
            RectF rectF = bm.P;
            ji3 ji3Var = this.d;
            rectF.set(ji3Var.getX() + bm.M(ji3Var.I + 6), ji3Var.getY() + bm.M(38.0f), (getWidth() * 0.5f) + ji3Var.getX() + bm.M(ji3Var.I + 6), ji3Var.getY() + bm.M(46.33f));
            lh6Var.f(rectF);
            lh6Var.draw(canvas);
            rectF.set(ji3Var.getX() + bm.M(ji3Var.I + 6), ji3Var.getY() + bm.M(56.0f), (getWidth() * 0.36f) + ji3Var.getX() + bm.M(ji3Var.I + 6), ji3Var.getY() + bm.M(64.33f));
            lh6Var.f(rectF);
            lh6Var.draw(canvas);
            rectF.set(((ji3Var.getX() + ji3Var.getWidth()) - bm.M(16.0f)) - bm.M(43.0f), ji3Var.getY() + bm.M(12.0f), (ji3Var.getX() + ji3Var.getWidth()) - bm.M(16.0f), ji3Var.getY() + bm.M(20.33f));
            lh6Var.f(rectF);
            lh6Var.draw(canvas);
            invalidate();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(102.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int u0 = vxb.u0(vxb.F6, this.a);
        RectF rectF = ProfileActivity.s7;
        ol2 ol2Var = this.c;
        ol2Var.setTextColor(u0);
        ol2Var.setBackground(vxb.Z(bm.M(9.0f), bm.M(9.0f), vxb.p1(0.1f, u0)));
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
