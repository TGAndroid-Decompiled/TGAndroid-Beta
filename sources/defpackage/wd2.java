package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.util.StateSet;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.CheckBoxBase;
public final class wd2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public od0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final qd2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public d03 j;
    public uo8 k;
    public qn8 l;
    public go8 m;
    public go8 n;
    public int o;
    public int p;
    public int q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public long y;
    public String z;

    public wd2(qd2 qd2Var) {
        this.a = qd2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new va((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                pd2 pd2Var = (pd2) arrayList.get(i2);
                int i3 = pd2Var.d;
                if (i3 > 0) {
                    pd2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        qd2 qd2Var = this.a;
        k97 k97Var = qd2Var.S5;
        if (k97Var != null) {
            TLRPC.MessageMedia n1 = k97.n1(k97Var);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                byte b = 0;
                if (qd2Var.h7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), qd2Var.h7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = qd2Var.h7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z5 = qd2Var.Y4;
                if (!z5 && !qd2Var.Z4 && this.w && pollResults != null && pollResults.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !qd2Var.Z4 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = fg6.M0(2131746852, null);
                    b = 84;
                } else if (z3 && (!poll.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (k97Var.M0) {
                            charSequence = ul.H2(fg6.M0(2131746786, null), false, -ul.M(2.6666667f), 0.0f, 1.0f, 2131232249);
                            b = 82;
                        } else {
                            charSequence = ul.F2(fg6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = fg6.a0(null, null, 2131746780, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (poll.multiple_choice && z4) {
                    charSequence = fg6.M0(2131746831, null);
                    b = 83;
                } else if (!qd2Var.l6 && z6 && ((z5 && (!this.v || this.w)) || (qd2Var.Z4 && pollResults.total_voters != 0))) {
                    charSequence = fg6.a0(null, null, 2131746780, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        uo8 uo8Var = new uo8(qd2Var, qd2Var.fc);
                        this.k = uo8Var;
                        uo8Var.setCallback(qd2Var);
                        uo8Var.a.setCallback(qd2Var);
                        uo8Var.d.setCallback(qd2Var);
                    }
                    qd2Var.y2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    qd2Var.t2 = true;
                    qd2Var.x2 = b;
                    qd2Var.x0();
                }
                qd2Var.b0(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        go8 go8Var;
        go8 go8Var2;
        qd2 qd2Var = this.a;
        k97 k97Var = qd2Var.S5;
        if (k97Var != null && k97Var.D == 17 && !k97Var.o4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int O1 = (int) qd2Var.O1(motionEvent);
            go8 go8Var3 = this.m;
            if (go8Var3 != null) {
                if (go8Var3.Y && go8Var3.a.f && go8Var3.L.e(x - go8Var3.M, O1 - go8Var3.N, action)) {
                    if (action == 0) {
                        qd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    qd2Var.f1 = true;
                    qd2Var.invalidate();
                    return true;
                }
                go8 go8Var4 = this.m;
                if ((go8Var4.Y || go8Var4.X) && go8Var4.k(x, O1, action)) {
                    qd2Var.f1 = true;
                    qd2Var.invalidate();
                    return true;
                }
            }
            if (qd2Var.S5.L0 && (go8Var2 = this.n) != null) {
                if (go8Var2.Y && go8Var2.a.f && go8Var2.L.e(x - go8Var2.M, O1 - go8Var2.N, action)) {
                    if (action == 0) {
                        qd2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    qd2Var.f1 = true;
                    qd2Var.invalidate();
                    return true;
                }
                go8 go8Var5 = this.n;
                if ((go8Var5.Y || go8Var5.X) && go8Var5.k(x, O1, action)) {
                    qd2Var.f1 = true;
                    qd2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                go8 go8Var6 = this.m;
                if (go8Var6 != null && go8Var6.T && go8Var6.getBounds().contains(x, O1)) {
                    this.G = (byte) -2;
                    qd2Var.invalidate();
                    return true;
                } else if (qd2Var.S5.L0 && (go8Var = this.n) != null && go8Var.T && go8Var.getBounds().contains(x, O1)) {
                    this.G = (byte) -3;
                    qd2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                qd2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    go8 go8Var7 = this.m;
                    ImageReceiver imageReceiver = go8Var7.b;
                    TLRPC.MessageMedia messageMedia = go8Var7.U;
                    kd2 kd2Var = qd2Var.hb;
                    if (kd2Var != null) {
                        kd2Var.m(qd2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    go8 go8Var8 = this.n;
                    ImageReceiver imageReceiver2 = go8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = go8Var8.U;
                    kd2 kd2Var2 = qd2Var.hb;
                    if (kd2Var2 != null) {
                        kd2Var2.m(qd2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                qd2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.S4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((pd2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        qn8 qn8Var = this.l;
        if (qn8Var != null) {
            qn8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.k97 r58, boolean r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wd2.i(k97, boolean):void");
    }

    public final void j(long j) {
        od0 od0Var;
        k97 k97Var;
        float f;
        qd2 qd2Var = this.a;
        ArrayList arrayList = qd2Var.S4;
        if (qd2Var.b5) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = qd2Var.j5 + ((float) j);
            qd2Var.j5 = f2;
            if (f2 >= 500.0f) {
                qd2Var.j5 = 500.0f;
                f2 = 500.0f;
            }
            if (qd2Var.i5) {
                qd2Var.g5 = (ul.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!qd2Var.h5) {
                    i = 270;
                }
                qd2Var.g5 = 4.0f - ((1.0f - ul.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (qd2Var.j5 == 500.0f) {
                boolean z = qd2Var.i5;
                if (z) {
                    this.E += 270.0f;
                    qd2Var.g5 = -266.0f;
                }
                qd2Var.i5 = !z;
                if (qd2Var.h5) {
                    qd2Var.h5 = false;
                }
                qd2Var.j5 = 0.0f;
            }
            qd2Var.invalidate();
        }
        if (qd2Var.t5 && ((k97Var = qd2Var.S5) == null || !k97Var.L0)) {
            float f3 = qd2Var.u5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                qd2Var.u5 = f4;
                if (f4 > 1.0f) {
                    qd2Var.u5 = 1.0f;
                }
                qd2Var.invalidate();
            }
        } else {
            float f5 = qd2Var.u5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                qd2Var.u5 = f6;
                if (f6 < 0.0f) {
                    qd2Var.u5 = 0.0f;
                }
                qd2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = qd2Var.T4 + ((float) j);
            qd2Var.T4 = f7;
            if (f7 >= 300.0f) {
                qd2Var.T4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = ul.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                qd2Var.b5 = false;
                if (qd2Var.d5 && qd2Var.e5 && (od0Var = this.I) != null) {
                    od0Var.d(null, false);
                }
                qd2Var.d5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((pd2) arrayList.get(i2)).k = false;
                }
            }
            qd2Var.invalidate();
        }
    }
}
