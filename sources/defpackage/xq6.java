package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class xq6 extends fg9 {
    public final Context c;
    public final yq6 d;

    public xq6(yq6 yq6Var, Context context) {
        this.d = yq6Var;
        this.c = context;
    }

    @Override
    public final void A(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof hq6) {
            ((hq6) view).a();
        }
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int b = hh9Var.b();
        yq6 yq6Var = this.d;
        if (yq6Var.R != b && yq6Var.y != b) {
            if (b < yq6Var.E || b >= yq6Var.F) {
                if ((b < yq6Var.I || b >= yq6Var.J) && b != yq6Var.O) {
                    if (b >= yq6Var.V && b < yq6Var.W) {
                        return true;
                    }
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.d.Y;
    }

    @Override
    public final int d(int i) {
        yq6 yq6Var = this.d;
        if (i == yq6Var.r) {
            return 0;
        }
        if (i != yq6Var.s && i != yq6Var.M && i != yq6Var.T && i != yq6Var.Q) {
            if (i == yq6Var.w) {
                return 2;
            }
            if (i == yq6Var.y) {
                return 3;
            }
            if (i != yq6Var.x && i != yq6Var.K && i != yq6Var.N && i != yq6Var.S && i != yq6Var.U) {
                if (i < yq6Var.E || i >= yq6Var.F) {
                    if (i >= yq6Var.I && i < yq6Var.J) {
                        return 5;
                    }
                    if (i == yq6Var.G) {
                        return 6;
                    }
                    if (i == yq6Var.L) {
                        return 7;
                    }
                    if (i == yq6Var.O) {
                        return 8;
                    }
                    if (i == yq6Var.P) {
                        return 9;
                    }
                    if (i != yq6Var.R) {
                        if (i < yq6Var.V || i >= yq6Var.W) {
                            if (i == yq6Var.H) {
                                return 11;
                            }
                            return 1;
                        }
                        return 10;
                    }
                    return 10;
                }
                return 5;
            }
            return 4;
        }
        return 1;
    }

    @Override
    public final void t(defpackage.hh9 r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq6.t(hh9, int):void");
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        cc6 cc6Var;
        cyb cybVar;
        cyb cybVar2;
        int i2;
        yq6 yq6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                cc6Var = new yl5(context, 23);
                break;
            case 2:
                cc6 cc6Var2 = new cc6(this.c, yq6Var, null, true, yq6Var.h);
                cc6Var2.setPermanent(true);
                cc6Var2.setDelegate(new wq6(this, cc6Var2));
                cc6Var = cc6Var2;
                break;
            case 3:
                cybVar = ((e) yq6Var).resourceProvider;
                cc6Var = new y43(64, cybVar, context);
                break;
            case 4:
                cc6Var = new cma(context, (ss9) null);
                break;
            case 5:
                cc6Var = new vq6(yq6Var, context);
                break;
            case 6:
                ro4 ro4Var = new ro4(context, null);
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(9);
                ro4Var.x = false;
                cc6Var = ro4Var;
                break;
            case 7:
                cc6Var = new cma(context, (ss9) null);
                break;
            case 8:
                ywb ywbVar = new ywb(context);
                ywbVar.b(ki6.M0(2131751534, null), false);
                izb.X(ywbVar.getTextView(), gyb.j7, null);
                cc6Var = ywbVar;
                break;
            case 9:
                cc6Var = new qvb(context);
                break;
            case 10:
                cc6Var = new hq6(this.c, 8, 6, false, null);
                break;
            case 11:
                cybVar2 = ((e) yq6Var).resourceProvider;
                cc6Var = new qvb(context, cybVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new rq6(context), l3f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                izb.X(textView, gyb.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                if (yq6Var.h) {
                    i2 = 2131746514;
                } else {
                    i2 = 2131746515;
                }
                textView.setText(ki6.M0(i2, null));
                b6Var.addView(textView, l3f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                cc6Var = b6Var;
                break;
        }
        return g37.h(cc6Var, cc6Var, -1, -2);
    }
}
