package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.net.Uri;
import android.os.SystemClock;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class x08 extends yuc implements th4, eh4 {
    public static final int G3 = 0;
    public float A3;
    public float B3;
    public float C3;
    public float D3;
    public VelocityTracker E3;
    public final c18 F3;
    public final int q3;
    public boolean r3;
    public boolean s3;
    public float t3;
    public final r18 u3;
    public boolean v3;
    public boolean w3;
    public boolean x3;
    public boolean y3;
    public boolean z3;

    public x08(c18 c18Var, Context context, int i, e eVar, xg xgVar, ri riVar) {
        super(context, c18.j0(c18Var), c18.k0(c18Var), false, eVar, xgVar, riVar, c18.l0(c18Var));
        this.F3 = c18Var;
        this.t3 = -1.0f;
        this.u3 = new r18(c18Var, c18.m0(c18Var), new xs6(this, (byte) 22));
        this.q3 = i;
        ViewConfiguration.get(context).getScaledTouchSlop();
        w08 w08Var = new w08(this, i);
        this.i3 = w08Var;
        setLayoutManager(w08Var);
    }

    public static float Z1(int i, MotionEvent motionEvent) {
        float f = 0.0f;
        int i2 = 0;
        for (int i3 = 0; i3 < motionEvent.getPointerCount() && i2 < 2; i3++) {
            if (i3 != i) {
                f += motionEvent.getY(i3);
                i2++;
            }
        }
        if (i2 <= 0) {
            return 0.0f;
        }
        return f / i2;
    }

    public static float a2(int i, MotionEvent motionEvent) {
        float f = 0.0f;
        float f2 = 0.0f;
        int i2 = 0;
        for (int i3 = 0; i3 < motionEvent.getPointerCount() && i2 < 2; i3++) {
            if (i3 != i) {
                if (i2 == 0) {
                    f = motionEvent.getX(i3);
                    f2 = motionEvent.getY(i3);
                    i2++;
                } else {
                    return (float) Math.hypot(motionEvent.getX(i3) - f, motionEvent.getY(i3) - f2);
                }
            }
        }
        return 0.0f;
    }

    @Override
    public final boolean O0(View view, float f, float f2) {
        if (view instanceof xh4) {
            xh4 xh4Var = (xh4) view;
            oh4 oh4Var = xh4Var.O;
            if (xh4Var.h0 > 0.0f && oh4Var.getVisibility() == 0 && f2 >= oh4Var.getTop() && f2 <= oh4Var.getBottom()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void T1() {
        int childCount;
        View view;
        float top;
        float f;
        c18 c18Var = this.F3;
        boolean c1 = c18Var.c1();
        if ((!c1 && !this.w3) || (childCount = getChildCount()) == 0) {
            return;
        }
        if (!c1) {
            for (int i = 0; i < childCount; i++) {
                getChildAt(i).setTranslationY(0.0f);
            }
            this.w3 = false;
            return;
        }
        u08 u08Var = c18Var.b0[this.q3];
        if (u08Var != null && u08Var.c) {
            view = this.i3.m(u08Var.e);
        } else {
            view = null;
        }
        if (view != null) {
            top = (u08Var.a - Math.round(f)) + view.getTop();
        } else {
            view = getChildAt(0);
            top = view.getTop();
        }
        int indexOfChild = indexOfChild(view);
        float f2 = top;
        for (int i2 = indexOfChild; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            childAt.setTranslationY(f2 - childAt.getTop());
            f2 += c18.Z0(childAt, -1.0f);
        }
        for (int i3 = indexOfChild - 1; i3 >= 0; i3--) {
            View childAt2 = getChildAt(i3);
            top -= c18.Z0(childAt2, -1.0f);
            childAt2.setTranslationY(top - childAt2.getTop());
        }
        this.w3 = true;
    }

    public final boolean U1(MotionEvent motionEvent) {
        float a2;
        int actionMasked = motionEvent.getActionMasked();
        boolean z = false;
        if (actionMasked == 0) {
            this.z3 = false;
            this.y3 = false;
            this.x3 = false;
            return false;
        }
        int i = this.q3;
        c18 c18Var = this.F3;
        if (actionMasked == 5 && !this.x3 && motionEvent.getPointerCount() == 2 && !this.r3 && !c18Var.b1(i)) {
            if (a2(-1, motionEvent) >= cn.M(16.0f)) {
                this.x3 = true;
                I0();
                P0(true);
                getParent().requestDisallowInterceptTouchEvent(true);
                W1(motionEvent, -1, true);
                return true;
            }
        } else if (this.x3) {
            VelocityTracker velocityTracker = this.E3;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            if (actionMasked == 5) {
                if (motionEvent.getPointerCount() == 2 && !this.z3) {
                    W1(motionEvent, -1, true);
                    return true;
                } else if (this.z3) {
                    W1(motionEvent, -1, false);
                    return true;
                }
            } else if (actionMasked == 2 && motionEvent.getPointerCount() >= 2) {
                if (this.z3) {
                    if (a2(-1, motionEvent) > 0.0f) {
                        float y = xyb.y(this.B3, (float) (Math.log(a2 / this.A3) / 0.7884573820386862d), 1.0f, 0.0f);
                        float Z1 = Z1(-1, motionEvent) + this.C3;
                        u08 u08Var = c18Var.b0[i];
                        if (u08Var != null && u08Var.h && u08Var.i != Z1) {
                            z = true;
                        }
                        if (z) {
                            u08Var.i = Z1;
                        }
                        z08 z08Var = c18Var.Y;
                        if (z08Var.a != y) {
                            z08Var.c(y);
                            return true;
                        } else if (z) {
                            c18Var.t0(i);
                            return true;
                        }
                    }
                }
            } else if (actionMasked == 6) {
                if (motionEvent.getPointerCount() == 2) {
                    X1(motionEvent);
                    return true;
                } else if (this.z3) {
                    W1(motionEvent, motionEvent.getActionIndex(), false);
                    return true;
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                X1(motionEvent);
                this.x3 = false;
                VelocityTracker velocityTracker2 = this.E3;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.E3 = null;
                }
            }
            return true;
        }
        return false;
    }

    public final void V1(MotionEvent motionEvent) {
        float f;
        int actionMasked = motionEvent.getActionMasked();
        if (xo6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        boolean z = false;
        if (actionMasked == 0) {
            this.r3 = false;
            getWidth();
            boolean z2 = xo6.a0;
            motionEvent.getX();
            if (z2) {
                getWidth();
            }
            H(motionEvent.getX(), motionEvent.getY());
        } else if (actionMasked == 2) {
            float x = (motionEvent.getX() - 0.0f) * f;
            motionEvent.getY();
            if (this.r3) {
                float M = cn.M(88.0f);
                float max = Math.max(0.0f, x);
                if (max > M) {
                    max = rl4.z(max, M, 0.3f, M);
                }
                if (max >= M) {
                    z = true;
                }
                if (z != this.s3) {
                    this.s3 = z;
                    if (z) {
                        this.F3.V0();
                    }
                }
                throw null;
            }
        } else if ((actionMasked != 1 && actionMasked != 3) || !this.r3) {
        } else {
            this.r3 = false;
            throw null;
        }
    }

    public final void W1(android.view.MotionEvent r20, int r21, boolean r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x08.W1(android.view.MotionEvent, int, boolean):void");
    }

    public final void X1(android.view.MotionEvent r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x08.X1(android.view.MotionEvent):void");
    }

    public final boolean Y1(fi7 fi7Var, ClickableSpan clickableSpan) {
        TLRPC.User user;
        String str;
        boolean z;
        boolean z2;
        String str2;
        String str3;
        c18 c18Var = this.F3;
        ej4 ej4Var = c18Var.e0;
        boolean z3 = clickableSpan instanceof otc;
        if (z3) {
            user = c18Var.getMessagesController().a2(Utilities.A(((otc) clickableSpan).getURL()));
        } else {
            user = null;
        }
        if (z3) {
            if (user != null) {
                str = "@";
            }
            return true;
        } else if ((clickableSpan instanceof URLSpan) && !(clickableSpan instanceof lx4)) {
            str = ((URLSpan) clickableSpan).getURL();
        } else {
            str = null;
        }
        if (str != null && m31.h(str)) {
            z = true;
        } else {
            z = false;
        }
        String b = naf.b(str, z);
        if (b != null && ej4Var.b != null && str.equals(c18Var.f0) && SystemClock.uptimeMillis() - ej4Var.c < 1000) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (b != null && !z2) {
            boolean equals = b.equals("iv");
            if (equals) {
                str2 = "open_iv";
                b = null;
            } else {
                str2 = "open_link";
            }
            xi4 M0 = c18Var.M0(this.q3, fi7Var, str2, b);
            if (equals) {
                str3 = m31.C(Uri.parse(str)).toString();
            } else {
                str3 = null;
            }
            c18Var.x0(M0, false, str3);
            c18Var.f0 = str;
        }
        if (!z3) {
            return false;
        }
        if (!z2) {
            c18Var.getMessagesController().N3(user, null, c18Var, 0);
        }
        return true;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        c18 c18Var;
        gu1 gu1Var;
        int i = this.q3;
        if (i != 2 && (gu1Var = (c18Var = this.F3).x) != null && i == gu1Var.getCurrentPosition()) {
            float U1 = c18Var.U1(i);
            if (U1 != this.t3) {
                this.t3 = U1;
                c18Var.m2();
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z = this.v3;
        if (z || !(view instanceof xh4) || !((xh4) view).U0) {
            if (!z && (view instanceof gh4) && ((gh4) view).S) {
                return false;
            }
            return super.drawChild(canvas, view, j);
        }
        return false;
    }

    @Override
    public final void k0(View view) {
        super.k0(view);
        if (view instanceof xh4) {
            xh4 xh4Var = (xh4) view;
            if (xh4Var.J0 != yxa.S0) {
                fi7 fi7Var = xh4Var.U;
                if (fi7Var != null) {
                    xh4Var.x(fi7Var, xh4Var.V);
                } else {
                    xh4Var.a();
                }
            }
            xh4Var.B();
        } else if (view instanceof gh4) {
            ((gh4) view).p();
        }
    }

    @Override
    public final void l0(View view) {
        if (this.w3) {
            view.setTranslationY(0.0f);
        }
    }

    @Override
    public final void o(Canvas canvas, View view, long j) {
        this.v3 = true;
        drawChild(canvas, view, j);
        this.v3 = false;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (U1(motionEvent)) {
            return true;
        }
        V1(motionEvent);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        T1();
        Rect rect = this.I1;
        if (!rect.isEmpty() && (view = this.H1) != null && view.getParent() == this) {
            rect.set(this.H1.getLeft(), this.H1.getTop(), this.H1.getRight(), this.H1.getBottom());
            l4a l4aVar = this.F1;
            if (l4aVar != null) {
                l4aVar.setBounds(rect);
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (U1(motionEvent)) {
            if (!this.y3) {
                this.y3 = true;
                MotionEvent obtain = MotionEvent.obtain(motionEvent);
                obtain.setAction(3);
                super.onTouchEvent(obtain);
                obtain.recycle();
            }
            return true;
        } else if (this.r3) {
            V1(motionEvent);
            return true;
        } else {
            if (motionEvent.getActionMasked() != 0) {
                V1(motionEvent);
            }
            return super.onTouchEvent(motionEvent);
        }
    }
}
