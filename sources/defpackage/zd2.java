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
public final class zd2 {
    public int A;
    public boolean B;
    public boolean C;
    public long D;
    public float E;
    public boolean F;
    public byte G = -1;
    public float H;
    public td0 I;
    public Paint J;
    public Paint K;
    private Path L;
    public final td2 a;
    public boolean b;
    public StaticLayout c;
    public CharSequence d;
    public int e;
    public int f;
    public int g;
    public Drawable h;
    public int i;
    public f03 j;
    public rp8 k;
    public no8 l;
    public dp8 m;
    public dp8 n;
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

    public zd2(td2 td2Var) {
        this.a = td2Var;
    }

    public static void g(int i, ArrayList arrayList, boolean z) {
        if (z && i != 0 && !arrayList.isEmpty()) {
            Collections.sort(arrayList, new va((byte) 24));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size && i > 0; i2++) {
                sd2 sd2Var = (sd2) arrayList.get(i2);
                int i3 = sd2Var.d;
                if (i3 > 0) {
                    sd2Var.d = i3 + 1;
                    i--;
                }
            }
        }
    }

    public final boolean a(android.view.MotionEvent r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd2.a(android.view.MotionEvent):boolean");
    }

    public final void b(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        td2 td2Var = this.a;
        ca7 ca7Var = td2Var.S5;
        if (ca7Var != null) {
            TLRPC.MessageMedia n1 = ca7.n1(ca7Var);
            if (n1 instanceof TLRPC.TL_messageMediaPoll) {
                TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) n1;
                byte b = 0;
                if (td2Var.h7 != null) {
                    int min = Math.min(tL_messageMediaPoll.poll.answers.size(), td2Var.h7.length);
                    z2 = false;
                    for (int i = 0; i < min; i++) {
                        CheckBoxBase checkBoxBase = td2Var.h7[i];
                        if (checkBoxBase != null && checkBoxBase.q) {
                            z2 = true;
                        }
                    }
                } else {
                    z2 = false;
                }
                TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
                boolean z5 = td2Var.Y4;
                if (!z5 && !td2Var.Z4 && this.w && pollResults != null && pollResults.total_voters != 0 && tL_messageMediaPoll.poll.creator) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z5 && !td2Var.Z4 && !this.x) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                TLRPC.Poll poll = tL_messageMediaPoll.poll;
                boolean z6 = poll.public_voters;
                CharSequence charSequence = null;
                if (this.t) {
                    charSequence = jh6.M0(2131746835, null);
                    b = 84;
                } else if (z3 && (!poll.multiple_choice || !z4 || !z2)) {
                    if (!z6) {
                        if (ca7Var.M0) {
                            charSequence = am.I2(jh6.M0(2131746769, null), false, -am.M(2.6666667f), 0.0f, 1.0f, 2131232251);
                            b = 82;
                        } else {
                            charSequence = am.G2(jh6.G(pollResults.total_voters, "PollViewVotesAsAdmin", new Object[0]), false);
                            b = 81;
                        }
                    } else {
                        charSequence = jh6.a0(null, null, 2131746763, Integer.valueOf(pollResults.total_voters));
                        b = 80;
                    }
                } else if (poll.multiple_choice && z4) {
                    charSequence = jh6.M0(2131746814, null);
                    b = 83;
                } else if (!td2Var.l6 && z6 && ((z5 && (!this.v || this.w)) || (td2Var.Z4 && pollResults.total_voters != 0))) {
                    charSequence = jh6.a0(null, null, 2131746763, Integer.valueOf(pollResults.total_voters));
                    b = 80;
                }
                if (b != 0) {
                    if (this.k == null) {
                        rp8 rp8Var = new rp8(td2Var, td2Var.fc);
                        this.k = rp8Var;
                        rp8Var.setCallback(td2Var);
                        rp8Var.a.setCallback(td2Var);
                        rp8Var.d.setCallback(td2Var);
                    }
                    td2Var.y2 = charSequence;
                    this.k.d.t(charSequence, z, true);
                    td2Var.t2 = true;
                    td2Var.x2 = b;
                    td2Var.z0();
                }
                td2Var.b0(z);
            }
        }
    }

    public final boolean c(android.view.MotionEvent r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd2.c(android.view.MotionEvent):boolean");
    }

    public final boolean d(MotionEvent motionEvent) {
        dp8 dp8Var;
        dp8 dp8Var2;
        td2 td2Var = this.a;
        ca7 ca7Var = td2Var.S5;
        if (ca7Var != null && ca7Var.D == 17 && !ca7Var.o4()) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int R1 = (int) td2Var.R1(motionEvent);
            dp8 dp8Var3 = this.m;
            if (dp8Var3 != null) {
                if (dp8Var3.Y && dp8Var3.a.f && dp8Var3.L.e(x - dp8Var3.M, R1 - dp8Var3.N, action)) {
                    if (action == 0) {
                        td2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    td2Var.f1 = true;
                    td2Var.invalidate();
                    return true;
                }
                dp8 dp8Var4 = this.m;
                if ((dp8Var4.Y || dp8Var4.X) && dp8Var4.k(x, R1, action)) {
                    td2Var.f1 = true;
                    td2Var.invalidate();
                    return true;
                }
            }
            if (td2Var.S5.L0 && (dp8Var2 = this.n) != null) {
                if (dp8Var2.Y && dp8Var2.a.f && dp8Var2.L.e(x - dp8Var2.M, R1 - dp8Var2.N, action)) {
                    if (action == 0) {
                        td2Var.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    td2Var.f1 = true;
                    td2Var.invalidate();
                    return true;
                }
                dp8 dp8Var5 = this.n;
                if ((dp8Var5.Y || dp8Var5.X) && dp8Var5.k(x, R1, action)) {
                    td2Var.f1 = true;
                    td2Var.invalidate();
                    return true;
                }
            }
            if (action == 0) {
                this.G = (byte) -1;
                dp8 dp8Var6 = this.m;
                if (dp8Var6 != null && dp8Var6.T && dp8Var6.getBounds().contains(x, R1)) {
                    this.G = (byte) -2;
                    td2Var.invalidate();
                    return true;
                } else if (td2Var.S5.L0 && (dp8Var = this.n) != null && dp8Var.T && dp8Var.getBounds().contains(x, R1)) {
                    this.G = (byte) -3;
                    td2Var.invalidate();
                    return true;
                }
            } else if (action == 2) {
                if (this.G != -1) {
                    return true;
                }
            } else if (action == 1 && this.G != -1) {
                td2Var.playSoundEffect(0);
                byte b = this.G;
                if (b == -2) {
                    dp8 dp8Var7 = this.m;
                    ImageReceiver imageReceiver = dp8Var7.b;
                    TLRPC.MessageMedia messageMedia = dp8Var7.U;
                    nd2 nd2Var = td2Var.hb;
                    if (nd2Var != null) {
                        nd2Var.n(td2Var, null, messageMedia, -2);
                    }
                } else if (b == -3) {
                    dp8 dp8Var8 = this.n;
                    ImageReceiver imageReceiver2 = dp8Var8.b;
                    TLRPC.MessageMedia messageMedia2 = dp8Var8.U;
                    nd2 nd2Var2 = td2Var.hb;
                    if (nd2Var2 != null) {
                        nd2Var2.n(td2Var, null, messageMedia2, -3);
                    }
                }
                this.G = (byte) -1;
                td2Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void e(int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd2.e(int):void");
    }

    public final void f(android.graphics.Canvas r65) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd2.f(android.graphics.Canvas):void");
    }

    public final void h() {
        ArrayList arrayList = this.a.S4;
        if (arrayList != null) {
            for (int i = 0; i < arrayList.size(); i++) {
                ((sd2) arrayList.get(i)).w.setState(StateSet.NOTHING);
            }
        }
        no8 no8Var = this.l;
        if (no8Var != null) {
            no8Var.a.setState(StateSet.NOTHING);
        }
    }

    public final void i(defpackage.ca7 r58, boolean r59) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zd2.i(ca7, boolean):void");
    }

    public final void j(long j) {
        td0 td0Var;
        ca7 ca7Var;
        float f;
        td2 td2Var = this.a;
        ArrayList arrayList = td2Var.S4;
        if (td2Var.b5) {
            int i = 360;
            this.E = ((((float) (360 * j)) / 2000.0f) + this.E) - (((int) (f / 360.0f)) * 360);
            float f2 = td2Var.j5 + ((float) j);
            td2Var.j5 = f2;
            if (f2 >= 500.0f) {
                td2Var.j5 = 500.0f;
                f2 = 500.0f;
            }
            if (td2Var.i5) {
                td2Var.g5 = (am.G.getInterpolation(f2 / 500.0f) * 266.0f) + 4.0f;
            } else {
                if (!td2Var.h5) {
                    i = 270;
                }
                td2Var.g5 = 4.0f - ((1.0f - am.F.getInterpolation(f2 / 500.0f)) * i);
            }
            if (td2Var.j5 == 500.0f) {
                boolean z = td2Var.i5;
                if (z) {
                    this.E += 270.0f;
                    td2Var.g5 = -266.0f;
                }
                td2Var.i5 = !z;
                if (td2Var.h5) {
                    td2Var.h5 = false;
                }
                td2Var.j5 = 0.0f;
            }
            td2Var.invalidate();
        }
        if (td2Var.t5 && ((ca7Var = td2Var.S5) == null || !ca7Var.L0)) {
            float f3 = td2Var.u5;
            if (f3 < 1.0f) {
                float f4 = (((float) j) / 180.0f) + f3;
                td2Var.u5 = f4;
                if (f4 > 1.0f) {
                    td2Var.u5 = 1.0f;
                }
                td2Var.invalidate();
            }
        } else {
            float f5 = td2Var.u5;
            if (f5 > 0.0f) {
                float f6 = f5 - (((float) j) / 180.0f);
                td2Var.u5 = f6;
                if (f6 < 0.0f) {
                    td2Var.u5 = 0.0f;
                }
                td2Var.invalidate();
            }
        }
        if (this.B) {
            float f7 = td2Var.T4 + ((float) j);
            td2Var.T4 = f7;
            if (f7 >= 300.0f) {
                td2Var.T4 = 300.0f;
                f7 = 300.0f;
            }
            float interpolation = am.F.getInterpolation(f7 / 300.0f);
            this.r = interpolation;
            if (interpolation >= 1.0f) {
                this.r = 1.0f;
                this.B = false;
                this.C = false;
                td2Var.b5 = false;
                if (td2Var.d5 && td2Var.e5 && (td0Var = this.I) != null) {
                    td0Var.d(null, false);
                }
                td2Var.d5 = false;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((sd2) arrayList.get(i2)).k = false;
                }
            }
            td2Var.invalidate();
        }
    }
}
