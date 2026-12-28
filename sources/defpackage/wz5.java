package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class wz5 extends jf9 {
    public final b06 c;

    public wz5(b06 b06Var) {
        this.c = b06Var;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        int b = kg9Var.b();
        b06 b06Var = this.c;
        if (b == b06Var.q1) {
            if (b06Var.k1.admin_id != b6f.h(b06Var.a).n) {
                return true;
            }
            return false;
        } else if (b < b06Var.v1 || b >= b06Var.w1) {
            if (b >= b06Var.H1 && b < b06Var.I1) {
                return true;
            }
            return false;
        } else {
            return true;
        }
    }

    @Override
    public final int b() {
        return this.c.L1;
    }

    @Override
    public final int d(int i) {
        b06 b06Var = this.c;
        if (i != b06Var.p1 && i != b06Var.G1 && i != b06Var.u1 && i != b06Var.n1) {
            if (i != b06Var.q1) {
                if (i < b06Var.H1 || i >= b06Var.I1) {
                    if (i < b06Var.v1 || i >= b06Var.w1) {
                        if (i != b06Var.r1 && i != b06Var.s1) {
                            if (i == b06Var.A1) {
                                return 3;
                            }
                            if (i == b06Var.B1) {
                                return 4;
                            }
                            if (i == b06Var.C1) {
                                return 5;
                            }
                            if (i != 0 && i != b06Var.D1 && i != b06Var.E1) {
                                if (i == b06Var.t1) {
                                    return 7;
                                }
                                if (i == b06Var.F1) {
                                    return 8;
                                }
                                if (i == b06Var.o1) {
                                    return 9;
                                }
                                return 0;
                            }
                            return 6;
                        }
                        return 2;
                    }
                    return 1;
                }
                return 1;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.kg9 r24, int r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz5.t(kg9, int):void");
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        kp4 kp4Var;
        Context context = viewGroup.getContext();
        b06 b06Var = this.c;
        switch (i) {
            case 1:
                kp4Var = new zz5(context);
                break;
            case 2:
                int i2 = aje.U6;
                View ykaVar = new yka(context, aje.v0(null, i2, false), 0);
                cke.h(i2, null, ykaVar);
                kp4Var = ykaVar;
                break;
            case 3:
                tz5 tz5Var = new tz5(this, context, b06Var.N1, b06Var, b06Var.a2);
                tz5Var.setDelegate(new vz5(this));
                tz5Var.setLayoutParams(new wf9(-1, -2));
                kp4Var = tz5Var;
                break;
            case 4:
                kp4Var = new a06(b06Var, context);
                break;
            case 5:
                kp4 kp4Var2 = new kp4(context, null);
                kp4Var2.setIsSingleCell(true);
                kp4Var2.setViewType(10);
                kp4Var2.x = false;
                kp4Var2.setPaddingLeft(nm.M(10.0f));
                kp4Var = kp4Var2;
                break;
            case 6:
                kp4Var = new g82(context, (byte) 11);
                break;
            case 7:
                kp4Var = new yka(context, (g59) null);
                break;
            case 8:
                ?? frameLayout = new FrameLayout(context);
                TextView textView = new TextView(context);
                frameLayout.a = textView;
                textView.setTextSize(1, 14.0f);
                cke.X(textView, aje.s6, null);
                textView.setGravity(1);
                frameLayout.addView(textView, nqh.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                kp4Var = frameLayout;
                break;
            case 9:
                kp4Var = new yz5(b06Var, context);
                break;
            default:
                kp4Var = new id5(context, b06Var.K0);
                break;
        }
        return ss6.i(kp4Var, kp4Var, -1, -2);
    }
}
