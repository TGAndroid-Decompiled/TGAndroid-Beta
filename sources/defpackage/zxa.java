package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class zxa extends View {
    public float E;
    public ValueAnimator F;
    public long G;
    public float H;
    public final yxa I;
    public boolean J;
    public final ArrayList K;
    public final int[] L;
    public final cv1 a;
    public jf0 b;
    public int c;
    public final int[] d;
    public final int[] e;
    public final RectF f;
    public final RectF h;
    public final Paint n;
    public boolean r;
    public final lm s;
    public final gn w;
    public boolean x;
    public final x9a y;

    public zxa(cv1 cv1Var) {
        super(cv1Var.getParentActivity());
        this.d = new int[2];
        this.e = new int[2];
        this.f = new RectF();
        this.h = new RectF();
        this.n = new Paint();
        this.s = new lm(this, 0L, 420L, t43.h);
        gn gnVar = new gn(false, false, false);
        this.w = gnVar;
        this.K = new ArrayList();
        this.L = new int[]{2131624216, 2131624217, 2131624218, 2131624219, 2131624220};
        this.a = cv1Var;
        gnVar.setCallback(this);
        gnVar.r(false, true);
        gnVar.w(gl.M(40.0f));
        gnVar.x(gl.o1("fonts/num.otf"));
        gnVar.s(gl.M(12.0f), gl.M(3.5f), 0);
        gnVar.N = gl.q.x;
        gnVar.u(-1);
        gnVar.b = 17;
        this.I = new yxa(this, (byte) 0);
        this.y = new x9a(this, cv1Var, (byte) 26);
    }

    private y57 getMessageObject() {
        jf0 jf0Var = this.b;
        if (jf0Var instanceof ec2) {
            return ((ec2) jf0Var).getPrimaryMessageObject();
        }
        if (jf0Var instanceof fl1) {
            return ((fl1) jf0Var).getMessageObject();
        }
        return null;
    }

    public final void a() {
        String str;
        if (getMessageObject() != null) {
            y57 messageObject = getMessageObject();
            cv1 cv1Var = this.a;
            wza v = wza.v(cv1Var.getCurrentAccount(), false);
            long B = v.B(messageObject);
            if (v.e && v.n(null, false, false).amount < B) {
                uza uzaVar = wza.v(cv1Var.getCurrentAccount(), false).B;
                if (uzaVar != null) {
                    uzaVar.a();
                }
                long a = cv1Var.a();
                if (a >= 0) {
                    str = cec.l(cv1Var.getMessagesController().X1(Long.valueOf(a)));
                } else {
                    TLRPC.Chat M0 = cv1Var.getMessagesController().M0(Long.valueOf(-a));
                    if (M0 == null) {
                        str = "";
                    } else {
                        str = M0.title;
                    }
                }
                new r1b(cv1Var.getParentActivity(), cv1Var.getResourceProvider(), B, 5, str, new h39(this, v, messageObject, B, (byte) 6), 0L).show();
            }
        }
    }

    public final void b(float f, yxa yxaVar) {
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            this.F = null;
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.E, f);
        this.F = ofFloat;
        ofFloat.addUpdateListener(new hoa(this, (byte) 6));
        this.F.addListener(new kl4(this, f, yxaVar, (byte) 4));
        this.F.setInterpolator(t43.h);
        this.F.setDuration(320L);
        this.F.start();
    }

    public final void c() {
        this.J = true;
        gl.r(this.I);
        this.w.t("", true, true);
        this.r = false;
        invalidate();
        b(0.0f, new yxa(this, (byte) 2));
    }

    public final void d(float f, float f2, boolean z) {
        ArrayList arrayList;
        if (this.b != null && !this.J) {
            y57 messageObject = getMessageObject();
            f79 reactionsLayoutInBubble = getReactionsLayoutInBubble();
            if (messageObject != null && reactionsLayoutInBubble != null) {
                cv1 cv1Var = this.a;
                wza v = wza.v(cv1Var.getCurrentAccount(), false);
                while (true) {
                    arrayList = this.K;
                    if (arrayList.size() <= 4) {
                        break;
                    }
                    ((j49) arrayList.remove(0)).x(true);
                }
                l6d l6dVar = Utilities.c;
                int[] iArr = this.L;
                j49 j49Var = new j49(iArr[l6dVar.nextInt(iArr.length)], gl.M(70.0f), gl.M(70.0f));
                j49Var.M(this);
                j49Var.E(true);
                j49Var.F(0);
                j49Var.start();
                arrayList.add(j49Var);
                invalidate();
                c79 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.p();
                }
                if (z) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                    wza.v(cv1Var.getCurrentAccount(), false).c0(messageObject, this.a, 1L, true, false, null);
                }
                gn gnVar = this.w;
                gnVar.a();
                gnVar.t("+" + v.B(messageObject), true, true);
                this.r = true;
                yxa yxaVar = this.I;
                gl.r(yxaVar);
                gl.e3(yxaVar, 1500L);
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis - this.G;
                int i = (j > 100L ? 1 : (j == 100L ? 0 : -1));
                float f3 = this.H;
                if (i < 0) {
                    this.H = f3 + 0.5f;
                    return;
                }
                this.H = Utilities.i(1.0f - (((float) (j - 100)) / 200.0f), 1.0f, 0.0f) * f3;
                int measuredWidth = getMeasuredWidth();
                int[] iArr2 = this.e;
                if (measuredWidth == 0 && cv1Var.getLayoutContainer() != null) {
                    cv1Var.getLayoutContainer().getLocationInWindow(iArr2);
                } else {
                    getLocationInWindow(iArr2);
                }
                LaunchActivity.a0(iArr2[0] + f, iArr2[1] + f2, Utilities.i(this.H, 0.9f, 0.3f));
                this.H = 0.0f;
                this.G = currentTimeMillis;
            }
        }
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zxa.dispatchDraw(android.graphics.Canvas):void");
    }

    public f79 getReactionsLayoutInBubble() {
        jf0 jf0Var = this.b;
        if (jf0Var instanceof ec2) {
            return ((ec2) jf0Var).O;
        }
        if (jf0Var instanceof fl1) {
            return ((fl1) jf0Var).F0;
        }
        return null;
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f79 reactionsLayoutInBubble;
        if (this.b == null || this.J || (reactionsLayoutInBubble = getReactionsLayoutInBubble()) == null) {
            return false;
        }
        int action = motionEvent.getAction();
        x9a x9aVar = this.y;
        if (action == 0) {
            if (this.h.contains(motionEvent.getX(), motionEvent.getY())) {
                this.x = true;
                c79 l = reactionsLayoutInBubble.l("stars");
                if (l != null) {
                    l.X.c(true);
                }
                gl.r(x9aVar);
                gl.e3(x9aVar, ViewConfiguration.getLongPressTimeout());
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            c79 l2 = reactionsLayoutInBubble.l("stars");
            if (motionEvent.getAction() == 1) {
                d(motionEvent.getX(), motionEvent.getY(), true);
            }
            if (l2 != null) {
                l2.X.c(false);
            }
            this.x = false;
            gl.r(x9aVar);
        }
        return this.x;
    }

    public void setMessageCell(jf0 jf0Var) {
        int e1;
        jf0 jf0Var2 = this.b;
        if (jf0Var2 == jf0Var) {
            return;
        }
        if (jf0Var2 instanceof ec2) {
            ((ec2) jf0Var2).setScrimReaction(null);
            ((ec2) this.b).setInvalidateListener(null);
            this.b.invalidate();
        } else if (jf0Var2 instanceof fl1) {
            ((fl1) jf0Var2).setScrimReaction(null);
            ((fl1) this.b).setInvalidateListener(null);
            this.b.invalidate();
        }
        this.b = jf0Var;
        if (getMessageObject() == null) {
            e1 = 0;
        } else {
            e1 = getMessageObject().e1();
        }
        this.c = e1;
        jf0 jf0Var3 = this.b;
        if (jf0Var3 instanceof ec2) {
            jf0Var3.invalidate();
            ((ec2) this.b).setInvalidateListener(new yxa(this, (byte) 1));
        } else if (jf0Var3 instanceof fl1) {
            jf0Var3.invalidate();
            ((fl1) this.b).setInvalidateListener(new yxa(this, (byte) 1));
        }
        invalidate();
    }
}
